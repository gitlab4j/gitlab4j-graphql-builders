package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI/CD config variables.
 */
public class CiConfigVariableCgBuilder extends CgTypeBuilder<CiConfigVariableCgBuilder> {

    public CiConfigVariableCgBuilder() {
        super("CiConfigVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigVariableCgBuilder $_addAllFields() {
        $_field("description");
        $_field("key");
        $_field("value");
        $_field("valueOptions");
        return this;
    }

    /**
     * Description for the CI/CD config variable.
     */
    public CiConfigVariableCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description for the CI/CD config variable.
     */
    public CiConfigVariableCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the variable.
     */
    public CiConfigVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public CiConfigVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the variable.
     */
    public CiConfigVariableCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public CiConfigVariableCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value options for the variable.
     */
    public CiConfigVariableCgBuilder valueOptions() {
        return $_field("valueOptions");
    }

    /**
     * Value options for the variable.
     */
    public CiConfigVariableCgBuilder valueOptions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("valueOptions", new CgFieldBuilder.WithoutArgs(), options);
    }
}
