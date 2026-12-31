package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WebhookUrlVariableCgBuilder extends CgTypeBuilder<WebhookUrlVariableCgBuilder> {

    public WebhookUrlVariableCgBuilder() {
        super("WebhookUrlVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WebhookUrlVariableCgBuilder $_addAllFields() {
        $_field("key");
        return this;
    }

    /**
     * URL variable mask that will appear in a masked webhook url in place of its sensitive portion.
     */
    public WebhookUrlVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * URL variable mask that will appear in a masked webhook url in place of its sensitive portion.
     */
    public WebhookUrlVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }
}
