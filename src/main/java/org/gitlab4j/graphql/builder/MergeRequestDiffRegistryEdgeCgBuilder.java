package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestDiffRegistryEdgeCgBuilder extends CgTypeBuilder<MergeRequestDiffRegistryEdgeCgBuilder> {

    public MergeRequestDiffRegistryEdgeCgBuilder() {
        super("MergeRequestDiffRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestDiffRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestDiffRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestDiffRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestDiffRegistryEdgeCgBuilder node(Consumer<MergeRequestDiffRegistryCgBuilder> selection) {
        return $_field("node", new MergeRequestDiffRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestDiffRegistryEdgeCgBuilder node(MergeRequestDiffRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestDiffRegistryEdgeCgBuilder node(Consumer<MergeRequestDiffRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestDiffRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestDiffRegistryEdgeCgBuilder node(MergeRequestDiffRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
