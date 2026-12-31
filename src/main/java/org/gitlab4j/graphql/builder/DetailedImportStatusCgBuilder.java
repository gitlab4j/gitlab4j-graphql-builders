package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Details of the import status of a project.
 */
public class DetailedImportStatusCgBuilder extends CgTypeBuilder<DetailedImportStatusCgBuilder> {

    public DetailedImportStatusCgBuilder() {
        super("DetailedImportStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DetailedImportStatusCgBuilder $_addAllFields() {
        $_field("id");
        $_field("lastError");
        $_field("lastSuccessfulUpdateAt");
        $_field("lastUpdateAt");
        $_field("lastUpdateStartedAt");
        $_field("status");
        $_field("url");
        return this;
    }

    /**
     * ID of the import state.
     */
    public DetailedImportStatusCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the import state.
     */
    public DetailedImportStatusCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last error of the import.
     */
    public DetailedImportStatusCgBuilder lastError() {
        return $_field("lastError");
    }

    /**
     * Last error of the import.
     */
    public DetailedImportStatusCgBuilder lastError(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastError", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time of the last successful update.
     */
    public DetailedImportStatusCgBuilder lastSuccessfulUpdateAt() {
        return $_field("lastSuccessfulUpdateAt");
    }

    /**
     * Time of the last successful update.
     */
    public DetailedImportStatusCgBuilder lastSuccessfulUpdateAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSuccessfulUpdateAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time of the last update.
     */
    public DetailedImportStatusCgBuilder lastUpdateAt() {
        return $_field("lastUpdateAt");
    }

    /**
     * Time of the last update.
     */
    public DetailedImportStatusCgBuilder lastUpdateAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdateAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time of the start of the last update.
     */
    public DetailedImportStatusCgBuilder lastUpdateStartedAt() {
        return $_field("lastUpdateStartedAt");
    }

    /**
     * Time of the start of the last update.
     */
    public DetailedImportStatusCgBuilder lastUpdateStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdateStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current status of the import.
     */
    public DetailedImportStatusCgBuilder status() {
        return $_field("status");
    }

    /**
     * Current status of the import.
     */
    public DetailedImportStatusCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Import url.
     */
    public DetailedImportStatusCgBuilder url() {
        return $_field("url");
    }

    /**
     * Import url.
     */
    public DetailedImportStatusCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
