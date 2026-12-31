package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ComplianceFrameworksNeedingAttention.
 */
public class ComplianceFrameworksNeedingAttentionConnectionCgBuilder extends CgTypeBuilder<ComplianceFrameworksNeedingAttentionConnectionCgBuilder> {

    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder() {
        super("ComplianceFrameworksNeedingAttentionConnection");
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder edges(Consumer<ComplianceFrameworksNeedingAttentionEdgeCgBuilder> selection) {
        return $_field("edges", new ComplianceFrameworksNeedingAttentionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder edges(ComplianceFrameworksNeedingAttentionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder edges(Consumer<ComplianceFrameworksNeedingAttentionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ComplianceFrameworksNeedingAttentionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder edges(ComplianceFrameworksNeedingAttentionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder nodes(Consumer<ComplianceFrameworksNeedingAttentionCgBuilder> selection) {
        return $_field("nodes", new ComplianceFrameworksNeedingAttentionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder nodes(ComplianceFrameworksNeedingAttentionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder nodes(Consumer<ComplianceFrameworksNeedingAttentionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ComplianceFrameworksNeedingAttentionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder nodes(ComplianceFrameworksNeedingAttentionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworksNeedingAttentionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
