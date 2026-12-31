package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GPG signature for a signed commit
 */
public class GpgSignatureCgBuilder extends CgTypeBuilder<GpgSignatureCgBuilder> {

    public GpgSignatureCgBuilder() {
        super("GpgSignature");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GpgSignatureCgBuilder $_addAllFields() {
        $_field("commitSha");
        $_field("gpgKeyPrimaryKeyid");
        $_field("gpgKeyUserEmail");
        $_field("gpgKeyUserName");
        $_field("verificationStatus");
        return this;
    }

    /**
     * SHA of the associated commit.
     */
    public GpgSignatureCgBuilder commitSha() {
        return $_field("commitSha");
    }

    /**
     * SHA of the associated commit.
     */
    public GpgSignatureCgBuilder commitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the GPG key.
     */
    public GpgSignatureCgBuilder gpgKeyPrimaryKeyid() {
        return $_field("gpgKeyPrimaryKeyid");
    }

    /**
     * ID of the GPG key.
     */
    public GpgSignatureCgBuilder gpgKeyPrimaryKeyid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gpgKeyPrimaryKeyid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User email associated with the GPG key.
     */
    public GpgSignatureCgBuilder gpgKeyUserEmail() {
        return $_field("gpgKeyUserEmail");
    }

    /**
     * User email associated with the GPG key.
     */
    public GpgSignatureCgBuilder gpgKeyUserEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gpgKeyUserEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User name associated with the GPG key.
     */
    public GpgSignatureCgBuilder gpgKeyUserName() {
        return $_field("gpgKeyUserName");
    }

    /**
     * User name associated with the GPG key.
     */
    public GpgSignatureCgBuilder gpgKeyUserName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gpgKeyUserName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the associated commit.
     */
    public GpgSignatureCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the associated commit.
     */
    public GpgSignatureCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the associated commit.
     */
    public GpgSignatureCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the associated commit.
     */
    public GpgSignatureCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the key.
     */
    public GpgSignatureCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User associated with the key.
     */
    public GpgSignatureCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the key.
     */
    public GpgSignatureCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the key.
     */
    public GpgSignatureCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates verification status of the associated key or certificate.
     */
    public GpgSignatureCgBuilder verificationStatus() {
        return $_field("verificationStatus");
    }

    /**
     * Indicates verification status of the associated key or certificate.
     */
    public GpgSignatureCgBuilder verificationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }
}
