package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupsCgBuilder extends CgTypeBuilder<GroupsCgBuilder> {

    public GroupsCgBuilder() {
        super("Groups");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupsCgBuilder $_addAllFields() {
        $_field("lineno");
        $_field("lines");
        $_field("previousPath");
        $_field("span");
        return this;
    }

    /**
     * Commit responsible for specified group.
     */
    public GroupsCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Commit responsible for specified group.
     */
    public GroupsCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Commit responsible for specified group.
     */
    public GroupsCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit responsible for specified group.
     */
    public GroupsCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML data derived from commit needed to present blame.
     */
    public GroupsCgBuilder commitData(Consumer<CommitDataCgBuilder> selection) {
        return $_field("commitData", new CommitDataCgBuilder(), selection);
    }

    /**
     * HTML data derived from commit needed to present blame.
     */
    public GroupsCgBuilder commitData(CommitDataCgBuilder selection) {
        return $_field("commitData", selection);
    }

    /**
     * HTML data derived from commit needed to present blame.
     */
    public GroupsCgBuilder commitData(Consumer<CommitDataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitData", new CommitDataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML data derived from commit needed to present blame.
     */
    public GroupsCgBuilder commitData(CommitDataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitData", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Starting line number for the commit group.
     */
    public GroupsCgBuilder lineno() {
        return $_field("lineno");
    }

    /**
     * Starting line number for the commit group.
     */
    public GroupsCgBuilder lineno(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lineno", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of lines added for the commit group.
     */
    public GroupsCgBuilder lines() {
        return $_field("lines");
    }

    /**
     * Array of lines added for the commit group.
     */
    public GroupsCgBuilder lines(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lines", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the file in the commit's first parent.
     */
    public GroupsCgBuilder previousPath() {
        return $_field("previousPath");
    }

    /**
     * Path to the file in the commit's first parent.
     */
    public GroupsCgBuilder previousPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("previousPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of contiguous lines which the blame spans for the commit group.
     */
    public GroupsCgBuilder span() {
        return $_field("span");
    }

    /**
     * Number of contiguous lines which the blame spans for the commit group.
     */
    public GroupsCgBuilder span(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("span", new CgFieldBuilder.WithoutArgs(), options);
    }
}
