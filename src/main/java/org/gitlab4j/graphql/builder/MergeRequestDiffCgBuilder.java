package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A diff version of a merge request.
 */
public class MergeRequestDiffCgBuilder extends CgTypeBuilder<MergeRequestDiffCgBuilder> {

    public MergeRequestDiffCgBuilder() {
        super("MergeRequestDiff");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestDiffCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of when the diff was created.
     */
    public MergeRequestDiffCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the diff was created.
     */
    public MergeRequestDiffCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the diff was updated.
     */
    public MergeRequestDiffCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the diff was updated.
     */
    public MergeRequestDiffCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
