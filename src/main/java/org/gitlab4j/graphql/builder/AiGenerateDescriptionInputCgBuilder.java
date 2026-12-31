package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AiGenerateDescriptionInputCgBuilder extends CgInputBuilder<AiGenerateDescriptionInputCgBuilder> {

    public AiGenerateDescriptionInputCgBuilder() {
        super("AiGenerateDescriptionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiGenerateDescriptionInputCgBuilder $_addAllFields() {
        $_field("resourceId");
        $_field("content");
        $_field("descriptionTemplateName");
        return this;
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiGenerateDescriptionInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiGenerateDescriptionInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }

    /**
     * Content of the message.
     */
    public AiGenerateDescriptionInputCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the message.
     */
    public AiGenerateDescriptionInputCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }

    /**
     * Name of the description template to use to generate message off of.
     */
    public AiGenerateDescriptionInputCgBuilder descriptionTemplateName() {
        return $_field("descriptionTemplateName");
    }

    /**
     * Name of the description template to use to generate message off of.
     */
    public AiGenerateDescriptionInputCgBuilder descriptionTemplateName(Consumer<CgInputFieldBuilder> options) {
        return $_field("descriptionTemplateName", options);
    }
}
