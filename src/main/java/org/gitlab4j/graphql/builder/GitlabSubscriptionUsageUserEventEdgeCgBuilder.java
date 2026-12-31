package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GitlabSubscriptionUsageUserEventEdgeCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageUserEventEdgeCgBuilder> {

    public GitlabSubscriptionUsageUserEventEdgeCgBuilder() {
        super("GitlabSubscriptionUsageUserEventEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageUserEventEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabSubscriptionUsageUserEventEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabSubscriptionUsageUserEventEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionUsageUserEventEdgeCgBuilder node(Consumer<GitlabSubscriptionUsageUserEventCgBuilder> selection) {
        return $_field("node", new GitlabSubscriptionUsageUserEventCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionUsageUserEventEdgeCgBuilder node(GitlabSubscriptionUsageUserEventCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionUsageUserEventEdgeCgBuilder node(Consumer<GitlabSubscriptionUsageUserEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GitlabSubscriptionUsageUserEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionUsageUserEventEdgeCgBuilder node(GitlabSubscriptionUsageUserEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
