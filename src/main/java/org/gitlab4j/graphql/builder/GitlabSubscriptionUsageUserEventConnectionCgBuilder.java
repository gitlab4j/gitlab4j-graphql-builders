package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GitlabSubscriptionUsageUserEvent.
 */
public class GitlabSubscriptionUsageUserEventConnectionCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageUserEventConnectionCgBuilder> {

    public GitlabSubscriptionUsageUserEventConnectionCgBuilder() {
        super("GitlabSubscriptionUsageUserEventConnection");
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder edges(Consumer<GitlabSubscriptionUsageUserEventEdgeCgBuilder> selection) {
        return $_field("edges", new GitlabSubscriptionUsageUserEventEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder edges(GitlabSubscriptionUsageUserEventEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder edges(Consumer<GitlabSubscriptionUsageUserEventEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GitlabSubscriptionUsageUserEventEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder edges(GitlabSubscriptionUsageUserEventEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder nodes(Consumer<GitlabSubscriptionUsageUserEventCgBuilder> selection) {
        return $_field("nodes", new GitlabSubscriptionUsageUserEventCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder nodes(GitlabSubscriptionUsageUserEventCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder nodes(Consumer<GitlabSubscriptionUsageUserEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GitlabSubscriptionUsageUserEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder nodes(GitlabSubscriptionUsageUserEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionUsageUserEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
