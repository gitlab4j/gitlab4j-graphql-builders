package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ArtifactRegistryManifestEdgeCgBuilder extends CgTypeBuilder<ArtifactRegistryManifestEdgeCgBuilder> {

    public ArtifactRegistryManifestEdgeCgBuilder() {
        super("ArtifactRegistryManifestEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ArtifactRegistryManifestEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryManifestEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryManifestEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryManifestEdgeCgBuilder node(Consumer<ArtifactRegistryManifestCgBuilder> selection) {
        return $_field("node", new ArtifactRegistryManifestCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryManifestEdgeCgBuilder node(ArtifactRegistryManifestCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryManifestEdgeCgBuilder node(Consumer<ArtifactRegistryManifestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ArtifactRegistryManifestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryManifestEdgeCgBuilder node(ArtifactRegistryManifestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
