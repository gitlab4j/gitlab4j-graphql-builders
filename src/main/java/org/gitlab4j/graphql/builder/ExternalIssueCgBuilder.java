package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an external issue
 */
public class ExternalIssueCgBuilder extends CgTypeBuilder<ExternalIssueCgBuilder> {

    public ExternalIssueCgBuilder() {
        super("ExternalIssue");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ExternalIssueCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("externalTracker");
        $_field("relativeReference");
        $_field("status");
        $_field("title");
        $_field("updatedAt");
        $_field("webUrl");
        return this;
    }

    /**
     * Timestamp of when the issue was created.
     */
    public ExternalIssueCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the issue was created.
     */
    public ExternalIssueCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of external tracker.
     */
    public ExternalIssueCgBuilder externalTracker() {
        return $_field("externalTracker");
    }

    /**
     * Type of external tracker.
     */
    public ExternalIssueCgBuilder externalTracker(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalTracker", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative reference of the issue in the external tracker.
     */
    public ExternalIssueCgBuilder relativeReference() {
        return $_field("relativeReference");
    }

    /**
     * Relative reference of the issue in the external tracker.
     */
    public ExternalIssueCgBuilder relativeReference(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("relativeReference", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the issue in the external tracker.
     */
    public ExternalIssueCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the issue in the external tracker.
     */
    public ExternalIssueCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the issue in the external tracker.
     */
    public ExternalIssueCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the issue in the external tracker.
     */
    public ExternalIssueCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue was updated.
     */
    public ExternalIssueCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the issue was updated.
     */
    public ExternalIssueCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to the issue in the external tracker.
     */
    public ExternalIssueCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL to the issue in the external tracker.
     */
    public ExternalIssueCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
