package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestSavedViewEdgeCgBuilder extends CgTypeBuilder<MergeRequestSavedViewEdgeCgBuilder> {

    public MergeRequestSavedViewEdgeCgBuilder() {
        super("MergeRequestSavedViewEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestSavedViewEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestSavedViewEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestSavedViewEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestSavedViewEdgeCgBuilder node(Consumer<MergeRequestSavedViewCgBuilder> selection) {
        return $_field("node", new MergeRequestSavedViewCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestSavedViewEdgeCgBuilder node(MergeRequestSavedViewCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestSavedViewEdgeCgBuilder node(Consumer<MergeRequestSavedViewCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestSavedViewCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestSavedViewEdgeCgBuilder node(MergeRequestSavedViewCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
