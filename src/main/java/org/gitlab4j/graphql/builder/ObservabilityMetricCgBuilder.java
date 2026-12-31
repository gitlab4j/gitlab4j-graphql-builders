package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * ObservabilityMetric represents a connection between an issue and a metric
 */
public class ObservabilityMetricCgBuilder extends CgTypeBuilder<ObservabilityMetricCgBuilder> {

    public ObservabilityMetricCgBuilder() {
        super("ObservabilityMetric");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ObservabilityMetricCgBuilder $_addAllFields() {
        $_field("name");
        $_field("type");
        return this;
    }

    /**
     * Issues that the metric is attributed to.
     */
    public ObservabilityMetricCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issues that the metric is attributed to.
     */
    public ObservabilityMetricCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issues that the metric is attributed to.
     */
    public ObservabilityMetricCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issues that the metric is attributed to.
     */
    public ObservabilityMetricCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the metric.
     */
    public ObservabilityMetricCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the metric.
     */
    public ObservabilityMetricCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * OpenTelemetry metric type of the metric.
     */
    public ObservabilityMetricCgBuilder type() {
        return $_field("type");
    }

    /**
     * OpenTelemetry metric type of the metric.
     */
    public ObservabilityMetricCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
