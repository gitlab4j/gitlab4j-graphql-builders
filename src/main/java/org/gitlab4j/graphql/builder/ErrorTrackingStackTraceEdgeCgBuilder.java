package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ErrorTrackingStackTraceEdgeCgBuilder extends CgTypeBuilder<ErrorTrackingStackTraceEdgeCgBuilder> {

    public ErrorTrackingStackTraceEdgeCgBuilder() {
        super("ErrorTrackingStackTraceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ErrorTrackingStackTraceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ErrorTrackingStackTraceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ErrorTrackingStackTraceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ErrorTrackingStackTraceEdgeCgBuilder node(Consumer<ErrorTrackingStackTraceCgBuilder> selection) {
        return $_field("node", new ErrorTrackingStackTraceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ErrorTrackingStackTraceEdgeCgBuilder node(ErrorTrackingStackTraceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ErrorTrackingStackTraceEdgeCgBuilder node(Consumer<ErrorTrackingStackTraceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ErrorTrackingStackTraceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ErrorTrackingStackTraceEdgeCgBuilder node(ErrorTrackingStackTraceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
