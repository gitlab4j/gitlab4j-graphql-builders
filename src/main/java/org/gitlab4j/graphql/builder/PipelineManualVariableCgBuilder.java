package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI/CD variables added to a manual pipeline.
 */
public class PipelineManualVariableCgBuilder extends CgTypeBuilder<PipelineManualVariableCgBuilder> {

    public PipelineManualVariableCgBuilder() {
        super("PipelineManualVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineManualVariableCgBuilder $_addAllFields() {
        $_field("id");
        $_field("key");
        $_field("value");
        return this;
    }

    /**
     * ID of the variable.
     */
    public PipelineManualVariableCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the variable.
     */
    public PipelineManualVariableCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the variable.
     */
    public PipelineManualVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public PipelineManualVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the variable.
     */
    public PipelineManualVariableCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public PipelineManualVariableCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
