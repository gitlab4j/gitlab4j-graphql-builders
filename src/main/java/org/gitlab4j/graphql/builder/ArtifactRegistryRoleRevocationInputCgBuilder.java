package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Single Artifact Registry role revocation. Names no role: a user holds one role per resource, and revoking removes it.
 */
public class ArtifactRegistryRoleRevocationInputCgBuilder extends CgInputBuilder<ArtifactRegistryRoleRevocationInputCgBuilder> {

    public ArtifactRegistryRoleRevocationInputCgBuilder() {
        super("ArtifactRegistryRoleRevocationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ArtifactRegistryRoleRevocationInputCgBuilder $_addAllFields() {
        $_field("assigneeId");
        $_field("resourceId");
        return this;
    }

    /**
     * Global ID of the user to revoke the role from.
     */
    public ArtifactRegistryRoleRevocationInputCgBuilder assigneeId() {
        return $_field("assigneeId");
    }

    /**
     * Global ID of the user to revoke the role from.
     */
    public ArtifactRegistryRoleRevocationInputCgBuilder assigneeId(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeId", options);
    }

    /**
     * UUID of the Artifact Registry resource (repository or namespace) the role is assigned on.
     */
    public ArtifactRegistryRoleRevocationInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * UUID of the Artifact Registry resource (repository or namespace) the role is assigned on.
     */
    public ArtifactRegistryRoleRevocationInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }
}
