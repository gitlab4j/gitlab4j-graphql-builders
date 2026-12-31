package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GitlabTrialUsageUser.
 */
public class GitlabTrialUsageUserConnectionCgBuilder extends CgTypeBuilder<GitlabTrialUsageUserConnectionCgBuilder> {

    public GitlabTrialUsageUserConnectionCgBuilder() {
        super("GitlabTrialUsageUserConnection");
    }

    /**
     * A list of edges.
     */
    public GitlabTrialUsageUserConnectionCgBuilder edges(Consumer<GitlabTrialUsageUserEdgeCgBuilder> selection) {
        return $_field("edges", new GitlabTrialUsageUserEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GitlabTrialUsageUserConnectionCgBuilder edges(GitlabTrialUsageUserEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GitlabTrialUsageUserConnectionCgBuilder edges(Consumer<GitlabTrialUsageUserEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GitlabTrialUsageUserEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GitlabTrialUsageUserConnectionCgBuilder edges(GitlabTrialUsageUserEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabTrialUsageUserConnectionCgBuilder nodes(Consumer<GitlabTrialUsageUserCgBuilder> selection) {
        return $_field("nodes", new GitlabTrialUsageUserCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabTrialUsageUserConnectionCgBuilder nodes(GitlabTrialUsageUserCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GitlabTrialUsageUserConnectionCgBuilder nodes(Consumer<GitlabTrialUsageUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GitlabTrialUsageUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GitlabTrialUsageUserConnectionCgBuilder nodes(GitlabTrialUsageUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabTrialUsageUserConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabTrialUsageUserConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabTrialUsageUserConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GitlabTrialUsageUserConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
