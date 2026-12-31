package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Reference to a deleted runner
 */
public class CiDeletedRunnerCgBuilder extends CgTypeBuilder<CiDeletedRunnerCgBuilder> {

    public CiDeletedRunnerCgBuilder() {
        super("CiDeletedRunner");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiDeletedRunnerCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Global ID of the deleted runner.
     */
    public CiDeletedRunnerCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the deleted runner.
     */
    public CiDeletedRunnerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
