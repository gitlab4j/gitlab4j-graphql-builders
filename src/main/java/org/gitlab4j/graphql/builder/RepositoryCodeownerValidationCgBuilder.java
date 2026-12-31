package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RepositoryCodeownerValidationCgBuilder extends CgTypeBuilder<RepositoryCodeownerValidationCgBuilder> {

    public RepositoryCodeownerValidationCgBuilder() {
        super("RepositoryCodeownerValidation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RepositoryCodeownerValidationCgBuilder $_addAllFields() {
        $_field("total");
        return this;
    }

    /**
     * Total number of validation error in the file.
     */
    public RepositoryCodeownerValidationCgBuilder total() {
        return $_field("total");
    }

    /**
     * Total number of validation error in the file.
     */
    public RepositoryCodeownerValidationCgBuilder total(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Specific lint error code.
     */
    public RepositoryCodeownerValidationCgBuilder validationErrors(Consumer<RepositoryCodeownerErrorCgBuilder> selection) {
        return $_field("validationErrors", new RepositoryCodeownerErrorCgBuilder(), selection);
    }

    /**
     * Specific lint error code.
     */
    public RepositoryCodeownerValidationCgBuilder validationErrors(RepositoryCodeownerErrorCgBuilder selection) {
        return $_field("validationErrors", selection);
    }

    /**
     * Specific lint error code.
     */
    public RepositoryCodeownerValidationCgBuilder validationErrors(Consumer<RepositoryCodeownerErrorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validationErrors", new RepositoryCodeownerErrorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Specific lint error code.
     */
    public RepositoryCodeownerValidationCgBuilder validationErrors(RepositoryCodeownerErrorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validationErrors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
