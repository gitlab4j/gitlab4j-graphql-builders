package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CustomizableDashboardVisualization.
 */
public class CustomizableDashboardVisualizationConnectionCgBuilder extends CgTypeBuilder<CustomizableDashboardVisualizationConnectionCgBuilder> {

    public CustomizableDashboardVisualizationConnectionCgBuilder() {
        super("CustomizableDashboardVisualizationConnection");
    }

    /**
     * A list of edges.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder edges(Consumer<CustomizableDashboardVisualizationEdgeCgBuilder> selection) {
        return $_field("edges", new CustomizableDashboardVisualizationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder edges(CustomizableDashboardVisualizationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder edges(Consumer<CustomizableDashboardVisualizationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CustomizableDashboardVisualizationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder edges(CustomizableDashboardVisualizationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder nodes(Consumer<CustomizableDashboardVisualizationCgBuilder> selection) {
        return $_field("nodes", new CustomizableDashboardVisualizationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder nodes(CustomizableDashboardVisualizationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder nodes(Consumer<CustomizableDashboardVisualizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CustomizableDashboardVisualizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder nodes(CustomizableDashboardVisualizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableDashboardVisualizationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
