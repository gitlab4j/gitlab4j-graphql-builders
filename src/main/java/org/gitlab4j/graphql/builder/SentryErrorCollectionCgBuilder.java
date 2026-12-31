package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An object containing a collection of Sentry errors, and a detailed error
 */
public class SentryErrorCollectionCgBuilder extends CgTypeBuilder<SentryErrorCollectionCgBuilder> {

    public SentryErrorCollectionCgBuilder() {
        super("SentryErrorCollection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryErrorCollectionCgBuilder $_addAllFields() {
        $_field("externalUrl");
        return this;
    }

    /**
     * Detailed version of a Sentry error on the project.
     */
    public SentryErrorCollectionCgBuilder detailedError(Consumer<SentryDetailedErrorCgBuilder> selection) {
        return $_field("detailedError", new SentryDetailedErrorCgBuilder(), selection);
    }

    /**
     * Detailed version of a Sentry error on the project.
     */
    public SentryErrorCollectionCgBuilder detailedError(SentryDetailedErrorCgBuilder selection) {
        return $_field("detailedError", selection);
    }

    /**
     * Detailed version of a Sentry error on the project.
     */
    public SentryErrorCollectionCgBuilder detailedError(Consumer<SentryDetailedErrorCgBuilder> selection, Consumer<DetailedErrorArgs> options) {
        return $_field("detailedError", new SentryDetailedErrorCgBuilder(), selection, new DetailedErrorArgs(), options);
    }

    /**
     * Detailed version of a Sentry error on the project.
     */
    public SentryErrorCollectionCgBuilder detailedError(SentryDetailedErrorCgBuilder selection, Consumer<DetailedErrorArgs> options) {
        return $_field("detailedError", selection, new DetailedErrorArgs(), options);
    }

    /**
     * Stack Trace of Sentry Error.
     */
    public SentryErrorCollectionCgBuilder errorStackTrace(Consumer<SentryErrorStackTraceCgBuilder> selection) {
        return $_field("errorStackTrace", new SentryErrorStackTraceCgBuilder(), selection);
    }

    /**
     * Stack Trace of Sentry Error.
     */
    public SentryErrorCollectionCgBuilder errorStackTrace(SentryErrorStackTraceCgBuilder selection) {
        return $_field("errorStackTrace", selection);
    }

    /**
     * Stack Trace of Sentry Error.
     */
    public SentryErrorCollectionCgBuilder errorStackTrace(Consumer<SentryErrorStackTraceCgBuilder> selection, Consumer<ErrorStackTraceArgs> options) {
        return $_field("errorStackTrace", new SentryErrorStackTraceCgBuilder(), selection, new ErrorStackTraceArgs(), options);
    }

    /**
     * Stack Trace of Sentry Error.
     */
    public SentryErrorCollectionCgBuilder errorStackTrace(SentryErrorStackTraceCgBuilder selection, Consumer<ErrorStackTraceArgs> options) {
        return $_field("errorStackTrace", selection, new ErrorStackTraceArgs(), options);
    }

    /**
     * Collection of Sentry Errors.
     */
    public SentryErrorCollectionCgBuilder errors(Consumer<SentryErrorConnectionCgBuilder> selection) {
        return $_field("errors", new SentryErrorConnectionCgBuilder(), selection);
    }

    /**
     * Collection of Sentry Errors.
     */
    public SentryErrorCollectionCgBuilder errors(SentryErrorConnectionCgBuilder selection) {
        return $_field("errors", selection);
    }

    /**
     * Collection of Sentry Errors.
     */
    public SentryErrorCollectionCgBuilder errors(Consumer<SentryErrorConnectionCgBuilder> selection, Consumer<ErrorsArgs> options) {
        return $_field("errors", new SentryErrorConnectionCgBuilder(), selection, new ErrorsArgs(), options);
    }

    /**
     * Collection of Sentry Errors.
     */
    public SentryErrorCollectionCgBuilder errors(SentryErrorConnectionCgBuilder selection, Consumer<ErrorsArgs> options) {
        return $_field("errors", selection, new ErrorsArgs(), options);
    }

    /**
     * External URL for Sentry.
     */
    public SentryErrorCollectionCgBuilder externalUrl() {
        return $_field("externalUrl");
    }

    /**
     * External URL for Sentry.
     */
    public SentryErrorCollectionCgBuilder externalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>detailedError</code>. The required ones are always parameters of the method.
     */
    public static class DetailedErrorArgs extends CgFieldBuilder<DetailedErrorArgs> {

        public DetailedErrorArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the Sentry issue.
         */
        public DetailedErrorArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the Sentry issue.
         */
        public DetailedErrorArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>errorStackTrace</code>. The required ones are always parameters of the method.
     */
    public static class ErrorStackTraceArgs extends CgFieldBuilder<ErrorStackTraceArgs> {

        public ErrorStackTraceArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the Sentry issue.
         */
        public ErrorStackTraceArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the Sentry issue.
         */
        public ErrorStackTraceArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>errors</code>. The required ones are always parameters of the method.
     */
    public static class ErrorsArgs extends CgFieldBuilder<ErrorsArgs> {

        public ErrorsArgs $_addAllArgs() {
            $_arg("searchTerm");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for the Sentry error details.
         */
        public ErrorsArgs searchTerm() {
            return $_arg("searchTerm");
        }

        /**
         * Search query for the Sentry error details.
         */
        public ErrorsArgs searchTerm(Consumer<CgArgBuilder> options) {
            return $_arg("searchTerm", options);
        }

        /**
         * Attribute to sort on. Options are frequency, first_seen, last_seen. last_seen is default.
         */
        public ErrorsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Attribute to sort on. Options are frequency, first_seen, last_seen. last_seen is default.
         */
        public ErrorsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ErrorsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ErrorsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ErrorsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ErrorsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ErrorsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ErrorsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ErrorsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ErrorsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
