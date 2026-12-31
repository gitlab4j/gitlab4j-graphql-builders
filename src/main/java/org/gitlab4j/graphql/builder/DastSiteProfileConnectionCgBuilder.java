package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DastSiteProfile.
 */
public class DastSiteProfileConnectionCgBuilder extends CgTypeBuilder<DastSiteProfileConnectionCgBuilder> {

    public DastSiteProfileConnectionCgBuilder() {
        super("DastSiteProfileConnection");
    }

    /**
     * A list of edges.
     */
    public DastSiteProfileConnectionCgBuilder edges(Consumer<DastSiteProfileEdgeCgBuilder> selection) {
        return $_field("edges", new DastSiteProfileEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DastSiteProfileConnectionCgBuilder edges(DastSiteProfileEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DastSiteProfileConnectionCgBuilder edges(Consumer<DastSiteProfileEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DastSiteProfileEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DastSiteProfileConnectionCgBuilder edges(DastSiteProfileEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DastSiteProfileConnectionCgBuilder nodes(Consumer<DastSiteProfileCgBuilder> selection) {
        return $_field("nodes", new DastSiteProfileCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DastSiteProfileConnectionCgBuilder nodes(DastSiteProfileCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DastSiteProfileConnectionCgBuilder nodes(Consumer<DastSiteProfileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DastSiteProfileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DastSiteProfileConnectionCgBuilder nodes(DastSiteProfileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DastSiteProfileConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DastSiteProfileConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DastSiteProfileConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DastSiteProfileConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
