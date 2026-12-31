package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigNeedCgBuilder extends CgTypeBuilder<CiConfigNeedCgBuilder> {

    public CiConfigNeedCgBuilder() {
        super("CiConfigNeed");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigNeedCgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    /**
     * Name of the need.
     */
    public CiConfigNeedCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the need.
     */
    public CiConfigNeedCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
