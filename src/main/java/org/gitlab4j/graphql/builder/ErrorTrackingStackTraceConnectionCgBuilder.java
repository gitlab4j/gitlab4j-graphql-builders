package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ErrorTrackingStackTrace.
 */
public class ErrorTrackingStackTraceConnectionCgBuilder extends CgTypeBuilder<ErrorTrackingStackTraceConnectionCgBuilder> {

    public ErrorTrackingStackTraceConnectionCgBuilder() {
        super("ErrorTrackingStackTraceConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder edges(Consumer<ErrorTrackingStackTraceEdgeCgBuilder> selection) {
        return $_field("edges", new ErrorTrackingStackTraceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder edges(ErrorTrackingStackTraceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder edges(Consumer<ErrorTrackingStackTraceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ErrorTrackingStackTraceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder edges(ErrorTrackingStackTraceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder nodes(Consumer<ErrorTrackingStackTraceCgBuilder> selection) {
        return $_field("nodes", new ErrorTrackingStackTraceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder nodes(ErrorTrackingStackTraceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder nodes(Consumer<ErrorTrackingStackTraceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ErrorTrackingStackTraceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder nodes(ErrorTrackingStackTraceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ErrorTrackingStackTraceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>count</code>. The required ones are always parameters of the method.
     */
    public static class CountArgs extends CgFieldBuilder<CountArgs> {

        public CountArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}
