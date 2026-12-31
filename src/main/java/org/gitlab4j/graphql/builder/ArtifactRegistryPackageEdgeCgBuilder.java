package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ArtifactRegistryPackageEdgeCgBuilder extends CgTypeBuilder<ArtifactRegistryPackageEdgeCgBuilder> {

    public ArtifactRegistryPackageEdgeCgBuilder() {
        super("ArtifactRegistryPackageEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ArtifactRegistryPackageEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryPackageEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryPackageEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryPackageEdgeCgBuilder node(Consumer<ArtifactRegistryPackageCgBuilder> selection) {
        return $_field("node", new ArtifactRegistryPackageCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryPackageEdgeCgBuilder node(ArtifactRegistryPackageCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryPackageEdgeCgBuilder node(Consumer<ArtifactRegistryPackageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ArtifactRegistryPackageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryPackageEdgeCgBuilder node(ArtifactRegistryPackageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
