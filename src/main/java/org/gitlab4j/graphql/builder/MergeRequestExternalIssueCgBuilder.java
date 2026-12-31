package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An external issue referenced by a merge request
 */
public class MergeRequestExternalIssueCgBuilder extends CgTypeBuilder<MergeRequestExternalIssueCgBuilder> {

    public MergeRequestExternalIssueCgBuilder() {
        super("MergeRequestExternalIssue");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestExternalIssueCgBuilder $_addAllFields() {
        $_field("reference");
        $_field("title");
        $_field("webUrl");
        return this;
    }

    /**
     * Reference of the external issue (e.g. JIRA-123).
     */
    public MergeRequestExternalIssueCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Reference of the external issue (e.g. JIRA-123).
     */
    public MergeRequestExternalIssueCgBuilder reference(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reference", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the external issue.
     */
    public MergeRequestExternalIssueCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the external issue.
     */
    public MergeRequestExternalIssueCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the external issue on the external tracker.
     */
    public MergeRequestExternalIssueCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the external issue on the external tracker.
     */
    public MergeRequestExternalIssueCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
