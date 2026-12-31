package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ScanExecutionPolicy.
 */
public class ScanExecutionPolicyConnectionCgBuilder extends CgTypeBuilder<ScanExecutionPolicyConnectionCgBuilder> {

    public ScanExecutionPolicyConnectionCgBuilder() {
        super("ScanExecutionPolicyConnection");
    }

    /**
     * A list of edges.
     */
    public ScanExecutionPolicyConnectionCgBuilder edges(Consumer<ScanExecutionPolicyEdgeCgBuilder> selection) {
        return $_field("edges", new ScanExecutionPolicyEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ScanExecutionPolicyConnectionCgBuilder edges(ScanExecutionPolicyEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ScanExecutionPolicyConnectionCgBuilder edges(Consumer<ScanExecutionPolicyEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ScanExecutionPolicyEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ScanExecutionPolicyConnectionCgBuilder edges(ScanExecutionPolicyEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ScanExecutionPolicyConnectionCgBuilder nodes(Consumer<ScanExecutionPolicyCgBuilder> selection) {
        return $_field("nodes", new ScanExecutionPolicyCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ScanExecutionPolicyConnectionCgBuilder nodes(ScanExecutionPolicyCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ScanExecutionPolicyConnectionCgBuilder nodes(Consumer<ScanExecutionPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ScanExecutionPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ScanExecutionPolicyConnectionCgBuilder nodes(ScanExecutionPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ScanExecutionPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ScanExecutionPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ScanExecutionPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ScanExecutionPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
