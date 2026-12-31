package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AiMeasureCommentTemperatureInputCgBuilder extends CgInputBuilder<AiMeasureCommentTemperatureInputCgBuilder> {

    public AiMeasureCommentTemperatureInputCgBuilder() {
        super("AiMeasureCommentTemperatureInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiMeasureCommentTemperatureInputCgBuilder $_addAllFields() {
        $_field("resourceId");
        $_field("content");
        return this;
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiMeasureCommentTemperatureInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiMeasureCommentTemperatureInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }

    /**
     * Content of the message.
     */
    public AiMeasureCommentTemperatureInputCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the message.
     */
    public AiMeasureCommentTemperatureInputCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }
}
