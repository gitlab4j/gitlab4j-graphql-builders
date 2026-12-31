package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a group secrets manager.
 */
public class GroupSecretsManagerCgBuilder extends CgTypeBuilder<GroupSecretsManagerCgBuilder> {

    public GroupSecretsManagerCgBuilder() {
        super("GroupSecretsManager");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupSecretsManagerCgBuilder $_addAllFields() {
        $_field("status");
        return this;
    }

    /**
     * Group the secrets manager belongs to.
     */
    public GroupSecretsManagerCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group the secrets manager belongs to.
     */
    public GroupSecretsManagerCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group the secrets manager belongs to.
     */
    public GroupSecretsManagerCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the secrets manager belongs to.
     */
    public GroupSecretsManagerCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the instance is in strict read-only mode (Geo secondary or maintenance mode). No secrets or permissions can be created, updated, or deleted while it is true. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupSecretsManagerCgBuilder readOnly() {
        return $_field("readOnly");
    }

    /**
     * Whether the instance is in strict read-only mode (Geo secondary or maintenance mode). No secrets or permissions can be created, updated, or deleted while it is true. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupSecretsManagerCgBuilder readOnly(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readOnly", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the group secrets manager.
     */
    public GroupSecretsManagerCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the group secrets manager.
     */
    public GroupSecretsManagerCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupSecretsManagerCgBuilder userPermissions(Consumer<GroupSecretsManagerPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new GroupSecretsManagerPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupSecretsManagerCgBuilder userPermissions(GroupSecretsManagerPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupSecretsManagerCgBuilder userPermissions(Consumer<GroupSecretsManagerPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new GroupSecretsManagerPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupSecretsManagerCgBuilder userPermissions(GroupSecretsManagerPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the Secrets Manager entitlement does not allow secrets or their permissions to be created or updated. Null when it allows them. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupSecretsManagerCgBuilder writeDenialReason() {
        return $_field("writeDenialReason");
    }

    /**
     * Reason the Secrets Manager entitlement does not allow secrets or their permissions to be created or updated. Null when it allows them. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupSecretsManagerCgBuilder writeDenialReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("writeDenialReason", new CgFieldBuilder.WithoutArgs(), options);
    }
}
