package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class MetricsDashboardAnnotationCgBuilder extends CgTypeBuilder<MetricsDashboardAnnotationCgBuilder> {

    public MetricsDashboardAnnotationCgBuilder() {
        super("MetricsDashboardAnnotation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MetricsDashboardAnnotationCgBuilder $_addAllFields() {
        $_field("description");
        $_field("endingAt");
        $_field("id");
        $_field("panelId");
        $_field("startingAt");
        return this;
    }

    /**
     * Description of the annotation.
     */
    public MetricsDashboardAnnotationCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the annotation.
     */
    public MetricsDashboardAnnotationCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp marking end of annotated time span.
     */
    public MetricsDashboardAnnotationCgBuilder endingAt() {
        return $_field("endingAt");
    }

    /**
     * Timestamp marking end of annotated time span.
     */
    public MetricsDashboardAnnotationCgBuilder endingAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endingAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the annotation.
     */
    public MetricsDashboardAnnotationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the annotation.
     */
    public MetricsDashboardAnnotationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of a dashboard panel to which the annotation should be scoped.
     */
    public MetricsDashboardAnnotationCgBuilder panelId() {
        return $_field("panelId");
    }

    /**
     * ID of a dashboard panel to which the annotation should be scoped.
     */
    public MetricsDashboardAnnotationCgBuilder panelId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("panelId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp marking start of annotated time span.
     */
    public MetricsDashboardAnnotationCgBuilder startingAt() {
        return $_field("startingAt");
    }

    /**
     * Timestamp marking start of annotated time span.
     */
    public MetricsDashboardAnnotationCgBuilder startingAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startingAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
