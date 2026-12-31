package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class BlameCgBuilder extends CgTypeBuilder<BlameCgBuilder> {

    public BlameCgBuilder() {
        super("Blame");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BlameCgBuilder $_addAllFields() {
        $_field("firstLine");
        return this;
    }

    /**
     * First line of Git Blame for given range.
     */
    public BlameCgBuilder firstLine() {
        return $_field("firstLine");
    }

    /**
     * First line of Git Blame for given range.
     */
    public BlameCgBuilder firstLine(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("firstLine", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git Blame grouped by contiguous lines for commit.
     */
    public BlameCgBuilder groups(Consumer<GroupsCgBuilder> selection) {
        return $_field("groups", new GroupsCgBuilder(), selection);
    }

    /**
     * Git Blame grouped by contiguous lines for commit.
     */
    public BlameCgBuilder groups(GroupsCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Git Blame grouped by contiguous lines for commit.
     */
    public BlameCgBuilder groups(Consumer<GroupsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groups", new GroupsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git Blame grouped by contiguous lines for commit.
     */
    public BlameCgBuilder groups(GroupsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groups", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
