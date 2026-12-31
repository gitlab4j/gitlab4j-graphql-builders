package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a project secret.
 */
public class ProjectSecretCgBuilder extends CgTypeBuilder<ProjectSecretCgBuilder> {

    public ProjectSecretCgBuilder() {
        super("ProjectSecret");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSecretCgBuilder $_addAllFields() {
        $_field("branch");
        $_field("createdAt");
        $_field("description");
        $_field("environment");
        $_field("metadataVersion");
        $_field("name");
        $_field("status");
        return this;
    }

    /**
     * Branches that can access the secret.
     */
    public ProjectSecretCgBuilder branch() {
        return $_field("branch");
    }

    /**
     * Branches that can access the secret.
     */
    public ProjectSecretCgBuilder branch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("branch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the secret creation started.
     */
    public ProjectSecretCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the secret creation started.
     */
    public ProjectSecretCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the project secret.
     */
    public ProjectSecretCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the project secret.
     */
    public ProjectSecretCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environments that can access the secret.
     */
    public ProjectSecretCgBuilder environment() {
        return $_field("environment");
    }

    /**
     * Environments that can access the secret.
     */
    public ProjectSecretCgBuilder environment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current metadata version of the project secret.
     */
    public ProjectSecretCgBuilder metadataVersion() {
        return $_field("metadataVersion");
    }

    /**
     * Current metadata version of the project secret.
     */
    public ProjectSecretCgBuilder metadataVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadataVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the project secret.
     */
    public ProjectSecretCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the project secret.
     */
    public ProjectSecretCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the secret belongs to.
     */
    public ProjectSecretCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the secret belongs to.
     */
    public ProjectSecretCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the secret belongs to.
     */
    public ProjectSecretCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the secret belongs to.
     */
    public ProjectSecretCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rotation configuration for the secret.
     */
    public ProjectSecretCgBuilder rotationInfo(Consumer<SecretRotationInfoCgBuilder> selection) {
        return $_field("rotationInfo", new SecretRotationInfoCgBuilder(), selection);
    }

    /**
     * Rotation configuration for the secret.
     */
    public ProjectSecretCgBuilder rotationInfo(SecretRotationInfoCgBuilder selection) {
        return $_field("rotationInfo", selection);
    }

    /**
     * Rotation configuration for the secret.
     */
    public ProjectSecretCgBuilder rotationInfo(Consumer<SecretRotationInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rotationInfo", new SecretRotationInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rotation configuration for the secret.
     */
    public ProjectSecretCgBuilder rotationInfo(SecretRotationInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rotationInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Computed lifecycle status of the secret, based on timestamps.
     */
    public ProjectSecretCgBuilder status() {
        return $_field("status");
    }

    /**
     * Computed lifecycle status of the secret, based on timestamps.
     */
    public ProjectSecretCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
