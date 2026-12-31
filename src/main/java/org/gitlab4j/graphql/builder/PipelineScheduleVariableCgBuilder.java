package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineScheduleVariableCgBuilder extends CgTypeBuilder<PipelineScheduleVariableCgBuilder> {

    public PipelineScheduleVariableCgBuilder() {
        super("PipelineScheduleVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineScheduleVariableCgBuilder $_addAllFields() {
        $_field("id");
        $_field("key");
        $_field("raw");
        $_field("value");
        $_field("variableType");
        return this;
    }

    /**
     * ID of the variable.
     */
    public PipelineScheduleVariableCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the variable.
     */
    public PipelineScheduleVariableCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the variable.
     */
    public PipelineScheduleVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public PipelineScheduleVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is raw.
     */
    public PipelineScheduleVariableCgBuilder raw() {
        return $_field("raw");
    }

    /**
     * Indicates whether the variable is raw.
     */
    public PipelineScheduleVariableCgBuilder raw(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("raw", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the variable.
     */
    public PipelineScheduleVariableCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public PipelineScheduleVariableCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the variable.
     */
    public PipelineScheduleVariableCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the variable.
     */
    public PipelineScheduleVariableCgBuilder variableType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variableType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
