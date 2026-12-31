package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestAssigneeEdgeCgBuilder extends CgTypeBuilder<MergeRequestAssigneeEdgeCgBuilder> {

    public MergeRequestAssigneeEdgeCgBuilder() {
        super("MergeRequestAssigneeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestAssigneeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestAssigneeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestAssigneeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestAssigneeEdgeCgBuilder node(Consumer<MergeRequestAssigneeCgBuilder> selection) {
        return $_field("node", new MergeRequestAssigneeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestAssigneeEdgeCgBuilder node(MergeRequestAssigneeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestAssigneeEdgeCgBuilder node(Consumer<MergeRequestAssigneeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestAssigneeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestAssigneeEdgeCgBuilder node(MergeRequestAssigneeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
