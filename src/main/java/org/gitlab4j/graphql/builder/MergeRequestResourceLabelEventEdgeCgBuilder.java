package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestResourceLabelEventEdgeCgBuilder extends CgTypeBuilder<MergeRequestResourceLabelEventEdgeCgBuilder> {

    public MergeRequestResourceLabelEventEdgeCgBuilder() {
        super("MergeRequestResourceLabelEventEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestResourceLabelEventEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestResourceLabelEventEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestResourceLabelEventEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestResourceLabelEventEdgeCgBuilder node(Consumer<MergeRequestResourceLabelEventCgBuilder> selection) {
        return $_field("node", new MergeRequestResourceLabelEventCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestResourceLabelEventEdgeCgBuilder node(MergeRequestResourceLabelEventCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestResourceLabelEventEdgeCgBuilder node(Consumer<MergeRequestResourceLabelEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestResourceLabelEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestResourceLabelEventEdgeCgBuilder node(MergeRequestResourceLabelEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
