package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GitlabSubscriptionBudgetCapUserOverride.
 */
public class GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder extends CgTypeBuilder<GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder> {

    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder() {
        super("GitlabSubscriptionBudgetCapUserOverrideConnection");
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder edges(Consumer<GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder> selection) {
        return $_field("edges", new GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder edges(GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder edges(Consumer<GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder edges(GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder nodes(Consumer<GitlabSubscriptionBudgetCapUserOverrideCgBuilder> selection) {
        return $_field("nodes", new GitlabSubscriptionBudgetCapUserOverrideCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder nodes(GitlabSubscriptionBudgetCapUserOverrideCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder nodes(Consumer<GitlabSubscriptionBudgetCapUserOverrideCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GitlabSubscriptionBudgetCapUserOverrideCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder nodes(GitlabSubscriptionBudgetCapUserOverrideCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
