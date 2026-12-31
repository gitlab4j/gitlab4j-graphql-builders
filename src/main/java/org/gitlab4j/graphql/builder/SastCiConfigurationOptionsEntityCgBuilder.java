package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an entity for options in SAST CI configuration
 */
public class SastCiConfigurationOptionsEntityCgBuilder extends CgTypeBuilder<SastCiConfigurationOptionsEntityCgBuilder> {

    public SastCiConfigurationOptionsEntityCgBuilder() {
        super("SastCiConfigurationOptionsEntity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SastCiConfigurationOptionsEntityCgBuilder $_addAllFields() {
        $_field("label");
        $_field("value");
        return this;
    }

    /**
     * Label of option entity.
     */
    public SastCiConfigurationOptionsEntityCgBuilder label() {
        return $_field("label");
    }

    /**
     * Label of option entity.
     */
    public SastCiConfigurationOptionsEntityCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of option entity.
     */
    public SastCiConfigurationOptionsEntityCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of option entity.
     */
    public SastCiConfigurationOptionsEntityCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
