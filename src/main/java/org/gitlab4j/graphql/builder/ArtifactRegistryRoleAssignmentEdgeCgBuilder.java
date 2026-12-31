package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ArtifactRegistryRoleAssignmentEdgeCgBuilder extends CgTypeBuilder<ArtifactRegistryRoleAssignmentEdgeCgBuilder> {

    public ArtifactRegistryRoleAssignmentEdgeCgBuilder() {
        super("ArtifactRegistryRoleAssignmentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ArtifactRegistryRoleAssignmentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryRoleAssignmentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ArtifactRegistryRoleAssignmentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryRoleAssignmentEdgeCgBuilder node(Consumer<ArtifactRegistryRoleAssignmentCgBuilder> selection) {
        return $_field("node", new ArtifactRegistryRoleAssignmentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryRoleAssignmentEdgeCgBuilder node(ArtifactRegistryRoleAssignmentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryRoleAssignmentEdgeCgBuilder node(Consumer<ArtifactRegistryRoleAssignmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ArtifactRegistryRoleAssignmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ArtifactRegistryRoleAssignmentEdgeCgBuilder node(ArtifactRegistryRoleAssignmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
