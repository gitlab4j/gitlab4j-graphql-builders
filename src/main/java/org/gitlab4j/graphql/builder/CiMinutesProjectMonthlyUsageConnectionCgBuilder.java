package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiMinutesProjectMonthlyUsage.
 */
public class CiMinutesProjectMonthlyUsageConnectionCgBuilder extends CgTypeBuilder<CiMinutesProjectMonthlyUsageConnectionCgBuilder> {

    public CiMinutesProjectMonthlyUsageConnectionCgBuilder() {
        super("CiMinutesProjectMonthlyUsageConnection");
    }

    /**
     * A list of edges.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder edges(Consumer<CiMinutesProjectMonthlyUsageEdgeCgBuilder> selection) {
        return $_field("edges", new CiMinutesProjectMonthlyUsageEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder edges(CiMinutesProjectMonthlyUsageEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder edges(Consumer<CiMinutesProjectMonthlyUsageEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiMinutesProjectMonthlyUsageEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder edges(CiMinutesProjectMonthlyUsageEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder nodes(Consumer<CiMinutesProjectMonthlyUsageCgBuilder> selection) {
        return $_field("nodes", new CiMinutesProjectMonthlyUsageCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder nodes(CiMinutesProjectMonthlyUsageCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder nodes(Consumer<CiMinutesProjectMonthlyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiMinutesProjectMonthlyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder nodes(CiMinutesProjectMonthlyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiMinutesProjectMonthlyUsageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
