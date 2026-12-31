package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A Sentry error. A simplified version of SentryDetailedError
 */
public class SentryErrorCgBuilder extends CgTypeBuilder<SentryErrorCgBuilder> {

    public SentryErrorCgBuilder() {
        super("SentryError");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryErrorCgBuilder $_addAllFields() {
        $_field("count");
        $_field("culprit");
        $_field("externalUrl");
        $_field("firstSeen");
        $_field("id");
        $_field("lastSeen");
        $_field("message");
        $_field("sentryId");
        $_field("sentryProjectId");
        $_field("sentryProjectName");
        $_field("sentryProjectSlug");
        $_field("shortId");
        $_field("status");
        $_field("title");
        $_field("type");
        $_field("userCount");
        return this;
    }

    /**
     * Count of occurrences.
     */
    public SentryErrorCgBuilder count() {
        return $_field("count");
    }

    /**
     * Count of occurrences.
     */
    public SentryErrorCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Culprit of the error.
     */
    public SentryErrorCgBuilder culprit() {
        return $_field("culprit");
    }

    /**
     * Culprit of the error.
     */
    public SentryErrorCgBuilder culprit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("culprit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External URL of the error.
     */
    public SentryErrorCgBuilder externalUrl() {
        return $_field("externalUrl");
    }

    /**
     * External URL of the error.
     */
    public SentryErrorCgBuilder externalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the error was first seen.
     */
    public SentryErrorCgBuilder firstSeen() {
        return $_field("firstSeen");
    }

    /**
     * Timestamp when the error was first seen.
     */
    public SentryErrorCgBuilder firstSeen(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("firstSeen", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last 24hr stats of the error.
     */
    public SentryErrorCgBuilder frequency(Consumer<SentryErrorFrequencyCgBuilder> selection) {
        return $_field("frequency", new SentryErrorFrequencyCgBuilder(), selection);
    }

    /**
     * Last 24hr stats of the error.
     */
    public SentryErrorCgBuilder frequency(SentryErrorFrequencyCgBuilder selection) {
        return $_field("frequency", selection);
    }

    /**
     * Last 24hr stats of the error.
     */
    public SentryErrorCgBuilder frequency(Consumer<SentryErrorFrequencyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("frequency", new SentryErrorFrequencyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last 24hr stats of the error.
     */
    public SentryErrorCgBuilder frequency(SentryErrorFrequencyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("frequency", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID (global ID) of the error.
     */
    public SentryErrorCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID (global ID) of the error.
     */
    public SentryErrorCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the error was last seen.
     */
    public SentryErrorCgBuilder lastSeen() {
        return $_field("lastSeen");
    }

    /**
     * Timestamp when the error was last seen.
     */
    public SentryErrorCgBuilder lastSeen(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSeen", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sentry metadata message of the error.
     */
    public SentryErrorCgBuilder message() {
        return $_field("message");
    }

    /**
     * Sentry metadata message of the error.
     */
    public SentryErrorCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID (Sentry ID) of the error.
     */
    public SentryErrorCgBuilder sentryId() {
        return $_field("sentryId");
    }

    /**
     * ID (Sentry ID) of the error.
     */
    public SentryErrorCgBuilder sentryId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project (Sentry project).
     */
    public SentryErrorCgBuilder sentryProjectId() {
        return $_field("sentryProjectId");
    }

    /**
     * ID of the project (Sentry project).
     */
    public SentryErrorCgBuilder sentryProjectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryProjectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the project affected by the error.
     */
    public SentryErrorCgBuilder sentryProjectName() {
        return $_field("sentryProjectName");
    }

    /**
     * Name of the project affected by the error.
     */
    public SentryErrorCgBuilder sentryProjectName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryProjectName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Slug of the project affected by the error.
     */
    public SentryErrorCgBuilder sentryProjectSlug() {
        return $_field("sentryProjectSlug");
    }

    /**
     * Slug of the project affected by the error.
     */
    public SentryErrorCgBuilder sentryProjectSlug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryProjectSlug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Short ID (Sentry ID) of the error.
     */
    public SentryErrorCgBuilder shortId() {
        return $_field("shortId");
    }

    /**
     * Short ID (Sentry ID) of the error.
     */
    public SentryErrorCgBuilder shortId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shortId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the error.
     */
    public SentryErrorCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the error.
     */
    public SentryErrorCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the error.
     */
    public SentryErrorCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the error.
     */
    public SentryErrorCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the error.
     */
    public SentryErrorCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the error.
     */
    public SentryErrorCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of users affected by the error.
     */
    public SentryErrorCgBuilder userCount() {
        return $_field("userCount");
    }

    /**
     * Count of users affected by the error.
     */
    public SentryErrorCgBuilder userCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
