package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a custom field select option
 */
public class CustomFieldSelectOptionCgBuilder extends CgTypeBuilder<CustomFieldSelectOptionCgBuilder> {

    public CustomFieldSelectOptionCgBuilder() {
        super("CustomFieldSelectOption");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomFieldSelectOptionCgBuilder $_addAllFields() {
        $_field("id");
        $_field("value");
        return this;
    }

    /**
     * Global ID of the custom field select option.
     */
    public CustomFieldSelectOptionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the custom field select option.
     */
    public CustomFieldSelectOptionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the custom field select option.
     */
    public CustomFieldSelectOptionCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the custom field select option.
     */
    public CustomFieldSelectOptionCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
