package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WebhookCustomHeaderCgBuilder extends CgTypeBuilder<WebhookCustomHeaderCgBuilder> {

    public WebhookCustomHeaderCgBuilder() {
        super("WebhookCustomHeader");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WebhookCustomHeaderCgBuilder $_addAllFields() {
        $_field("key");
        return this;
    }

    /**
     * Custom header name.
     */
    public WebhookCustomHeaderCgBuilder key() {
        return $_field("key");
    }

    /**
     * Custom header name.
     */
    public WebhookCustomHeaderCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }
}
