package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestReviewerEdgeCgBuilder extends CgTypeBuilder<MergeRequestReviewerEdgeCgBuilder> {

    public MergeRequestReviewerEdgeCgBuilder() {
        super("MergeRequestReviewerEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestReviewerEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestReviewerEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestReviewerEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestReviewerEdgeCgBuilder node(Consumer<MergeRequestReviewerCgBuilder> selection) {
        return $_field("node", new MergeRequestReviewerCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestReviewerEdgeCgBuilder node(MergeRequestReviewerCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestReviewerEdgeCgBuilder node(Consumer<MergeRequestReviewerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestReviewerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestReviewerEdgeCgBuilder node(MergeRequestReviewerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
