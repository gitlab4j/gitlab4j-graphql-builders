package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdArtifactSourceEdgeCgBuilder extends CgTypeBuilder<CdArtifactSourceEdgeCgBuilder> {

    public CdArtifactSourceEdgeCgBuilder() {
        super("CdArtifactSourceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdArtifactSourceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdArtifactSourceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdArtifactSourceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdArtifactSourceEdgeCgBuilder node(Consumer<CdArtifactSourceCgBuilder> selection) {
        return $_field("node", new CdArtifactSourceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdArtifactSourceEdgeCgBuilder node(CdArtifactSourceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdArtifactSourceEdgeCgBuilder node(Consumer<CdArtifactSourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdArtifactSourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdArtifactSourceEdgeCgBuilder node(CdArtifactSourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
