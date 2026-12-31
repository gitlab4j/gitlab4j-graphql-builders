package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GitlabSubscriptionUsageUserEdgeCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageUserEdgeCgBuilder> {

    public GitlabSubscriptionUsageUserEdgeCgBuilder() {
        super("GitlabSubscriptionUsageUserEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageUserEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabSubscriptionUsageUserEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabSubscriptionUsageUserEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionUsageUserEdgeCgBuilder node(Consumer<GitlabSubscriptionUsageUserCgBuilder> selection) {
        return $_field("node", new GitlabSubscriptionUsageUserCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionUsageUserEdgeCgBuilder node(GitlabSubscriptionUsageUserCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionUsageUserEdgeCgBuilder node(Consumer<GitlabSubscriptionUsageUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GitlabSubscriptionUsageUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionUsageUserEdgeCgBuilder node(GitlabSubscriptionUsageUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
