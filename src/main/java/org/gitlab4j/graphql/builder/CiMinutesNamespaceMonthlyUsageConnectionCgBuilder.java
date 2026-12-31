package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiMinutesNamespaceMonthlyUsage.
 */
public class CiMinutesNamespaceMonthlyUsageConnectionCgBuilder extends CgTypeBuilder<CiMinutesNamespaceMonthlyUsageConnectionCgBuilder> {

    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder() {
        super("CiMinutesNamespaceMonthlyUsageConnection");
    }

    /**
     * A list of edges.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder edges(Consumer<CiMinutesNamespaceMonthlyUsageEdgeCgBuilder> selection) {
        return $_field("edges", new CiMinutesNamespaceMonthlyUsageEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder edges(CiMinutesNamespaceMonthlyUsageEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder edges(Consumer<CiMinutesNamespaceMonthlyUsageEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiMinutesNamespaceMonthlyUsageEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder edges(CiMinutesNamespaceMonthlyUsageEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder nodes(Consumer<CiMinutesNamespaceMonthlyUsageCgBuilder> selection) {
        return $_field("nodes", new CiMinutesNamespaceMonthlyUsageCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder nodes(CiMinutesNamespaceMonthlyUsageCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder nodes(Consumer<CiMinutesNamespaceMonthlyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiMinutesNamespaceMonthlyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder nodes(CiMinutesNamespaceMonthlyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiMinutesNamespaceMonthlyUsageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
