package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for VulnerabilitiesCountByDay.
 */
public class VulnerabilitiesCountByDayConnectionCgBuilder extends CgTypeBuilder<VulnerabilitiesCountByDayConnectionCgBuilder> {

    public VulnerabilitiesCountByDayConnectionCgBuilder() {
        super("VulnerabilitiesCountByDayConnection");
    }

    /**
     * A list of edges.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder edges(Consumer<VulnerabilitiesCountByDayEdgeCgBuilder> selection) {
        return $_field("edges", new VulnerabilitiesCountByDayEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder edges(VulnerabilitiesCountByDayEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder edges(Consumer<VulnerabilitiesCountByDayEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new VulnerabilitiesCountByDayEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder edges(VulnerabilitiesCountByDayEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder nodes(Consumer<VulnerabilitiesCountByDayCgBuilder> selection) {
        return $_field("nodes", new VulnerabilitiesCountByDayCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder nodes(VulnerabilitiesCountByDayCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder nodes(Consumer<VulnerabilitiesCountByDayCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new VulnerabilitiesCountByDayCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder nodes(VulnerabilitiesCountByDayCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public VulnerabilitiesCountByDayConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
