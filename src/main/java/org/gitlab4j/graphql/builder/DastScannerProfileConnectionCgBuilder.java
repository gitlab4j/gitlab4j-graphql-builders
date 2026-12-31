package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DastScannerProfile.
 */
public class DastScannerProfileConnectionCgBuilder extends CgTypeBuilder<DastScannerProfileConnectionCgBuilder> {

    public DastScannerProfileConnectionCgBuilder() {
        super("DastScannerProfileConnection");
    }

    /**
     * A list of edges.
     */
    public DastScannerProfileConnectionCgBuilder edges(Consumer<DastScannerProfileEdgeCgBuilder> selection) {
        return $_field("edges", new DastScannerProfileEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DastScannerProfileConnectionCgBuilder edges(DastScannerProfileEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DastScannerProfileConnectionCgBuilder edges(Consumer<DastScannerProfileEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DastScannerProfileEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DastScannerProfileConnectionCgBuilder edges(DastScannerProfileEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DastScannerProfileConnectionCgBuilder nodes(Consumer<DastScannerProfileCgBuilder> selection) {
        return $_field("nodes", new DastScannerProfileCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DastScannerProfileConnectionCgBuilder nodes(DastScannerProfileCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DastScannerProfileConnectionCgBuilder nodes(Consumer<DastScannerProfileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DastScannerProfileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DastScannerProfileConnectionCgBuilder nodes(DastScannerProfileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DastScannerProfileConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DastScannerProfileConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DastScannerProfileConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DastScannerProfileConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
