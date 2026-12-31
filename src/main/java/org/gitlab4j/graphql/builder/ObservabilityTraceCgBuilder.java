package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * ObservabilityTrace represents a connection between an issue and a trace
 */
public class ObservabilityTraceCgBuilder extends CgTypeBuilder<ObservabilityTraceCgBuilder> {

    public ObservabilityTraceCgBuilder() {
        super("ObservabilityTrace");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ObservabilityTraceCgBuilder $_addAllFields() {
        $_field("traceIdentifier");
        return this;
    }

    /**
     * Issue associated with the trace.
     */
    public ObservabilityTraceCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issue associated with the trace.
     */
    public ObservabilityTraceCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issue associated with the trace.
     */
    public ObservabilityTraceCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue associated with the trace.
     */
    public ObservabilityTraceCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the trace.
     */
    public ObservabilityTraceCgBuilder traceIdentifier() {
        return $_field("traceIdentifier");
    }

    /**
     * Identifier of the trace.
     */
    public ObservabilityTraceCgBuilder traceIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("traceIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }
}
