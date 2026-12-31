package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AscpSecurityGuideline.
 */
public class AscpSecurityGuidelineConnectionCgBuilder extends CgTypeBuilder<AscpSecurityGuidelineConnectionCgBuilder> {

    public AscpSecurityGuidelineConnectionCgBuilder() {
        super("AscpSecurityGuidelineConnection");
    }

    /**
     * A list of edges.
     */
    public AscpSecurityGuidelineConnectionCgBuilder edges(Consumer<AscpSecurityGuidelineEdgeCgBuilder> selection) {
        return $_field("edges", new AscpSecurityGuidelineEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AscpSecurityGuidelineConnectionCgBuilder edges(AscpSecurityGuidelineEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AscpSecurityGuidelineConnectionCgBuilder edges(Consumer<AscpSecurityGuidelineEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AscpSecurityGuidelineEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AscpSecurityGuidelineConnectionCgBuilder edges(AscpSecurityGuidelineEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AscpSecurityGuidelineConnectionCgBuilder nodes(Consumer<AscpSecurityGuidelineCgBuilder> selection) {
        return $_field("nodes", new AscpSecurityGuidelineCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AscpSecurityGuidelineConnectionCgBuilder nodes(AscpSecurityGuidelineCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AscpSecurityGuidelineConnectionCgBuilder nodes(Consumer<AscpSecurityGuidelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AscpSecurityGuidelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AscpSecurityGuidelineConnectionCgBuilder nodes(AscpSecurityGuidelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpSecurityGuidelineConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpSecurityGuidelineConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpSecurityGuidelineConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpSecurityGuidelineConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
