package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Permissions the current user has on a project secrets manager.
 */
public class ProjectSecretsManagerPermissionsCgBuilder extends CgTypeBuilder<ProjectSecretsManagerPermissionsCgBuilder> {

    public ProjectSecretsManagerPermissionsCgBuilder() {
        super("ProjectSecretsManagerPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSecretsManagerPermissionsCgBuilder $_addAllFields() {
        $_field("createSecrets");
        $_field("deleteSecrets");
        $_field("readMetadata");
        $_field("updateSecrets");
        return this;
    }

    /**
     * Indicates the user can create secrets in this project secrets manager.
     */
    public ProjectSecretsManagerPermissionsCgBuilder createSecrets() {
        return $_field("createSecrets");
    }

    /**
     * Indicates the user can create secrets in this project secrets manager.
     */
    public ProjectSecretsManagerPermissionsCgBuilder createSecrets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createSecrets", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can delete secrets in this project secrets manager.
     */
    public ProjectSecretsManagerPermissionsCgBuilder deleteSecrets() {
        return $_field("deleteSecrets");
    }

    /**
     * Indicates the user can delete secrets in this project secrets manager.
     */
    public ProjectSecretsManagerPermissionsCgBuilder deleteSecrets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteSecrets", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can read secret metadata in this project secrets manager.
     */
    public ProjectSecretsManagerPermissionsCgBuilder readMetadata() {
        return $_field("readMetadata");
    }

    /**
     * Indicates the user can read secret metadata in this project secrets manager.
     */
    public ProjectSecretsManagerPermissionsCgBuilder readMetadata(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readMetadata", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can update secrets in this project secrets manager.
     */
    public ProjectSecretsManagerPermissionsCgBuilder updateSecrets() {
        return $_field("updateSecrets");
    }

    /**
     * Indicates the user can update secrets in this project secrets manager.
     */
    public ProjectSecretsManagerPermissionsCgBuilder updateSecrets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateSecrets", new CgFieldBuilder.WithoutArgs(), options);
    }
}
