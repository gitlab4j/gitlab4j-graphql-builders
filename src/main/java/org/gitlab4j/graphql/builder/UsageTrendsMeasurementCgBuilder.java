package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a recorded measurement (object count) for the Admins
 */
public class UsageTrendsMeasurementCgBuilder extends CgTypeBuilder<UsageTrendsMeasurementCgBuilder> {

    public UsageTrendsMeasurementCgBuilder() {
        super("UsageTrendsMeasurement");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UsageTrendsMeasurementCgBuilder $_addAllFields() {
        $_field("count");
        $_field("identifier");
        $_field("recordedAt");
        return this;
    }

    /**
     * Object count.
     */
    public UsageTrendsMeasurementCgBuilder count() {
        return $_field("count");
    }

    /**
     * Object count.
     */
    public UsageTrendsMeasurementCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of objects being measured.
     */
    public UsageTrendsMeasurementCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Type of objects being measured.
     */
    public UsageTrendsMeasurementCgBuilder identifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the measurement was recorded.
     */
    public UsageTrendsMeasurementCgBuilder recordedAt() {
        return $_field("recordedAt");
    }

    /**
     * Time the measurement was recorded.
     */
    public UsageTrendsMeasurementCgBuilder recordedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recordedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
