package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Squash option overrides for a protected branch
 */
public class SquashOptionCgBuilder extends CgTypeBuilder<SquashOptionCgBuilder> {

    public SquashOptionCgBuilder() {
        super("SquashOption");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SquashOptionCgBuilder $_addAllFields() {
        $_field("helpText");
        $_field("option");
        return this;
    }

    /**
     * Help text for the squash option.
     */
    public SquashOptionCgBuilder helpText() {
        return $_field("helpText");
    }

    /**
     * Help text for the squash option.
     */
    public SquashOptionCgBuilder helpText(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("helpText", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable description of the squash option.
     */
    public SquashOptionCgBuilder option() {
        return $_field("option");
    }

    /**
     * Human-readable description of the squash option.
     */
    public SquashOptionCgBuilder option(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("option", new CgFieldBuilder.WithoutArgs(), options);
    }
}
