package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestWorkItemRelationEdgeCgBuilder extends CgTypeBuilder<MergeRequestWorkItemRelationEdgeCgBuilder> {

    public MergeRequestWorkItemRelationEdgeCgBuilder() {
        super("MergeRequestWorkItemRelationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestWorkItemRelationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestWorkItemRelationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestWorkItemRelationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestWorkItemRelationEdgeCgBuilder node(Consumer<MergeRequestWorkItemRelationCgBuilder> selection) {
        return $_field("node", new MergeRequestWorkItemRelationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestWorkItemRelationEdgeCgBuilder node(MergeRequestWorkItemRelationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestWorkItemRelationEdgeCgBuilder node(Consumer<MergeRequestWorkItemRelationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestWorkItemRelationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestWorkItemRelationEdgeCgBuilder node(MergeRequestWorkItemRelationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
