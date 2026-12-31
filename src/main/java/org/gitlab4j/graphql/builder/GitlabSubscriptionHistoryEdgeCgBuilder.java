package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GitlabSubscriptionHistoryEdgeCgBuilder extends CgTypeBuilder<GitlabSubscriptionHistoryEdgeCgBuilder> {

    public GitlabSubscriptionHistoryEdgeCgBuilder() {
        super("GitlabSubscriptionHistoryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionHistoryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabSubscriptionHistoryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GitlabSubscriptionHistoryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionHistoryEdgeCgBuilder node(Consumer<GitlabSubscriptionHistoryCgBuilder> selection) {
        return $_field("node", new GitlabSubscriptionHistoryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionHistoryEdgeCgBuilder node(GitlabSubscriptionHistoryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionHistoryEdgeCgBuilder node(Consumer<GitlabSubscriptionHistoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GitlabSubscriptionHistoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GitlabSubscriptionHistoryEdgeCgBuilder node(GitlabSubscriptionHistoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
