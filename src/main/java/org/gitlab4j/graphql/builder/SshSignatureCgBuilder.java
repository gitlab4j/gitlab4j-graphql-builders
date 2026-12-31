package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * SSH signature for a signed commit
 */
public class SshSignatureCgBuilder extends CgTypeBuilder<SshSignatureCgBuilder> {

    public SshSignatureCgBuilder() {
        super("SshSignature");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SshSignatureCgBuilder $_addAllFields() {
        $_field("commitSha");
        $_field("keyFingerprintSha256");
        $_field("verificationStatus");
        return this;
    }

    /**
     * SHA of the associated commit.
     */
    public SshSignatureCgBuilder commitSha() {
        return $_field("commitSha");
    }

    /**
     * SHA of the associated commit.
     */
    public SshSignatureCgBuilder commitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SSH key used for the signature.
     */
    public SshSignatureCgBuilder key(Consumer<KeyCgBuilder> selection) {
        return $_field("key", new KeyCgBuilder(), selection);
    }

    /**
     * SSH key used for the signature.
     */
    public SshSignatureCgBuilder key(KeyCgBuilder selection) {
        return $_field("key", selection);
    }

    /**
     * SSH key used for the signature.
     */
    public SshSignatureCgBuilder key(Consumer<KeyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new KeyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SSH key used for the signature.
     */
    public SshSignatureCgBuilder key(KeyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fingerprint of the key.
     */
    public SshSignatureCgBuilder keyFingerprintSha256() {
        return $_field("keyFingerprintSha256");
    }

    /**
     * Fingerprint of the key.
     */
    public SshSignatureCgBuilder keyFingerprintSha256(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keyFingerprintSha256", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the associated commit.
     */
    public SshSignatureCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the associated commit.
     */
    public SshSignatureCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the associated commit.
     */
    public SshSignatureCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the associated commit.
     */
    public SshSignatureCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the key.
     */
    public SshSignatureCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User associated with the key.
     */
    public SshSignatureCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the key.
     */
    public SshSignatureCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the key.
     */
    public SshSignatureCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates verification status of the associated key or certificate.
     */
    public SshSignatureCgBuilder verificationStatus() {
        return $_field("verificationStatus");
    }

    /**
     * Indicates verification status of the associated key or certificate.
     */
    public SshSignatureCgBuilder verificationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }
}
