package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ReleaseSourceEdgeCgBuilder extends CgTypeBuilder<ReleaseSourceEdgeCgBuilder> {

    public ReleaseSourceEdgeCgBuilder() {
        super("ReleaseSourceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseSourceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ReleaseSourceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ReleaseSourceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseSourceEdgeCgBuilder node(Consumer<ReleaseSourceCgBuilder> selection) {
        return $_field("node", new ReleaseSourceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseSourceEdgeCgBuilder node(ReleaseSourceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseSourceEdgeCgBuilder node(Consumer<ReleaseSourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ReleaseSourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseSourceEdgeCgBuilder node(ReleaseSourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
