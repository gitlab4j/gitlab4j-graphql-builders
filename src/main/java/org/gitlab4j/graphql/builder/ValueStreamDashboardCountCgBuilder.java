package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a recorded measurement (object count) for the requested group
 */
public class ValueStreamDashboardCountCgBuilder extends CgTypeBuilder<ValueStreamDashboardCountCgBuilder> {

    public ValueStreamDashboardCountCgBuilder() {
        super("ValueStreamDashboardCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ValueStreamDashboardCountCgBuilder $_addAllFields() {
        $_field("count");
        $_field("identifier");
        $_field("recordedAt");
        return this;
    }

    /**
     * Object count.
     */
    public ValueStreamDashboardCountCgBuilder count() {
        return $_field("count");
    }

    /**
     * Object count.
     */
    public ValueStreamDashboardCountCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of object being measured.
     */
    public ValueStreamDashboardCountCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Type of object being measured.
     */
    public ValueStreamDashboardCountCgBuilder identifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the measurement was taken.
     */
    public ValueStreamDashboardCountCgBuilder recordedAt() {
        return $_field("recordedAt");
    }

    /**
     * Time the measurement was taken.
     */
    public ValueStreamDashboardCountCgBuilder recordedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recordedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
