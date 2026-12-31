package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProtectedEnvironmentApprovalRule.
 */
public class ProtectedEnvironmentApprovalRuleConnectionCgBuilder extends CgTypeBuilder<ProtectedEnvironmentApprovalRuleConnectionCgBuilder> {

    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder() {
        super("ProtectedEnvironmentApprovalRuleConnection");
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder edges(Consumer<ProtectedEnvironmentApprovalRuleEdgeCgBuilder> selection) {
        return $_field("edges", new ProtectedEnvironmentApprovalRuleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder edges(ProtectedEnvironmentApprovalRuleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder edges(Consumer<ProtectedEnvironmentApprovalRuleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProtectedEnvironmentApprovalRuleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder edges(ProtectedEnvironmentApprovalRuleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder nodes(Consumer<ProtectedEnvironmentApprovalRuleCgBuilder> selection) {
        return $_field("nodes", new ProtectedEnvironmentApprovalRuleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder nodes(ProtectedEnvironmentApprovalRuleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder nodes(Consumer<ProtectedEnvironmentApprovalRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProtectedEnvironmentApprovalRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder nodes(ProtectedEnvironmentApprovalRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentApprovalRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
