package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestDiffEdgeCgBuilder extends CgTypeBuilder<MergeRequestDiffEdgeCgBuilder> {

    public MergeRequestDiffEdgeCgBuilder() {
        super("MergeRequestDiffEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestDiffEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestDiffEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestDiffEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestDiffEdgeCgBuilder node(Consumer<MergeRequestDiffCgBuilder> selection) {
        return $_field("node", new MergeRequestDiffCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestDiffEdgeCgBuilder node(MergeRequestDiffCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestDiffEdgeCgBuilder node(Consumer<MergeRequestDiffCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestDiffCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestDiffEdgeCgBuilder node(MergeRequestDiffCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
