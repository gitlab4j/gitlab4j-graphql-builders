package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DiffRefsCgBuilder extends CgTypeBuilder<DiffRefsCgBuilder> {

    public DiffRefsCgBuilder() {
        super("DiffRefs");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiffRefsCgBuilder $_addAllFields() {
        $_field("baseSha");
        $_field("headSha");
        $_field("startSha");
        return this;
    }

    /**
     * Merge base of the branch the comment was made on.
     */
    public DiffRefsCgBuilder baseSha() {
        return $_field("baseSha");
    }

    /**
     * Merge base of the branch the comment was made on.
     */
    public DiffRefsCgBuilder baseSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the HEAD at the time the comment was made.
     */
    public DiffRefsCgBuilder headSha() {
        return $_field("headSha");
    }

    /**
     * SHA of the HEAD at the time the comment was made.
     */
    public DiffRefsCgBuilder headSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("headSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the branch being compared against.
     */
    public DiffRefsCgBuilder startSha() {
        return $_field("startSha");
    }

    /**
     * SHA of the branch being compared against.
     */
    public DiffRefsCgBuilder startSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startSha", new CgFieldBuilder.WithoutArgs(), options);
    }
}
