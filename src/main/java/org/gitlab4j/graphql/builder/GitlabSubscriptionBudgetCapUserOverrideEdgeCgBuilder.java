package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder extends CgTypeBuilder<GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder> {

    public GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder() {
        super("GitlabSubscriptionBudgetCapUserOverrideEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder node(Consumer<GitlabSubscriptionBudgetCapUserOverrideCgBuilder> selection) {
        return $_field("node", new GitlabSubscriptionBudgetCapUserOverrideCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder node(GitlabSubscriptionBudgetCapUserOverrideCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder node(Consumer<GitlabSubscriptionBudgetCapUserOverrideCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GitlabSubscriptionBudgetCapUserOverrideCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionBudgetCapUserOverrideEdgeCgBuilder node(GitlabSubscriptionBudgetCapUserOverrideCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
