package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CommitParentNamesCgBuilder extends CgTypeBuilder<CommitParentNamesCgBuilder> {

    public CommitParentNamesCgBuilder() {
        super("CommitParentNames");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CommitParentNamesCgBuilder $_addAllFields() {
        $_field("names");
        return this;
    }

    /**
     * Names of the commit parent (branch or tag).
     */
    public CommitParentNamesCgBuilder names() {
        return $_field("names");
    }

    /**
     * Names of the commit parent (branch or tag).
     */
    public CommitParentNamesCgBuilder names(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("names", new CgFieldBuilder.WithoutArgs(), options);
    }
}
