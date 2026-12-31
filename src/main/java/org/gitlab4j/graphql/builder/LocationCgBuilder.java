package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class LocationCgBuilder extends CgTypeBuilder<LocationCgBuilder> {

    public LocationCgBuilder() {
        super("Location");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LocationCgBuilder $_addAllFields() {
        $_field("blobPath");
        $_field("path");
        $_field("topLevel");
        return this;
    }

    /**
     * Ancestors of the dependency.
     */
    public LocationCgBuilder ancestors(Consumer<AncestorTypeCgBuilder> selection) {
        return $_field("ancestors", new AncestorTypeCgBuilder(), selection);
    }

    /**
     * Ancestors of the dependency.
     */
    public LocationCgBuilder ancestors(AncestorTypeCgBuilder selection) {
        return $_field("ancestors", selection);
    }

    /**
     * Ancestors of the dependency.
     */
    public LocationCgBuilder ancestors(Consumer<AncestorTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ancestors", new AncestorTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ancestors of the dependency.
     */
    public LocationCgBuilder ancestors(AncestorTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ancestors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP URI path to view the input file in GitLab.
     */
    public LocationCgBuilder blobPath() {
        return $_field("blobPath");
    }

    /**
     * HTTP URI path to view the input file in GitLab.
     */
    public LocationCgBuilder blobPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blobPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path, relative to the root of the repository, of the filewhich was analyzed to detect the dependency.
     */
    public LocationCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path, relative to the root of the repository, of the filewhich was analyzed to detect the dependency.
     */
    public LocationCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Is top level dependency.
     */
    public LocationCgBuilder topLevel() {
        return $_field("topLevel");
    }

    /**
     * Is top level dependency.
     */
    public LocationCgBuilder topLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("topLevel", new CgFieldBuilder.WithoutArgs(), options);
    }
}
