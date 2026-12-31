package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomizableDashboardVisualizationEdgeCgBuilder extends CgTypeBuilder<CustomizableDashboardVisualizationEdgeCgBuilder> {

    public CustomizableDashboardVisualizationEdgeCgBuilder() {
        super("CustomizableDashboardVisualizationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableDashboardVisualizationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableDashboardVisualizationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableDashboardVisualizationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardVisualizationEdgeCgBuilder node(Consumer<CustomizableDashboardVisualizationCgBuilder> selection) {
        return $_field("node", new CustomizableDashboardVisualizationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardVisualizationEdgeCgBuilder node(CustomizableDashboardVisualizationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardVisualizationEdgeCgBuilder node(Consumer<CustomizableDashboardVisualizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomizableDashboardVisualizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardVisualizationEdgeCgBuilder node(CustomizableDashboardVisualizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
