package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A custom attribute key-value pair. Only available to admins.
 */
public class CustomAttributeCgBuilder extends CgTypeBuilder<CustomAttributeCgBuilder> {

    public CustomAttributeCgBuilder() {
        super("CustomAttribute");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomAttributeCgBuilder $_addAllFields() {
        $_field("key");
        $_field("value");
        return this;
    }

    /**
     * Key of the custom attribute.
     */
    public CustomAttributeCgBuilder key() {
        return $_field("key");
    }

    /**
     * Key of the custom attribute.
     */
    public CustomAttributeCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the custom attribute.
     */
    public CustomAttributeCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the custom attribute.
     */
    public CustomAttributeCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
