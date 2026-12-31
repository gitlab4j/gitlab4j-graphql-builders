package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamAnalyticsMetricCgBuilder extends CgTypeBuilder<ValueStreamAnalyticsMetricCgBuilder> {

    public ValueStreamAnalyticsMetricCgBuilder() {
        super("ValueStreamAnalyticsMetric");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ValueStreamAnalyticsMetricCgBuilder $_addAllFields() {
        $_field("identifier");
        $_field("title");
        $_field("unit");
        $_field("value");
        return this;
    }

    /**
     * Identifier for the metric.
     */
    public ValueStreamAnalyticsMetricCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Identifier for the metric.
     */
    public ValueStreamAnalyticsMetricCgBuilder identifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional links for drilling down.
     */
    public ValueStreamAnalyticsMetricCgBuilder links(Consumer<ValueStreamMetricLinkTypeCgBuilder> selection) {
        return $_field("links", new ValueStreamMetricLinkTypeCgBuilder(), selection);
    }

    /**
     * Optional links for drilling down.
     */
    public ValueStreamAnalyticsMetricCgBuilder links(ValueStreamMetricLinkTypeCgBuilder selection) {
        return $_field("links", selection);
    }

    /**
     * Optional links for drilling down.
     */
    public ValueStreamAnalyticsMetricCgBuilder links(Consumer<ValueStreamMetricLinkTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("links", new ValueStreamMetricLinkTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional links for drilling down.
     */
    public ValueStreamAnalyticsMetricCgBuilder links(ValueStreamMetricLinkTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title for the metric.
     */
    public ValueStreamAnalyticsMetricCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title for the metric.
     */
    public ValueStreamAnalyticsMetricCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unit of measurement.
     */
    public ValueStreamAnalyticsMetricCgBuilder unit() {
        return $_field("unit");
    }

    /**
     * Unit of measurement.
     */
    public ValueStreamAnalyticsMetricCgBuilder unit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value for the metric.
     */
    public ValueStreamAnalyticsMetricCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value for the metric.
     */
    public ValueStreamAnalyticsMetricCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
