package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Input for pipeline creation
 */
public class CiInputsSpecCgBuilder extends CgTypeBuilder<CiInputsSpecCgBuilder> {

    public CiInputsSpecCgBuilder() {
        super("CiInputsSpec");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiInputsSpecCgBuilder $_addAllFields() {
        $_field("default");
        $_field("description");
        $_field("name");
        $_field("options");
        $_field("regex");
        $_field("required");
        $_field("type");
        return this;
    }

    /**
     * Default value for the input, if provided.
     */
    public CiInputsSpecCgBuilder default_() {
        return $_field("default");
    }

    /**
     * Default value for the input, if provided.
     */
    public CiInputsSpecCgBuilder default_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("default", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the input.
     */
    public CiInputsSpecCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the input.
     */
    public CiInputsSpecCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the input.
     */
    public CiInputsSpecCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the input.
     */
    public CiInputsSpecCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Possible values that the input can take, if provided.
     */
    public CiInputsSpecCgBuilder options() {
        return $_field("options");
    }

    /**
     * Possible values that the input can take, if provided.
     */
    public CiInputsSpecCgBuilder options(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("options", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Regular expression pattern that the input value must match if provided.
     */
    public CiInputsSpecCgBuilder regex() {
        return $_field("regex");
    }

    /**
     * Regular expression pattern that the input value must match if provided.
     */
    public CiInputsSpecCgBuilder regex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("regex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the input is required.
     */
    public CiInputsSpecCgBuilder required() {
        return $_field("required");
    }

    /**
     * Indicates whether the input is required.
     */
    public CiInputsSpecCgBuilder required(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("required", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Conditional rules for dynamic input options.
     */
    public CiInputsSpecCgBuilder rules(Consumer<CiInputsRuleCgBuilder> selection) {
        return $_field("rules", new CiInputsRuleCgBuilder(), selection);
    }

    /**
     * Conditional rules for dynamic input options.
     */
    public CiInputsSpecCgBuilder rules(CiInputsRuleCgBuilder selection) {
        return $_field("rules", selection);
    }

    /**
     * Conditional rules for dynamic input options.
     */
    public CiInputsSpecCgBuilder rules(Consumer<CiInputsRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", new CiInputsRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Conditional rules for dynamic input options.
     */
    public CiInputsSpecCgBuilder rules(CiInputsRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Input data type.
     */
    public CiInputsSpecCgBuilder type() {
        return $_field("type");
    }

    /**
     * Input data type.
     */
    public CiInputsSpecCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
