package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ApprovalPolicy.
 */
public class ApprovalPolicyConnectionCgBuilder extends CgTypeBuilder<ApprovalPolicyConnectionCgBuilder> {

    public ApprovalPolicyConnectionCgBuilder() {
        super("ApprovalPolicyConnection");
    }

    /**
     * A list of edges.
     */
    public ApprovalPolicyConnectionCgBuilder edges(Consumer<ApprovalPolicyEdgeCgBuilder> selection) {
        return $_field("edges", new ApprovalPolicyEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ApprovalPolicyConnectionCgBuilder edges(ApprovalPolicyEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ApprovalPolicyConnectionCgBuilder edges(Consumer<ApprovalPolicyEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ApprovalPolicyEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ApprovalPolicyConnectionCgBuilder edges(ApprovalPolicyEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ApprovalPolicyConnectionCgBuilder nodes(Consumer<ApprovalPolicyCgBuilder> selection) {
        return $_field("nodes", new ApprovalPolicyCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ApprovalPolicyConnectionCgBuilder nodes(ApprovalPolicyCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ApprovalPolicyConnectionCgBuilder nodes(Consumer<ApprovalPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ApprovalPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ApprovalPolicyConnectionCgBuilder nodes(ApprovalPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ApprovalPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ApprovalPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ApprovalPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ApprovalPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
