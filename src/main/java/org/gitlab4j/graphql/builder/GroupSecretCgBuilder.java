package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a group secret
 */
public class GroupSecretCgBuilder extends CgTypeBuilder<GroupSecretCgBuilder> {

    public GroupSecretCgBuilder() {
        super("GroupSecret");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupSecretCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("environment");
        $_field("metadataVersion");
        $_field("name");
        $_field("protected");
        $_field("status");
        return this;
    }

    /**
     * Timestamp when the secret creation started.
     */
    public GroupSecretCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the secret creation started.
     */
    public GroupSecretCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the group secret.
     */
    public GroupSecretCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the group secret.
     */
    public GroupSecretCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environments that can access the secret.
     */
    public GroupSecretCgBuilder environment() {
        return $_field("environment");
    }

    /**
     * Environments that can access the secret.
     */
    public GroupSecretCgBuilder environment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the secret belongs to.
     */
    public GroupSecretCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group the secret belongs to.
     */
    public GroupSecretCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group the secret belongs to.
     */
    public GroupSecretCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the secret belongs to.
     */
    public GroupSecretCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current metadata version of the group secret.
     */
    public GroupSecretCgBuilder metadataVersion() {
        return $_field("metadataVersion");
    }

    /**
     * Current metadata version of the group secret.
     */
    public GroupSecretCgBuilder metadataVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadataVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the group secret.
     */
    public GroupSecretCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the group secret.
     */
    public GroupSecretCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the secret is only accessible from protected branches.
     */
    public GroupSecretCgBuilder protected_() {
        return $_field("protected");
    }

    /**
     * Whether the secret is only accessible from protected branches.
     */
    public GroupSecretCgBuilder protected_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protected", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rotation configuration for the secret.
     */
    public GroupSecretCgBuilder rotationInfo(Consumer<SecretRotationInfoCgBuilder> selection) {
        return $_field("rotationInfo", new SecretRotationInfoCgBuilder(), selection);
    }

    /**
     * Rotation configuration for the secret.
     */
    public GroupSecretCgBuilder rotationInfo(SecretRotationInfoCgBuilder selection) {
        return $_field("rotationInfo", selection);
    }

    /**
     * Rotation configuration for the secret.
     */
    public GroupSecretCgBuilder rotationInfo(Consumer<SecretRotationInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rotationInfo", new SecretRotationInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rotation configuration for the secret.
     */
    public GroupSecretCgBuilder rotationInfo(SecretRotationInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rotationInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Computed lifecycle status of the secret, based on timestamps.
     */
    public GroupSecretCgBuilder status() {
        return $_field("status");
    }

    /**
     * Computed lifecycle status of the secret, based on timestamps.
     */
    public GroupSecretCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
