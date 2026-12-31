package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input type for security attribute
 */
public class SecurityAttributeInputCgBuilder extends CgInputBuilder<SecurityAttributeInputCgBuilder> {

    public SecurityAttributeInputCgBuilder() {
        super("SecurityAttributeInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityAttributeInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("description");
        $_field("color");
        return this;
    }

    /**
     * Name of the security attribute.
     */
    public SecurityAttributeInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the security attribute.
     */
    public SecurityAttributeInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Description of the security attribute.
     */
    public SecurityAttributeInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the security attribute.
     */
    public SecurityAttributeInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * Color of the security attribute.
     */
    public SecurityAttributeInputCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color of the security attribute.
     */
    public SecurityAttributeInputCgBuilder color(Consumer<CgInputFieldBuilder> options) {
        return $_field("color", options);
    }
}
