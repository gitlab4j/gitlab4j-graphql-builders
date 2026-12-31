package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * ObservabilityLog represents a connection between an issue and a log entry
 */
public class ObservabilityLogCgBuilder extends CgTypeBuilder<ObservabilityLogCgBuilder> {

    public ObservabilityLogCgBuilder() {
        super("ObservabilityLog");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ObservabilityLogCgBuilder $_addAllFields() {
        $_field("fingerprint");
        $_field("serviceName");
        $_field("severityNumber");
        $_field("timestamp");
        $_field("traceIdentifier");
        return this;
    }

    /**
     * Log fingerprint of the log.
     */
    public ObservabilityLogCgBuilder fingerprint() {
        return $_field("fingerprint");
    }

    /**
     * Log fingerprint of the log.
     */
    public ObservabilityLogCgBuilder fingerprint(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fingerprint", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue associated with the log.
     */
    public ObservabilityLogCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issue associated with the log.
     */
    public ObservabilityLogCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issue associated with the log.
     */
    public ObservabilityLogCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue associated with the log.
     */
    public ObservabilityLogCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service name of the log.
     */
    public ObservabilityLogCgBuilder serviceName() {
        return $_field("serviceName");
    }

    /**
     * Service name of the log.
     */
    public ObservabilityLogCgBuilder serviceName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity number of the log.
     */
    public ObservabilityLogCgBuilder severityNumber() {
        return $_field("severityNumber");
    }

    /**
     * Severity number of the log.
     */
    public ObservabilityLogCgBuilder severityNumber(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severityNumber", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the log.
     */
    public ObservabilityLogCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * Timestamp of the log.
     */
    public ObservabilityLogCgBuilder timestamp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timestamp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trace identifier of the log.
     */
    public ObservabilityLogCgBuilder traceIdentifier() {
        return $_field("traceIdentifier");
    }

    /**
     * Trace identifier of the log.
     */
    public ObservabilityLogCgBuilder traceIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("traceIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }
}
