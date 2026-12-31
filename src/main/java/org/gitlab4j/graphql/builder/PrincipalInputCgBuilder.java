package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Representation of who is provided access to. For eg: User/Role/MemberRole.
 */
public class PrincipalInputCgBuilder extends CgInputBuilder<PrincipalInputCgBuilder> {

    public PrincipalInputCgBuilder() {
        super("PrincipalInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public PrincipalInputCgBuilder $_addAllFields() {
        $_field("id");
        $_field("type");
        return this;
    }

    /**
     * ID of the principal.
     */
    public PrincipalInputCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the principal.
     */
    public PrincipalInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * Type of the principal.
     */
    public PrincipalInputCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the principal.
     */
    public PrincipalInputCgBuilder type(Consumer<CgInputFieldBuilder> options) {
        return $_field("type", options);
    }
}
