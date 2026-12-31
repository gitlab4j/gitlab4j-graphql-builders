package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ApprovalProjectRule.
 */
public class ApprovalProjectRuleConnectionCgBuilder extends CgTypeBuilder<ApprovalProjectRuleConnectionCgBuilder> {

    public ApprovalProjectRuleConnectionCgBuilder() {
        super("ApprovalProjectRuleConnection");
    }

    /**
     * A list of edges.
     */
    public ApprovalProjectRuleConnectionCgBuilder edges(Consumer<ApprovalProjectRuleEdgeCgBuilder> selection) {
        return $_field("edges", new ApprovalProjectRuleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ApprovalProjectRuleConnectionCgBuilder edges(ApprovalProjectRuleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ApprovalProjectRuleConnectionCgBuilder edges(Consumer<ApprovalProjectRuleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ApprovalProjectRuleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ApprovalProjectRuleConnectionCgBuilder edges(ApprovalProjectRuleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ApprovalProjectRuleConnectionCgBuilder nodes(Consumer<ApprovalProjectRuleCgBuilder> selection) {
        return $_field("nodes", new ApprovalProjectRuleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ApprovalProjectRuleConnectionCgBuilder nodes(ApprovalProjectRuleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ApprovalProjectRuleConnectionCgBuilder nodes(Consumer<ApprovalProjectRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ApprovalProjectRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ApprovalProjectRuleConnectionCgBuilder nodes(ApprovalProjectRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ApprovalProjectRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ApprovalProjectRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ApprovalProjectRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ApprovalProjectRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
