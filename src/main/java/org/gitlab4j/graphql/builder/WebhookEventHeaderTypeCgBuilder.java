package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WebhookEventHeaderTypeCgBuilder extends CgTypeBuilder<WebhookEventHeaderTypeCgBuilder> {

    public WebhookEventHeaderTypeCgBuilder() {
        super("WebhookEventHeaderType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WebhookEventHeaderTypeCgBuilder $_addAllFields() {
        $_field("name");
        $_field("value");
        return this;
    }

    /**
     * HTTP response header name.
     */
    public WebhookEventHeaderTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * HTTP response header name.
     */
    public WebhookEventHeaderTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP response header value.
     */
    public WebhookEventHeaderTypeCgBuilder value() {
        return $_field("value");
    }

    /**
     * HTTP response header value.
     */
    public WebhookEventHeaderTypeCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
