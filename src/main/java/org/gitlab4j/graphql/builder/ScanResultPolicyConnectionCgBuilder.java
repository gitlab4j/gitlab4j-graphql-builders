package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ScanResultPolicy.
 */
public class ScanResultPolicyConnectionCgBuilder extends CgTypeBuilder<ScanResultPolicyConnectionCgBuilder> {

    public ScanResultPolicyConnectionCgBuilder() {
        super("ScanResultPolicyConnection");
    }

    /**
     * A list of edges.
     */
    public ScanResultPolicyConnectionCgBuilder edges(Consumer<ScanResultPolicyEdgeCgBuilder> selection) {
        return $_field("edges", new ScanResultPolicyEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ScanResultPolicyConnectionCgBuilder edges(ScanResultPolicyEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ScanResultPolicyConnectionCgBuilder edges(Consumer<ScanResultPolicyEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ScanResultPolicyEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ScanResultPolicyConnectionCgBuilder edges(ScanResultPolicyEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ScanResultPolicyConnectionCgBuilder nodes(Consumer<ScanResultPolicyCgBuilder> selection) {
        return $_field("nodes", new ScanResultPolicyCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ScanResultPolicyConnectionCgBuilder nodes(ScanResultPolicyCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ScanResultPolicyConnectionCgBuilder nodes(Consumer<ScanResultPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ScanResultPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ScanResultPolicyConnectionCgBuilder nodes(ScanResultPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ScanResultPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ScanResultPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ScanResultPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ScanResultPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
