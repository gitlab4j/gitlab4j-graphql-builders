package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GitlabTrialUsageUserEdgeCgBuilder extends CgTypeBuilder<GitlabTrialUsageUserEdgeCgBuilder> {

    public GitlabTrialUsageUserEdgeCgBuilder() {
        super("GitlabTrialUsageUserEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabTrialUsageUserEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabTrialUsageUserEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabTrialUsageUserEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabTrialUsageUserEdgeCgBuilder node(Consumer<GitlabTrialUsageUserCgBuilder> selection) {
        return $_field("node", new GitlabTrialUsageUserCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabTrialUsageUserEdgeCgBuilder node(GitlabTrialUsageUserCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabTrialUsageUserEdgeCgBuilder node(Consumer<GitlabTrialUsageUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GitlabTrialUsageUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabTrialUsageUserEdgeCgBuilder node(GitlabTrialUsageUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
