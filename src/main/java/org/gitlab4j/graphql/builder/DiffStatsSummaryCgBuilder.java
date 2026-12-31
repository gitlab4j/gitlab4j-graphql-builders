package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated summary of changes
 */
public class DiffStatsSummaryCgBuilder extends CgTypeBuilder<DiffStatsSummaryCgBuilder> {

    public DiffStatsSummaryCgBuilder() {
        super("DiffStatsSummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiffStatsSummaryCgBuilder $_addAllFields() {
        $_field("additions");
        $_field("changes");
        $_field("deletions");
        $_field("fileCount");
        return this;
    }

    /**
     * Number of lines added.
     */
    public DiffStatsSummaryCgBuilder additions() {
        return $_field("additions");
    }

    /**
     * Number of lines added.
     */
    public DiffStatsSummaryCgBuilder additions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of lines changed.
     */
    public DiffStatsSummaryCgBuilder changes() {
        return $_field("changes");
    }

    /**
     * Number of lines changed.
     */
    public DiffStatsSummaryCgBuilder changes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("changes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of lines deleted.
     */
    public DiffStatsSummaryCgBuilder deletions() {
        return $_field("deletions");
    }

    /**
     * Number of lines deleted.
     */
    public DiffStatsSummaryCgBuilder deletions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of files changed.
     */
    public DiffStatsSummaryCgBuilder fileCount() {
        return $_field("fileCount");
    }

    /**
     * Number of files changed.
     */
    public DiffStatsSummaryCgBuilder fileCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
