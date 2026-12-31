package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Metric for a candidate in the model registry
 */
public class MlCandidateMetricCgBuilder extends CgTypeBuilder<MlCandidateMetricCgBuilder> {

    public MlCandidateMetricCgBuilder() {
        super("MlCandidateMetric");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlCandidateMetricCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("step");
        $_field("value");
        return this;
    }

    /**
     * ID of the metric.
     */
    public MlCandidateMetricCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metric.
     */
    public MlCandidateMetricCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the metric.
     */
    public MlCandidateMetricCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the metric.
     */
    public MlCandidateMetricCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Step at which the metric was measured.
     */
    public MlCandidateMetricCgBuilder step() {
        return $_field("step");
    }

    /**
     * Step at which the metric was measured.
     */
    public MlCandidateMetricCgBuilder step(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("step", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value set for the metric.
     */
    public MlCandidateMetricCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value set for the metric.
     */
    public MlCandidateMetricCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
