package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Changes to a single file
 */
public class DiffStatsCgBuilder extends CgTypeBuilder<DiffStatsCgBuilder> {

    public DiffStatsCgBuilder() {
        super("DiffStats");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiffStatsCgBuilder $_addAllFields() {
        $_field("additions");
        $_field("deletions");
        $_field("path");
        return this;
    }

    /**
     * Number of lines added to the file.
     */
    public DiffStatsCgBuilder additions() {
        return $_field("additions");
    }

    /**
     * Number of lines added to the file.
     */
    public DiffStatsCgBuilder additions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of lines deleted from the file.
     */
    public DiffStatsCgBuilder deletions() {
        return $_field("deletions");
    }

    /**
     * Number of lines deleted from the file.
     */
    public DiffStatsCgBuilder deletions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File path, relative to repository root.
     */
    public DiffStatsCgBuilder path() {
        return $_field("path");
    }

    /**
     * File path, relative to repository root.
     */
    public DiffStatsCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }
}
