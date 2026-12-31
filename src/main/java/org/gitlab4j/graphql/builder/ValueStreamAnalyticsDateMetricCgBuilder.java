package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamAnalyticsDateMetricCgBuilder extends CgTypeBuilder<ValueStreamAnalyticsDateMetricCgBuilder> {

    public ValueStreamAnalyticsDateMetricCgBuilder() {
        super("ValueStreamAnalyticsDateMetric");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder $_addAllFields() {
        $_field("date");
        $_field("identifier");
        $_field("title");
        $_field("unit");
        $_field("value");
        return this;
    }

    /**
     * Date for the metric.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date for the metric.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier for the metric.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Identifier for the metric.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder identifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional links for drilling down.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder links(Consumer<ValueStreamMetricLinkTypeCgBuilder> selection) {
        return $_field("links", new ValueStreamMetricLinkTypeCgBuilder(), selection);
    }

    /**
     * Optional links for drilling down.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder links(ValueStreamMetricLinkTypeCgBuilder selection) {
        return $_field("links", selection);
    }

    /**
     * Optional links for drilling down.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder links(Consumer<ValueStreamMetricLinkTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("links", new ValueStreamMetricLinkTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional links for drilling down.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder links(ValueStreamMetricLinkTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title for the metric.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title for the metric.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unit of measurement.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder unit() {
        return $_field("unit");
    }

    /**
     * Unit of measurement.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder unit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value for the metric.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value for the metric.
     */
    public ValueStreamAnalyticsDateMetricCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
