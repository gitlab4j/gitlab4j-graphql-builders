package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Permissions the current user has on a group secrets manager.
 */
public class GroupSecretsManagerPermissionsCgBuilder extends CgTypeBuilder<GroupSecretsManagerPermissionsCgBuilder> {

    public GroupSecretsManagerPermissionsCgBuilder() {
        super("GroupSecretsManagerPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupSecretsManagerPermissionsCgBuilder $_addAllFields() {
        $_field("createSecrets");
        $_field("deleteSecrets");
        $_field("readMetadata");
        $_field("updateSecrets");
        return this;
    }

    /**
     * Indicates the user can create secrets in this group secrets manager.
     */
    public GroupSecretsManagerPermissionsCgBuilder createSecrets() {
        return $_field("createSecrets");
    }

    /**
     * Indicates the user can create secrets in this group secrets manager.
     */
    public GroupSecretsManagerPermissionsCgBuilder createSecrets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createSecrets", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can delete secrets in this group secrets manager.
     */
    public GroupSecretsManagerPermissionsCgBuilder deleteSecrets() {
        return $_field("deleteSecrets");
    }

    /**
     * Indicates the user can delete secrets in this group secrets manager.
     */
    public GroupSecretsManagerPermissionsCgBuilder deleteSecrets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteSecrets", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can read secret metadata in this group secrets manager.
     */
    public GroupSecretsManagerPermissionsCgBuilder readMetadata() {
        return $_field("readMetadata");
    }

    /**
     * Indicates the user can read secret metadata in this group secrets manager.
     */
    public GroupSecretsManagerPermissionsCgBuilder readMetadata(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readMetadata", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can update secrets in this group secrets manager.
     */
    public GroupSecretsManagerPermissionsCgBuilder updateSecrets() {
        return $_field("updateSecrets");
    }

    /**
     * Indicates the user can update secrets in this group secrets manager.
     */
    public GroupSecretsManagerPermissionsCgBuilder updateSecrets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateSecrets", new CgFieldBuilder.WithoutArgs(), options);
    }
}
