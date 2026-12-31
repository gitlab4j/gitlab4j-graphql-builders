package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Single Artifact Registry role assignment.
 */
public class ArtifactRegistryRoleAssignmentInputCgBuilder extends CgInputBuilder<ArtifactRegistryRoleAssignmentInputCgBuilder> {

    public ArtifactRegistryRoleAssignmentInputCgBuilder() {
        super("ArtifactRegistryRoleAssignmentInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ArtifactRegistryRoleAssignmentInputCgBuilder $_addAllFields() {
        $_field("assigneeId");
        $_field("resourceId");
        $_field("role");
        return this;
    }

    /**
     * Global ID of the user to grant the role to.
     */
    public ArtifactRegistryRoleAssignmentInputCgBuilder assigneeId() {
        return $_field("assigneeId");
    }

    /**
     * Global ID of the user to grant the role to.
     */
    public ArtifactRegistryRoleAssignmentInputCgBuilder assigneeId(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeId", options);
    }

    /**
     * UUID of the Artifact Registry resource (repository or namespace) the role applies to.
     */
    public ArtifactRegistryRoleAssignmentInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * UUID of the Artifact Registry resource (repository or namespace) the role applies to.
     */
    public ArtifactRegistryRoleAssignmentInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }

    /**
     * Artifact Registry role to grant.
     */
    public ArtifactRegistryRoleAssignmentInputCgBuilder role() {
        return $_field("role");
    }

    /**
     * Artifact Registry role to grant.
     */
    public ArtifactRegistryRoleAssignmentInputCgBuilder role(Consumer<CgInputFieldBuilder> options) {
        return $_field("role", options);
    }
}
