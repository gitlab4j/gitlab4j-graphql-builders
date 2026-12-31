package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ArtifactRegistryNpmDistTagEdgeCgBuilder extends CgTypeBuilder<ArtifactRegistryNpmDistTagEdgeCgBuilder> {

    public ArtifactRegistryNpmDistTagEdgeCgBuilder() {
        super("ArtifactRegistryNpmDistTagEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ArtifactRegistryNpmDistTagEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryNpmDistTagEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryNpmDistTagEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryNpmDistTagEdgeCgBuilder node(Consumer<ArtifactRegistryNpmDistTagCgBuilder> selection) {
        return $_field("node", new ArtifactRegistryNpmDistTagCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryNpmDistTagEdgeCgBuilder node(ArtifactRegistryNpmDistTagCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryNpmDistTagEdgeCgBuilder node(Consumer<ArtifactRegistryNpmDistTagCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ArtifactRegistryNpmDistTagCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryNpmDistTagEdgeCgBuilder node(ArtifactRegistryNpmDistTagCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
