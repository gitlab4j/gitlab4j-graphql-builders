package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A direct role assignment. A user, the Artifact Registry role they hold, and the resource it is assigned on. Does not represent inherited access.
 */
public class ArtifactRegistryRoleAssignmentCgBuilder extends CgTypeBuilder<ArtifactRegistryRoleAssignmentCgBuilder> {

    public ArtifactRegistryRoleAssignmentCgBuilder() {
        super("ArtifactRegistryRoleAssignment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("resourceId");
        $_field("role");
        return this;
    }

    /**
     * User the role is assigned to.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder assignee(Consumer<UserCoreCgBuilder> selection) {
        return $_field("assignee", new UserCoreCgBuilder(), selection);
    }

    /**
     * User the role is assigned to.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder assignee(UserCoreCgBuilder selection) {
        return $_field("assignee", selection);
    }

    /**
     * User the role is assigned to.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder assignee(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignee", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User the role is assigned to.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder assignee(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignee", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the assignment was created.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Time the assignment was created.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UUID of the Artifact Registry resource the role is assigned on.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * UUID of the Artifact Registry resource the role is assigned on.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder resourceId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resourceId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Assigned Artifact Registry role.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder role() {
        return $_field("role");
    }

    /**
     * Assigned Artifact Registry role.
     */
    public ArtifactRegistryRoleAssignmentCgBuilder role(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("role", new CgFieldBuilder.WithoutArgs(), options);
    }
}
