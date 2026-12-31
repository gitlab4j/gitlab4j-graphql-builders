package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CustomDashboardInterface.
 */
public class CustomDashboardInterfaceConnectionCgBuilder extends CgTypeBuilder<CustomDashboardInterfaceConnectionCgBuilder> {

    public CustomDashboardInterfaceConnectionCgBuilder() {
        super("CustomDashboardInterfaceConnection");
    }

    /**
     * A list of edges.
     */
    public CustomDashboardInterfaceConnectionCgBuilder edges(Consumer<CustomDashboardInterfaceEdgeCgBuilder> selection) {
        return $_field("edges", new CustomDashboardInterfaceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CustomDashboardInterfaceConnectionCgBuilder edges(CustomDashboardInterfaceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CustomDashboardInterfaceConnectionCgBuilder edges(Consumer<CustomDashboardInterfaceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CustomDashboardInterfaceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CustomDashboardInterfaceConnectionCgBuilder edges(CustomDashboardInterfaceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomDashboardInterfaceConnectionCgBuilder nodes(Consumer<CustomDashboardInterfaceCgBuilder> selection) {
        return $_field("nodes", new CustomDashboardInterfaceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CustomDashboardInterfaceConnectionCgBuilder nodes(CustomDashboardInterfaceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CustomDashboardInterfaceConnectionCgBuilder nodes(Consumer<CustomDashboardInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CustomDashboardInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomDashboardInterfaceConnectionCgBuilder nodes(CustomDashboardInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomDashboardInterfaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomDashboardInterfaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomDashboardInterfaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomDashboardInterfaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
