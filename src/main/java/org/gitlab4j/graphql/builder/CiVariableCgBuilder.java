package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiVariableCgBuilder extends CgTypeBuilder<CiVariableCgBuilder> {

    public CiVariableCgBuilder() {
        super("CiVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiVariableCgBuilder $_addAllFields() {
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
    public CiVariableCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the variable.
     */
    public CiVariableCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the variable.
     */
    public CiVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public CiVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is raw.
     */
    public CiVariableCgBuilder raw() {
        return $_field("raw");
    }

    /**
     * Indicates whether the variable is raw.
     */
    public CiVariableCgBuilder raw(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("raw", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the variable.
     */
    public CiVariableCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public CiVariableCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the variable.
     */
    public CiVariableCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the variable.
     */
    public CiVariableCgBuilder variableType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variableType", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CiVariableCgBuilder $_onCiGroupVariable(Consumer<CiGroupVariableCgBuilder> selection) {
        return $_on(new CiGroupVariableCgBuilder(), selection);
    }

    public CiVariableCgBuilder $_onCiGroupVariable(CiGroupVariableCgBuilder selection) {
        return $_on(selection);
    }

    public CiVariableCgBuilder $_onCiInstanceVariable(Consumer<CiInstanceVariableCgBuilder> selection) {
        return $_on(new CiInstanceVariableCgBuilder(), selection);
    }

    public CiVariableCgBuilder $_onCiInstanceVariable(CiInstanceVariableCgBuilder selection) {
        return $_on(selection);
    }

    public CiVariableCgBuilder $_onCiManualVariable(Consumer<CiManualVariableCgBuilder> selection) {
        return $_on(new CiManualVariableCgBuilder(), selection);
    }

    public CiVariableCgBuilder $_onCiManualVariable(CiManualVariableCgBuilder selection) {
        return $_on(selection);
    }

    public CiVariableCgBuilder $_onCiProjectVariable(Consumer<CiProjectVariableCgBuilder> selection) {
        return $_on(new CiProjectVariableCgBuilder(), selection);
    }

    public CiVariableCgBuilder $_onCiProjectVariable(CiProjectVariableCgBuilder selection) {
        return $_on(selection);
    }

    public CiVariableCgBuilder $_onPipelineScheduleVariable(Consumer<PipelineScheduleVariableCgBuilder> selection) {
        return $_on(new PipelineScheduleVariableCgBuilder(), selection);
    }

    public CiVariableCgBuilder $_onPipelineScheduleVariable(PipelineScheduleVariableCgBuilder selection) {
        return $_on(selection);
    }
}
