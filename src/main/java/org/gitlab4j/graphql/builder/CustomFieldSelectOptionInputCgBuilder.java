package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for the custom field select option
 */
public class CustomFieldSelectOptionInputCgBuilder extends CgInputBuilder<CustomFieldSelectOptionInputCgBuilder> {

    public CustomFieldSelectOptionInputCgBuilder() {
        super("CustomFieldSelectOptionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomFieldSelectOptionInputCgBuilder $_addAllFields() {
        $_field("id");
        $_field("value");
        return this;
    }

    /**
     * Global ID of the custom field select option to update. Creates a new record if not provided.
     */
    public CustomFieldSelectOptionInputCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the custom field select option to update. Creates a new record if not provided.
     */
    public CustomFieldSelectOptionInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * Value of the custom field select option.
     */
    public CustomFieldSelectOptionInputCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the custom field select option.
     */
    public CustomFieldSelectOptionInputCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }
}
