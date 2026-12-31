package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI input saved for a pipeline schedule
 */
public class CiInputsFieldCgBuilder extends CgTypeBuilder<CiInputsFieldCgBuilder> {

    public CiInputsFieldCgBuilder() {
        super("CiInputsField");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiInputsFieldCgBuilder $_addAllFields() {
        $_field("name");
        $_field("value");
        return this;
    }

    /**
     * Name of the input.
     */
    public CiInputsFieldCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the input.
     */
    public CiInputsFieldCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the input.
     */
    public CiInputsFieldCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the input.
     */
    public CiInputsFieldCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
