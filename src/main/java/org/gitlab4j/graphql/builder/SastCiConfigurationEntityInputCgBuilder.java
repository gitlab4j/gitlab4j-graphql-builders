package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Represents an entity in SAST CI configuration
 */
public class SastCiConfigurationEntityInputCgBuilder extends CgInputBuilder<SastCiConfigurationEntityInputCgBuilder> {

    public SastCiConfigurationEntityInputCgBuilder() {
        super("SastCiConfigurationEntityInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SastCiConfigurationEntityInputCgBuilder $_addAllFields() {
        $_field("field");
        $_field("defaultValue");
        $_field("value");
        return this;
    }

    /**
     * CI keyword of entity.
     */
    public SastCiConfigurationEntityInputCgBuilder field() {
        return $_field("field");
    }

    /**
     * CI keyword of entity.
     */
    public SastCiConfigurationEntityInputCgBuilder field(Consumer<CgInputFieldBuilder> options) {
        return $_field("field", options);
    }

    /**
     * Default value that is used if value is empty.
     */
    public SastCiConfigurationEntityInputCgBuilder defaultValue() {
        return $_field("defaultValue");
    }

    /**
     * Default value that is used if value is empty.
     */
    public SastCiConfigurationEntityInputCgBuilder defaultValue(Consumer<CgInputFieldBuilder> options) {
        return $_field("defaultValue", options);
    }

    /**
     * Current value of the entity.
     */
    public SastCiConfigurationEntityInputCgBuilder value() {
        return $_field("value");
    }

    /**
     * Current value of the entity.
     */
    public SastCiConfigurationEntityInputCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }
}
