package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GitlabSubscriptionHistory.
 */
public class GitlabSubscriptionHistoryConnectionCgBuilder extends CgTypeBuilder<GitlabSubscriptionHistoryConnectionCgBuilder> {

    public GitlabSubscriptionHistoryConnectionCgBuilder() {
        super("GitlabSubscriptionHistoryConnection");
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder edges(Consumer<GitlabSubscriptionHistoryEdgeCgBuilder> selection) {
        return $_field("edges", new GitlabSubscriptionHistoryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder edges(GitlabSubscriptionHistoryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder edges(Consumer<GitlabSubscriptionHistoryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GitlabSubscriptionHistoryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder edges(GitlabSubscriptionHistoryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder nodes(Consumer<GitlabSubscriptionHistoryCgBuilder> selection) {
        return $_field("nodes", new GitlabSubscriptionHistoryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder nodes(GitlabSubscriptionHistoryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder nodes(Consumer<GitlabSubscriptionHistoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GitlabSubscriptionHistoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder nodes(GitlabSubscriptionHistoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabSubscriptionHistoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
