package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineMessageCgBuilder extends CgTypeBuilder<PipelineMessageCgBuilder> {

    public PipelineMessageCgBuilder() {
        super("PipelineMessage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineMessageCgBuilder $_addAllFields() {
        $_field("content");
        $_field("id");
        return this;
    }

    /**
     * Content of the pipeline message.
     */
    public PipelineMessageCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the pipeline message.
     */
    public PipelineMessageCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the pipeline message.
     */
    public PipelineMessageCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the pipeline message.
     */
    public PipelineMessageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
