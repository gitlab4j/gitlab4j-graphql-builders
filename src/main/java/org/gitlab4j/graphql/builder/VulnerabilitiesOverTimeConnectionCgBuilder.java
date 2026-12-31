package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for VulnerabilitiesOverTime.
 */
public class VulnerabilitiesOverTimeConnectionCgBuilder extends CgTypeBuilder<VulnerabilitiesOverTimeConnectionCgBuilder> {

    public VulnerabilitiesOverTimeConnectionCgBuilder() {
        super("VulnerabilitiesOverTimeConnection");
    }

    /**
     * A list of edges.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder edges(Consumer<VulnerabilitiesOverTimeEdgeCgBuilder> selection) {
        return $_field("edges", new VulnerabilitiesOverTimeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder edges(VulnerabilitiesOverTimeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder edges(Consumer<VulnerabilitiesOverTimeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new VulnerabilitiesOverTimeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder edges(VulnerabilitiesOverTimeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder nodes(Consumer<VulnerabilitiesOverTimeCgBuilder> selection) {
        return $_field("nodes", new VulnerabilitiesOverTimeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder nodes(VulnerabilitiesOverTimeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder nodes(Consumer<VulnerabilitiesOverTimeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new VulnerabilitiesOverTimeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder nodes(VulnerabilitiesOverTimeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public VulnerabilitiesOverTimeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
