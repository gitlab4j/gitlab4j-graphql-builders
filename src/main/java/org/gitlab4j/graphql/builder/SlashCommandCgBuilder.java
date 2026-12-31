package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Duo Chat slash command
 */
public class SlashCommandCgBuilder extends CgTypeBuilder<SlashCommandCgBuilder> {

    public SlashCommandCgBuilder() {
        super("SlashCommand");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SlashCommandCgBuilder $_addAllFields() {
        $_field("description");
        $_field("name");
        $_field("shouldSubmit");
        return this;
    }

    /**
     * Description of what the slash command does.
     */
    public SlashCommandCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of what the slash command does.
     */
    public SlashCommandCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the slash command.
     */
    public SlashCommandCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the slash command.
     */
    public SlashCommandCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the command should be submitted automatically when clicked.
     */
    public SlashCommandCgBuilder shouldSubmit() {
        return $_field("shouldSubmit");
    }

    /**
     * Indicates whether the command should be submitted automatically when clicked.
     */
    public SlashCommandCgBuilder shouldSubmit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shouldSubmit", new CgFieldBuilder.WithoutArgs(), options);
    }
}
