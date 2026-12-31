package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a URL related to a security training
 */
public class SecurityTrainingUrlCgBuilder extends CgTypeBuilder<SecurityTrainingUrlCgBuilder> {

    public SecurityTrainingUrlCgBuilder() {
        super("SecurityTrainingUrl");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityTrainingUrlCgBuilder $_addAllFields() {
        $_field("identifier");
        $_field("name");
        $_field("status");
        $_field("url");
        return this;
    }

    /**
     * Name of the vulnerability identifier.
     */
    public SecurityTrainingUrlCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Name of the vulnerability identifier.
     */
    public SecurityTrainingUrlCgBuilder identifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the training provider.
     */
    public SecurityTrainingUrlCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the training provider.
     */
    public SecurityTrainingUrlCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the request to training provider.
     */
    public SecurityTrainingUrlCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the request to training provider.
     */
    public SecurityTrainingUrlCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the link for security training content.
     */
    public SecurityTrainingUrlCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the link for security training content.
     */
    public SecurityTrainingUrlCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
