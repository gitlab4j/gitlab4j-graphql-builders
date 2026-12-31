package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input type for filtering projects by security attributes
 */
public class AttributeFilterInputCgBuilder extends CgInputBuilder<AttributeFilterInputCgBuilder> {

    public AttributeFilterInputCgBuilder() {
        super("AttributeFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AttributeFilterInputCgBuilder $_addAllFields() {
        $_field("operator");
        $_field("attributes");
        return this;
    }

    /**
     * Operator to apply for the attribute filter.
     */
    public AttributeFilterInputCgBuilder operator() {
        return $_field("operator");
    }

    /**
     * Operator to apply for the attribute filter.
     */
    public AttributeFilterInputCgBuilder operator(Consumer<CgInputFieldBuilder> options) {
        return $_field("operator", options);
    }

    /**
     * Global IDs of the security attributes to filter by. Up to 20 values.
     */
    public AttributeFilterInputCgBuilder attributes() {
        return $_field("attributes");
    }

    /**
     * Global IDs of the security attributes to filter by. Up to 20 values.
     */
    public AttributeFilterInputCgBuilder attributes(Consumer<CgInputFieldBuilder> options) {
        return $_field("attributes", options);
    }
}
