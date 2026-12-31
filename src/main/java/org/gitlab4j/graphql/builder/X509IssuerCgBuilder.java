package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Issuer of an X.509 certificate.
 */
public class X509IssuerCgBuilder extends CgTypeBuilder<X509IssuerCgBuilder> {

    public X509IssuerCgBuilder() {
        super("X509Issuer");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public X509IssuerCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("crlUrl");
        $_field("id");
        $_field("subject");
        $_field("subjectKeyIdentifier");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of when the issuer was created.
     */
    public X509IssuerCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the issuer was created.
     */
    public X509IssuerCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Certificate revokation list of the issuer.
     */
    public X509IssuerCgBuilder crlUrl() {
        return $_field("crlUrl");
    }

    /**
     * Certificate revokation list of the issuer.
     */
    public X509IssuerCgBuilder crlUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("crlUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the issuer.
     */
    public X509IssuerCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the issuer.
     */
    public X509IssuerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subject of the issuer.
     */
    public X509IssuerCgBuilder subject() {
        return $_field("subject");
    }

    /**
     * Subject of the issuer.
     */
    public X509IssuerCgBuilder subject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subject key identifier of the issuer.
     */
    public X509IssuerCgBuilder subjectKeyIdentifier() {
        return $_field("subjectKeyIdentifier");
    }

    /**
     * Subject key identifier of the issuer.
     */
    public X509IssuerCgBuilder subjectKeyIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subjectKeyIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issuer was last updated.
     */
    public X509IssuerCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the issuer was last updated.
     */
    public X509IssuerCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
