package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiJobArtifactEdgeCgBuilder extends CgTypeBuilder<CiJobArtifactEdgeCgBuilder> {

    public CiJobArtifactEdgeCgBuilder() {
        super("CiJobArtifactEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobArtifactEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobArtifactEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobArtifactEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobArtifactEdgeCgBuilder node(Consumer<CiJobArtifactCgBuilder> selection) {
        return $_field("node", new CiJobArtifactCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobArtifactEdgeCgBuilder node(CiJobArtifactCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobArtifactEdgeCgBuilder node(Consumer<CiJobArtifactCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiJobArtifactCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobArtifactEdgeCgBuilder node(CiJobArtifactCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
