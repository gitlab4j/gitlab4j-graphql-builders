package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestParticipantEdgeCgBuilder extends CgTypeBuilder<MergeRequestParticipantEdgeCgBuilder> {

    public MergeRequestParticipantEdgeCgBuilder() {
        super("MergeRequestParticipantEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestParticipantEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestParticipantEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestParticipantEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestParticipantEdgeCgBuilder node(Consumer<MergeRequestParticipantCgBuilder> selection) {
        return $_field("node", new MergeRequestParticipantCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestParticipantEdgeCgBuilder node(MergeRequestParticipantCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestParticipantEdgeCgBuilder node(Consumer<MergeRequestParticipantCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestParticipantCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestParticipantEdgeCgBuilder node(MergeRequestParticipantCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
