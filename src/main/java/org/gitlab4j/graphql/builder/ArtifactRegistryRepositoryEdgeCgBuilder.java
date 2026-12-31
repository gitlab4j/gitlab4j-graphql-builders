package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ArtifactRegistryRepositoryEdgeCgBuilder extends CgTypeBuilder<ArtifactRegistryRepositoryEdgeCgBuilder> {

    public ArtifactRegistryRepositoryEdgeCgBuilder() {
        super("ArtifactRegistryRepositoryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ArtifactRegistryRepositoryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryRepositoryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryRepositoryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryRepositoryEdgeCgBuilder node(Consumer<ArtifactRegistryRepositoryCgBuilder> selection) {
        return $_field("node", new ArtifactRegistryRepositoryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryRepositoryEdgeCgBuilder node(ArtifactRegistryRepositoryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryRepositoryEdgeCgBuilder node(Consumer<ArtifactRegistryRepositoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ArtifactRegistryRepositoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryRepositoryEdgeCgBuilder node(ArtifactRegistryRepositoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
