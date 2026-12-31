package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents measured stats metrics for timeboxes
 */
public class TimeboxMetricsCgBuilder extends CgTypeBuilder<TimeboxMetricsCgBuilder> {

    public TimeboxMetricsCgBuilder() {
        super("TimeboxMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimeboxMetricsCgBuilder $_addAllFields() {
        $_field("count");
        $_field("weight");
        return this;
    }

    /**
     * Count metric.
     */
    public TimeboxMetricsCgBuilder count() {
        return $_field("count");
    }

    /**
     * Count metric.
     */
    public TimeboxMetricsCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight metric.
     */
    public TimeboxMetricsCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight metric.
     */
    public TimeboxMetricsCgBuilder weight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weight", new CgFieldBuilder.WithoutArgs(), options);
    }
}
