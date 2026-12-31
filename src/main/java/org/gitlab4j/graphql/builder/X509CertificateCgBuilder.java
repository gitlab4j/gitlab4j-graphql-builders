package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an X.509 certificate.
 */
public class X509CertificateCgBuilder extends CgTypeBuilder<X509CertificateCgBuilder> {

    public X509CertificateCgBuilder() {
        super("X509Certificate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public X509CertificateCgBuilder $_addAllFields() {
        $_field("certificateStatus");
        $_field("createdAt");
        $_field("email");
        $_field("id");
        $_field("serialNumber");
        $_field("subject");
        $_field("subjectKeyIdentifier");
        $_field("updatedAt");
        return this;
    }

    /**
     * Indicates if the certificate is good or revoked.
     */
    public X509CertificateCgBuilder certificateStatus() {
        return $_field("certificateStatus");
    }

    /**
     * Indicates if the certificate is good or revoked.
     */
    public X509CertificateCgBuilder certificateStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("certificateStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the certificate was saved.
     */
    public X509CertificateCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the certificate was saved.
     */
    public X509CertificateCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email associated with the certificate.
     */
    public X509CertificateCgBuilder email() {
        return $_field("email");
    }

    /**
     * Email associated with the certificate.
     */
    public X509CertificateCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the certificate.
     */
    public X509CertificateCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the certificate.
     */
    public X509CertificateCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Serial number of the certificate.
     */
    public X509CertificateCgBuilder serialNumber() {
        return $_field("serialNumber");
    }

    /**
     * Serial number of the certificate.
     */
    public X509CertificateCgBuilder serialNumber(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serialNumber", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subject of the certificate.
     */
    public X509CertificateCgBuilder subject() {
        return $_field("subject");
    }

    /**
     * Subject of the certificate.
     */
    public X509CertificateCgBuilder subject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subject key identifier of the certificate.
     */
    public X509CertificateCgBuilder subjectKeyIdentifier() {
        return $_field("subjectKeyIdentifier");
    }

    /**
     * Subject key identifier of the certificate.
     */
    public X509CertificateCgBuilder subjectKeyIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subjectKeyIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the certificate was last updated.
     */
    public X509CertificateCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the certificate was last updated.
     */
    public X509CertificateCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issuer of the certificate.
     */
    public X509CertificateCgBuilder x509Issuer(Consumer<X509IssuerCgBuilder> selection) {
        return $_field("x509Issuer", new X509IssuerCgBuilder(), selection);
    }

    /**
     * Issuer of the certificate.
     */
    public X509CertificateCgBuilder x509Issuer(X509IssuerCgBuilder selection) {
        return $_field("x509Issuer", selection);
    }

    /**
     * Issuer of the certificate.
     */
    public X509CertificateCgBuilder x509Issuer(Consumer<X509IssuerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("x509Issuer", new X509IssuerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issuer of the certificate.
     */
    public X509CertificateCgBuilder x509Issuer(X509IssuerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("x509Issuer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
