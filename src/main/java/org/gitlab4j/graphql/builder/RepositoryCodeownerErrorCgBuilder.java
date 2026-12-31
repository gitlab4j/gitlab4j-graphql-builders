package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RepositoryCodeownerErrorCgBuilder extends CgTypeBuilder<RepositoryCodeownerErrorCgBuilder> {

    public RepositoryCodeownerErrorCgBuilder() {
        super("RepositoryCodeownerError");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RepositoryCodeownerErrorCgBuilder $_addAllFields() {
        $_field("code");
        $_field("lines");
        return this;
    }

    /**
     * Linting error code.
     */
    public RepositoryCodeownerErrorCgBuilder code() {
        return $_field("code");
    }

    /**
     * Linting error code.
     */
    public RepositoryCodeownerErrorCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lines where the error occurred.
     */
    public RepositoryCodeownerErrorCgBuilder lines() {
        return $_field("lines");
    }

    /**
     * Lines where the error occurred.
     */
    public RepositoryCodeownerErrorCgBuilder lines(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lines", new CgFieldBuilder.WithoutArgs(), options);
    }
}
