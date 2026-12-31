package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Parameter for a candidate in the model registry
 */
public class MlCandidateParamCgBuilder extends CgTypeBuilder<MlCandidateParamCgBuilder> {

    public MlCandidateParamCgBuilder() {
        super("MlCandidateParam");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlCandidateParamCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("value");
        return this;
    }

    /**
     * ID of the parameter.
     */
    public MlCandidateParamCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the parameter.
     */
    public MlCandidateParamCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the parameter.
     */
    public MlCandidateParamCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the parameter.
     */
    public MlCandidateParamCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value set for the parameter.
     */
    public MlCandidateParamCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value set for the parameter.
     */
    public MlCandidateParamCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
