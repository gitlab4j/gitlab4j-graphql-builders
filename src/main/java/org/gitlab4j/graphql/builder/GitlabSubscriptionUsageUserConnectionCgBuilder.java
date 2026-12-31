package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GitlabSubscriptionUsageUser.
 */
public class GitlabSubscriptionUsageUserConnectionCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageUserConnectionCgBuilder> {

    public GitlabSubscriptionUsageUserConnectionCgBuilder() {
        super("GitlabSubscriptionUsageUserConnection");
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder edges(Consumer<GitlabSubscriptionUsageUserEdgeCgBuilder> selection) {
        return $_field("edges", new GitlabSubscriptionUsageUserEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder edges(GitlabSubscriptionUsageUserEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder edges(Consumer<GitlabSubscriptionUsageUserEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GitlabSubscriptionUsageUserEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder edges(GitlabSubscriptionUsageUserEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder nodes(Consumer<GitlabSubscriptionUsageUserCgBuilder> selection) {
        return $_field("nodes", new GitlabSubscriptionUsageUserCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder nodes(GitlabSubscriptionUsageUserCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder nodes(Consumer<GitlabSubscriptionUsageUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GitlabSubscriptionUsageUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder nodes(GitlabSubscriptionUsageUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionUsageUserConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
