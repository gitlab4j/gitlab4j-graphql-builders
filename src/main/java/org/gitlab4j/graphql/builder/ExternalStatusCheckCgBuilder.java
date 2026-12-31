package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes an external status check.
 */
public class ExternalStatusCheckCgBuilder extends CgTypeBuilder<ExternalStatusCheckCgBuilder> {

    public ExternalStatusCheckCgBuilder() {
        super("ExternalStatusCheck");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ExternalStatusCheckCgBuilder $_addAllFields() {
        $_field("externalUrl");
        $_field("hmac");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * External URL for the status check.
     */
    public ExternalStatusCheckCgBuilder externalUrl() {
        return $_field("externalUrl");
    }

    /**
     * External URL for the status check.
     */
    public ExternalStatusCheckCgBuilder externalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether or not HMAC secret is enabled for the status check.
     */
    public ExternalStatusCheckCgBuilder hmac() {
        return $_field("hmac");
    }

    /**
     * Whether or not HMAC secret is enabled for the status check.
     */
    public ExternalStatusCheckCgBuilder hmac(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hmac", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the rule.
     */
    public ExternalStatusCheckCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the rule.
     */
    public ExternalStatusCheckCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the rule.
     */
    public ExternalStatusCheckCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the rule.
     */
    public ExternalStatusCheckCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
