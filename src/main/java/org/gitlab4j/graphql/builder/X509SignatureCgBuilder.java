package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * X.509 signature for a signed commit
 */
public class X509SignatureCgBuilder extends CgTypeBuilder<X509SignatureCgBuilder> {

    public X509SignatureCgBuilder() {
        super("X509Signature");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public X509SignatureCgBuilder $_addAllFields() {
        $_field("commitSha");
        $_field("verificationStatus");
        return this;
    }

    /**
     * SHA of the associated commit.
     */
    public X509SignatureCgBuilder commitSha() {
        return $_field("commitSha");
    }

    /**
     * SHA of the associated commit.
     */
    public X509SignatureCgBuilder commitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the associated commit.
     */
    public X509SignatureCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the associated commit.
     */
    public X509SignatureCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the associated commit.
     */
    public X509SignatureCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the associated commit.
     */
    public X509SignatureCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the key.
     */
    public X509SignatureCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User associated with the key.
     */
    public X509SignatureCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the key.
     */
    public X509SignatureCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the key.
     */
    public X509SignatureCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates verification status of the associated key or certificate.
     */
    public X509SignatureCgBuilder verificationStatus() {
        return $_field("verificationStatus");
    }

    /**
     * Indicates verification status of the associated key or certificate.
     */
    public X509SignatureCgBuilder verificationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Certificate used for the signature.
     */
    public X509SignatureCgBuilder x509Certificate(Consumer<X509CertificateCgBuilder> selection) {
        return $_field("x509Certificate", new X509CertificateCgBuilder(), selection);
    }

    /**
     * Certificate used for the signature.
     */
    public X509SignatureCgBuilder x509Certificate(X509CertificateCgBuilder selection) {
        return $_field("x509Certificate", selection);
    }

    /**
     * Certificate used for the signature.
     */
    public X509SignatureCgBuilder x509Certificate(Consumer<X509CertificateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("x509Certificate", new X509CertificateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Certificate used for the signature.
     */
    public X509SignatureCgBuilder x509Certificate(X509CertificateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("x509Certificate", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
