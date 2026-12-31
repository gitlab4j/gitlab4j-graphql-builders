package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A Sentry error
 */
public class SentryDetailedErrorCgBuilder extends CgTypeBuilder<SentryDetailedErrorCgBuilder> {

    public SentryDetailedErrorCgBuilder() {
        super("SentryDetailedError");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryDetailedErrorCgBuilder $_addAllFields() {
        $_field("count");
        $_field("culprit");
        $_field("externalBaseUrl");
        $_field("externalUrl");
        $_field("firstReleaseLastCommit");
        $_field("firstReleaseShortVersion");
        $_field("firstReleaseVersion");
        $_field("firstSeen");
        $_field("gitlabCommit");
        $_field("gitlabCommitPath");
        $_field("gitlabIssuePath");
        $_field("id");
        $_field("integrated");
        $_field("lastReleaseLastCommit");
        $_field("lastReleaseShortVersion");
        $_field("lastReleaseVersion");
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
    public SentryDetailedErrorCgBuilder count() {
        return $_field("count");
    }

    /**
     * Count of occurrences.
     */
    public SentryDetailedErrorCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Culprit of the error.
     */
    public SentryDetailedErrorCgBuilder culprit() {
        return $_field("culprit");
    }

    /**
     * Culprit of the error.
     */
    public SentryDetailedErrorCgBuilder culprit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("culprit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External Base URL of the Sentry Instance.
     */
    public SentryDetailedErrorCgBuilder externalBaseUrl() {
        return $_field("externalBaseUrl");
    }

    /**
     * External Base URL of the Sentry Instance.
     */
    public SentryDetailedErrorCgBuilder externalBaseUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalBaseUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External URL of the error.
     */
    public SentryDetailedErrorCgBuilder externalUrl() {
        return $_field("externalUrl");
    }

    /**
     * External URL of the error.
     */
    public SentryDetailedErrorCgBuilder externalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit the error was first seen.
     */
    public SentryDetailedErrorCgBuilder firstReleaseLastCommit() {
        return $_field("firstReleaseLastCommit");
    }

    /**
     * Commit the error was first seen.
     */
    public SentryDetailedErrorCgBuilder firstReleaseLastCommit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("firstReleaseLastCommit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Release short version the error was first seen.
     */
    public SentryDetailedErrorCgBuilder firstReleaseShortVersion() {
        return $_field("firstReleaseShortVersion");
    }

    /**
     * Release short version the error was first seen.
     */
    public SentryDetailedErrorCgBuilder firstReleaseShortVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("firstReleaseShortVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Release version the error was first seen.
     */
    public SentryDetailedErrorCgBuilder firstReleaseVersion() {
        return $_field("firstReleaseVersion");
    }

    /**
     * Release version the error was first seen.
     */
    public SentryDetailedErrorCgBuilder firstReleaseVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("firstReleaseVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the error was first seen.
     */
    public SentryDetailedErrorCgBuilder firstSeen() {
        return $_field("firstSeen");
    }

    /**
     * Timestamp when the error was first seen.
     */
    public SentryDetailedErrorCgBuilder firstSeen(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("firstSeen", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last 24hr stats of the error.
     */
    public SentryDetailedErrorCgBuilder frequency(Consumer<SentryErrorFrequencyCgBuilder> selection) {
        return $_field("frequency", new SentryErrorFrequencyCgBuilder(), selection);
    }

    /**
     * Last 24hr stats of the error.
     */
    public SentryDetailedErrorCgBuilder frequency(SentryErrorFrequencyCgBuilder selection) {
        return $_field("frequency", selection);
    }

    /**
     * Last 24hr stats of the error.
     */
    public SentryDetailedErrorCgBuilder frequency(Consumer<SentryErrorFrequencyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("frequency", new SentryErrorFrequencyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last 24hr stats of the error.
     */
    public SentryDetailedErrorCgBuilder frequency(SentryErrorFrequencyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("frequency", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab commit SHA attributed to the Error based on the release version.
     */
    public SentryDetailedErrorCgBuilder gitlabCommit() {
        return $_field("gitlabCommit");
    }

    /**
     * GitLab commit SHA attributed to the Error based on the release version.
     */
    public SentryDetailedErrorCgBuilder gitlabCommit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabCommit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the GitLab page for the GitLab commit attributed to the error.
     */
    public SentryDetailedErrorCgBuilder gitlabCommitPath() {
        return $_field("gitlabCommitPath");
    }

    /**
     * Path to the GitLab page for the GitLab commit attributed to the error.
     */
    public SentryDetailedErrorCgBuilder gitlabCommitPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabCommitPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of GitLab Issue.
     */
    public SentryDetailedErrorCgBuilder gitlabIssuePath() {
        return $_field("gitlabIssuePath");
    }

    /**
     * URL of GitLab Issue.
     */
    public SentryDetailedErrorCgBuilder gitlabIssuePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabIssuePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID (global ID) of the error.
     */
    public SentryDetailedErrorCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID (global ID) of the error.
     */
    public SentryDetailedErrorCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error tracking backend.
     */
    public SentryDetailedErrorCgBuilder integrated() {
        return $_field("integrated");
    }

    /**
     * Error tracking backend.
     */
    public SentryDetailedErrorCgBuilder integrated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("integrated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit the error was last seen.
     */
    public SentryDetailedErrorCgBuilder lastReleaseLastCommit() {
        return $_field("lastReleaseLastCommit");
    }

    /**
     * Commit the error was last seen.
     */
    public SentryDetailedErrorCgBuilder lastReleaseLastCommit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastReleaseLastCommit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Release short version the error was last seen.
     */
    public SentryDetailedErrorCgBuilder lastReleaseShortVersion() {
        return $_field("lastReleaseShortVersion");
    }

    /**
     * Release short version the error was last seen.
     */
    public SentryDetailedErrorCgBuilder lastReleaseShortVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastReleaseShortVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Release version the error was last seen.
     */
    public SentryDetailedErrorCgBuilder lastReleaseVersion() {
        return $_field("lastReleaseVersion");
    }

    /**
     * Release version the error was last seen.
     */
    public SentryDetailedErrorCgBuilder lastReleaseVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastReleaseVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the error was last seen.
     */
    public SentryDetailedErrorCgBuilder lastSeen() {
        return $_field("lastSeen");
    }

    /**
     * Timestamp when the error was last seen.
     */
    public SentryDetailedErrorCgBuilder lastSeen(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSeen", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sentry metadata message of the error.
     */
    public SentryDetailedErrorCgBuilder message() {
        return $_field("message");
    }

    /**
     * Sentry metadata message of the error.
     */
    public SentryDetailedErrorCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID (Sentry ID) of the error.
     */
    public SentryDetailedErrorCgBuilder sentryId() {
        return $_field("sentryId");
    }

    /**
     * ID (Sentry ID) of the error.
     */
    public SentryDetailedErrorCgBuilder sentryId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project (Sentry project).
     */
    public SentryDetailedErrorCgBuilder sentryProjectId() {
        return $_field("sentryProjectId");
    }

    /**
     * ID of the project (Sentry project).
     */
    public SentryDetailedErrorCgBuilder sentryProjectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryProjectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the project affected by the error.
     */
    public SentryDetailedErrorCgBuilder sentryProjectName() {
        return $_field("sentryProjectName");
    }

    /**
     * Name of the project affected by the error.
     */
    public SentryDetailedErrorCgBuilder sentryProjectName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryProjectName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Slug of the project affected by the error.
     */
    public SentryDetailedErrorCgBuilder sentryProjectSlug() {
        return $_field("sentryProjectSlug");
    }

    /**
     * Slug of the project affected by the error.
     */
    public SentryDetailedErrorCgBuilder sentryProjectSlug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryProjectSlug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Short ID (Sentry ID) of the error.
     */
    public SentryDetailedErrorCgBuilder shortId() {
        return $_field("shortId");
    }

    /**
     * Short ID (Sentry ID) of the error.
     */
    public SentryDetailedErrorCgBuilder shortId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shortId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the error.
     */
    public SentryDetailedErrorCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the error.
     */
    public SentryDetailedErrorCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags associated with the Sentry Error.
     */
    public SentryDetailedErrorCgBuilder tags(Consumer<SentryErrorTagsCgBuilder> selection) {
        return $_field("tags", new SentryErrorTagsCgBuilder(), selection);
    }

    /**
     * Tags associated with the Sentry Error.
     */
    public SentryDetailedErrorCgBuilder tags(SentryErrorTagsCgBuilder selection) {
        return $_field("tags", selection);
    }

    /**
     * Tags associated with the Sentry Error.
     */
    public SentryDetailedErrorCgBuilder tags(Consumer<SentryErrorTagsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new SentryErrorTagsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags associated with the Sentry Error.
     */
    public SentryDetailedErrorCgBuilder tags(SentryErrorTagsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the error.
     */
    public SentryDetailedErrorCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the error.
     */
    public SentryDetailedErrorCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the error.
     */
    public SentryDetailedErrorCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the error.
     */
    public SentryDetailedErrorCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of users affected by the error.
     */
    public SentryDetailedErrorCgBuilder userCount() {
        return $_field("userCount");
    }

    /**
     * Count of users affected by the error.
     */
    public SentryDetailedErrorCgBuilder userCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
