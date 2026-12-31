package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * IDE settings and feature flags.
 */
public class IdeCgBuilder extends CgTypeBuilder<IdeCgBuilder> {

    public IdeCgBuilder() {
        super("Ide");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IdeCgBuilder $_addAllFields() {
        $_field("codeSuggestionsEnabled");
        return this;
    }

    /**
     * Indicates whether AI assisted code suggestions are enabled.
     */
    public IdeCgBuilder codeSuggestionsEnabled() {
        return $_field("codeSuggestionsEnabled");
    }

    /**
     * Indicates whether AI assisted code suggestions are enabled.
     */
    public IdeCgBuilder codeSuggestionsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }
}
