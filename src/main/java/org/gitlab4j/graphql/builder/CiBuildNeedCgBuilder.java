package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiBuildNeedCgBuilder extends CgTypeBuilder<CiBuildNeedCgBuilder> {

    public CiBuildNeedCgBuilder() {
        super("CiBuildNeed");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiBuildNeedCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * ID of the BuildNeed.
     */
    public CiBuildNeedCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the BuildNeed.
     */
    public CiBuildNeedCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the job we need to complete.
     */
    public CiBuildNeedCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the job we need to complete.
     */
    public CiBuildNeedCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
