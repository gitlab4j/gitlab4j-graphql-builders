package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a customizable dashboard visualization.
 */
public class CustomizableDashboardVisualizationCgBuilder extends CgTypeBuilder<CustomizableDashboardVisualizationCgBuilder> {

    public CustomizableDashboardVisualizationCgBuilder() {
        super("CustomizableDashboardVisualization");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableDashboardVisualizationCgBuilder $_addAllFields() {
        $_field("data");
        $_field("errors");
        $_field("options");
        $_field("slug");
        $_field("type");
        return this;
    }

    /**
     * Data of the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder data() {
        return $_field("data");
    }

    /**
     * Data of the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder data(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("data", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Validation errors in the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Validation errors in the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Options of the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder options() {
        return $_field("options");
    }

    /**
     * Options of the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder options(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("options", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Slug of the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder slug() {
        return $_field("slug");
    }

    /**
     * Slug of the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder slug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the visualization.
     */
    public CustomizableDashboardVisualizationCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
