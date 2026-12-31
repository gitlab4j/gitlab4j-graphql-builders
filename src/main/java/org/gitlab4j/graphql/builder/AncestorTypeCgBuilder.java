package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AncestorTypeCgBuilder extends CgTypeBuilder<AncestorTypeCgBuilder> {

    public AncestorTypeCgBuilder() {
        super("AncestorType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AncestorTypeCgBuilder $_addAllFields() {
        $_field("name");
        $_field("version");
        return this;
    }

    /**
     * Name of the ancestor.
     */
    public AncestorTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the ancestor.
     */
    public AncestorTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the ancestor.
     */
    public AncestorTypeCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the ancestor.
     */
    public AncestorTypeCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
