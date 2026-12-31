package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class SecurityRefInputCgBuilder extends CgInputBuilder<SecurityRefInputCgBuilder> {

    public SecurityRefInputCgBuilder() {
        super("SecurityRefInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityRefInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("refType");
        return this;
    }

    /**
     * Name of the ref.
     */
    public SecurityRefInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the ref.
     */
    public SecurityRefInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Type of ref (branch or tag).
     */
    public SecurityRefInputCgBuilder refType() {
        return $_field("refType");
    }

    /**
     * Type of ref (branch or tag).
     */
    public SecurityRefInputCgBuilder refType(Consumer<CgInputFieldBuilder> options) {
        return $_field("refType", options);
    }
}
