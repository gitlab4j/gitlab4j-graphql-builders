package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GoogleCloudArtifactRegistryArtifactEdgeCgBuilder extends CgTypeBuilder<GoogleCloudArtifactRegistryArtifactEdgeCgBuilder> {

    public GoogleCloudArtifactRegistryArtifactEdgeCgBuilder() {
        super("GoogleCloudArtifactRegistryArtifactEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GoogleCloudArtifactRegistryArtifactEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GoogleCloudArtifactRegistryArtifactEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GoogleCloudArtifactRegistryArtifactEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GoogleCloudArtifactRegistryArtifactEdgeCgBuilder node(Consumer<GoogleCloudArtifactRegistryArtifactCgBuilder> selection) {
        return $_field("node", new GoogleCloudArtifactRegistryArtifactCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GoogleCloudArtifactRegistryArtifactEdgeCgBuilder node(GoogleCloudArtifactRegistryArtifactCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GoogleCloudArtifactRegistryArtifactEdgeCgBuilder node(Consumer<GoogleCloudArtifactRegistryArtifactCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GoogleCloudArtifactRegistryArtifactCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GoogleCloudArtifactRegistryArtifactEdgeCgBuilder node(GoogleCloudArtifactRegistryArtifactCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
