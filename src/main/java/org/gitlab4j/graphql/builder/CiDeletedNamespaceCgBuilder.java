package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Reference to a namespace that no longer exists
 */
public class CiDeletedNamespaceCgBuilder extends CgTypeBuilder<CiDeletedNamespaceCgBuilder> {

    public CiDeletedNamespaceCgBuilder() {
        super("CiDeletedNamespace");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiDeletedNamespaceCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * ID of the deleted namespace.
     */
    public CiDeletedNamespaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the deleted namespace.
     */
    public CiDeletedNamespaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
