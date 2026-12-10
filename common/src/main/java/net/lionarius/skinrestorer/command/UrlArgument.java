package net.lionarius.skinrestorer.command;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.arguments.BrigadierWrapperArgument;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.suggestions.SuggestionContext;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;

final class UrlArgument extends BrigadierWrapperArgument<String, StringArgumentType> {
    private static final UrlArgument INSTANCE = new UrlArgument();

    private UrlArgument() {
        super(StringArgumentType.string());
    }

    static ArgumentType<String> url() {
        return INSTANCE.toBrigadier();
    }

    static CompletableFuture<Suggestions> suggest(SuggestionsBuilder builder, Collection<String> suggestions) {
        var reader = new StringReader(builder.getRemaining());
        if (reader.canRead() && !StringReader.isQuotedStringStart(reader.peek())) {
            var url = readUnquoted(reader);
            var quoted = StringArgumentType.escapeIfRequired(url);
            if (!quoted.equals(url))
                return builder.suggest(quoted + reader.getRemaining()).buildFuture();
        }

        return SuggestionContext.suggest(suggestions, builder);
    }

    @Override
    public String parse(StringReader reader) throws CommandSyntaxException {
        if (!reader.canRead() || StringReader.isQuotedStringStart(reader.peek())) return super.parse(reader);

        return readUnquoted(reader);
    }

    @Override
    public SerializableArgument.Type<StringArgument.Quoted> type() {
        return StringArgument.Quoted.TYPE;
    }

    @Override
    public boolean equals(Object obj) {
        return obj == this || obj == StringArgument.Quoted.INSTANCE;
    }

    @Override
    public int hashCode() {
        return StringArgument.Quoted.INSTANCE.hashCode();
    }

    private static String readUnquoted(StringReader reader) {
        var start = reader.getCursor();
        while (reader.canRead() && !Character.isWhitespace(reader.peek())) reader.skip();
        return reader.getString().substring(start, reader.getCursor());
    }
}
