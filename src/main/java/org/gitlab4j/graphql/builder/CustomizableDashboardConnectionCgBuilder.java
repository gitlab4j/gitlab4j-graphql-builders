package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CustomizableDashboard.
 */
public class CustomizableDashboardConnectionCgBuilder extends CgTypeBuilder<CustomizableDashboardConnectionCgBuilder> {

    public CustomizableDashboardConnectionCgBuilder() {
        super("CustomizableDashboardConnection");
    }

    /**
     * A list of edges.
     */
    public CustomizableDashboardConnectionCgBuilder edges(Consumer<CustomizableDashboardEdgeCgBuilder> selection) {
        return $_field("edges", new CustomizableDashboardEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CustomizableDashboardConnectionCgBuilder edges(CustomizableDashboardEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CustomizableDashboardConnectionCgBuilder edges(Consumer<CustomizableDashboardEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CustomizableDashboardEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CustomizableDashboardConnectionCgBuilder edges(CustomizableDashboardEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomizableDashboardConnectionCgBuilder nodes(Consumer<CustomizableDashboardCgBuilder> selection) {
        return $_field("nodes", new CustomizableDashboardCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CustomizableDashboardConnectionCgBuilder nodes(CustomizableDashboardCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CustomizableDashboardConnectionCgBuilder nodes(Consumer<CustomizableDashboardCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CustomizableDashboardCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomizableDashboardConnectionCgBuilder nodes(CustomizableDashboardCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableDashboardConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableDashboardConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableDashboardConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableDashboardConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
