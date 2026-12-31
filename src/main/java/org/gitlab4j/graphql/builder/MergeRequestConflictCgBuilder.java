package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * File with conflicts in a merge request that cannot be merged.
 */
public class MergeRequestConflictCgBuilder extends CgTypeBuilder<MergeRequestConflictCgBuilder> {

    public MergeRequestConflictCgBuilder() {
        super("MergeRequestConflict");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestConflictCgBuilder $_addAllFields() {
        $_field("content");
        $_field("ourPath");
        $_field("theirPath");
        return this;
    }

    /**
     * Raw content of the conflicting file, including Git conflict markers. Returns null for files with unsupported encodings (binary, non-UTF-8).
     */
    public MergeRequestConflictCgBuilder content() {
        return $_field("content");
    }

    /**
     * Raw content of the conflicting file, including Git conflict markers. Returns null for files with unsupported encodings (binary, non-UTF-8).
     */
    public MergeRequestConflictCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the conflicting file on the source branch.
     */
    public MergeRequestConflictCgBuilder ourPath() {
        return $_field("ourPath");
    }

    /**
     * Path of the conflicting file on the source branch.
     */
    public MergeRequestConflictCgBuilder ourPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ourPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the conflicting file on the target branch.
     */
    public MergeRequestConflictCgBuilder theirPath() {
        return $_field("theirPath");
    }

    /**
     * Path of the conflicting file on the target branch.
     */
    public MergeRequestConflictCgBuilder theirPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("theirPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
