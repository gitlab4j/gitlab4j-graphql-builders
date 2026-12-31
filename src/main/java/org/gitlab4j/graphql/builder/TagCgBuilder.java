package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TagCgBuilder extends CgTypeBuilder<TagCgBuilder> {

    public TagCgBuilder() {
        super("Tag");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TagCgBuilder $_addAllFields() {
        $_field("message");
        $_field("name");
        return this;
    }

    /**
     * Commit for the tag.
     */
    public TagCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Commit for the tag.
     */
    public TagCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Commit for the tag.
     */
    public TagCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit for the tag.
     */
    public TagCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tagging message.
     */
    public TagCgBuilder message() {
        return $_field("message");
    }

    /**
     * Tagging message.
     */
    public TagCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the tag.
     */
    public TagCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the tag.
     */
    public TagCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
