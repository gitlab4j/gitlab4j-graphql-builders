package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AscpScan.
 */
public class AscpScanConnectionCgBuilder extends CgTypeBuilder<AscpScanConnectionCgBuilder> {

    public AscpScanConnectionCgBuilder() {
        super("AscpScanConnection");
    }

    /**
     * A list of edges.
     */
    public AscpScanConnectionCgBuilder edges(Consumer<AscpScanEdgeCgBuilder> selection) {
        return $_field("edges", new AscpScanEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AscpScanConnectionCgBuilder edges(AscpScanEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AscpScanConnectionCgBuilder edges(Consumer<AscpScanEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AscpScanEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AscpScanConnectionCgBuilder edges(AscpScanEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AscpScanConnectionCgBuilder nodes(Consumer<AscpScanCgBuilder> selection) {
        return $_field("nodes", new AscpScanCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AscpScanConnectionCgBuilder nodes(AscpScanCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AscpScanConnectionCgBuilder nodes(Consumer<AscpScanCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AscpScanCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AscpScanConnectionCgBuilder nodes(AscpScanCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpScanConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpScanConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpScanConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpScanConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
