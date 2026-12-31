package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ArtifactRegistryRoleAssignment.
 */
public class ArtifactRegistryRoleAssignmentConnectionCgBuilder extends CgTypeBuilder<ArtifactRegistryRoleAssignmentConnectionCgBuilder> {

    public ArtifactRegistryRoleAssignmentConnectionCgBuilder() {
        super("ArtifactRegistryRoleAssignmentConnection");
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder edges(Consumer<ArtifactRegistryRoleAssignmentEdgeCgBuilder> selection) {
        return $_field("edges", new ArtifactRegistryRoleAssignmentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder edges(ArtifactRegistryRoleAssignmentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder edges(Consumer<ArtifactRegistryRoleAssignmentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ArtifactRegistryRoleAssignmentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder edges(ArtifactRegistryRoleAssignmentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder nodes(Consumer<ArtifactRegistryRoleAssignmentCgBuilder> selection) {
        return $_field("nodes", new ArtifactRegistryRoleAssignmentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder nodes(ArtifactRegistryRoleAssignmentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder nodes(Consumer<ArtifactRegistryRoleAssignmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ArtifactRegistryRoleAssignmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder nodes(ArtifactRegistryRoleAssignmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryRoleAssignmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
