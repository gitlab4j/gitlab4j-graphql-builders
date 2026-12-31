package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ReleaseEvidence.
 */
public class ReleaseEvidenceConnectionCgBuilder extends CgTypeBuilder<ReleaseEvidenceConnectionCgBuilder> {

    public ReleaseEvidenceConnectionCgBuilder() {
        super("ReleaseEvidenceConnection");
    }

    /**
     * A list of edges.
     */
    public ReleaseEvidenceConnectionCgBuilder edges(Consumer<ReleaseEvidenceEdgeCgBuilder> selection) {
        return $_field("edges", new ReleaseEvidenceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ReleaseEvidenceConnectionCgBuilder edges(ReleaseEvidenceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ReleaseEvidenceConnectionCgBuilder edges(Consumer<ReleaseEvidenceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ReleaseEvidenceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ReleaseEvidenceConnectionCgBuilder edges(ReleaseEvidenceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ReleaseEvidenceConnectionCgBuilder nodes(Consumer<ReleaseEvidenceCgBuilder> selection) {
        return $_field("nodes", new ReleaseEvidenceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ReleaseEvidenceConnectionCgBuilder nodes(ReleaseEvidenceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ReleaseEvidenceConnectionCgBuilder nodes(Consumer<ReleaseEvidenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ReleaseEvidenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ReleaseEvidenceConnectionCgBuilder nodes(ReleaseEvidenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseEvidenceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseEvidenceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseEvidenceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseEvidenceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
