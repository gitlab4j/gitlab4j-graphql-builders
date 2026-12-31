package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Analyzer status (success/fail) for projects
 */
public class AnalyzerProjectStatusTypeCgBuilder extends CgTypeBuilder<AnalyzerProjectStatusTypeCgBuilder> {

    public AnalyzerProjectStatusTypeCgBuilder() {
        super("AnalyzerProjectStatusType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AnalyzerProjectStatusTypeCgBuilder $_addAllFields() {
        $_field("analyzerType");
        $_field("buildId");
        $_field("lastCall");
        $_field("projectId");
        $_field("status");
        $_field("updatedAt");
        return this;
    }

    /**
     * Analyzer type.
     */
    public AnalyzerProjectStatusTypeCgBuilder analyzerType() {
        return $_field("analyzerType");
    }

    /**
     * Analyzer type.
     */
    public AnalyzerProjectStatusTypeCgBuilder analyzerType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analyzerType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Build ID.
     */
    public AnalyzerProjectStatusTypeCgBuilder buildId() {
        return $_field("buildId");
    }

    /**
     * Build ID.
     */
    public AnalyzerProjectStatusTypeCgBuilder buildId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buildId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last time analyzer was called.
     */
    public AnalyzerProjectStatusTypeCgBuilder lastCall() {
        return $_field("lastCall");
    }

    /**
     * Last time analyzer was called.
     */
    public AnalyzerProjectStatusTypeCgBuilder lastCall(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastCall", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project ID.
     */
    public AnalyzerProjectStatusTypeCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * Project ID.
     */
    public AnalyzerProjectStatusTypeCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the build associated with the analyzer status. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyzerProjectStatusTypeCgBuilder source() {
        return $_field("source");
    }

    /**
     * Source of the build associated with the analyzer status. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyzerProjectStatusTypeCgBuilder source(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Analyzer status.
     */
    public AnalyzerProjectStatusTypeCgBuilder status() {
        return $_field("status");
    }

    /**
     * Analyzer status.
     */
    public AnalyzerProjectStatusTypeCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the status was last updated.
     */
    public AnalyzerProjectStatusTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the status was last updated.
     */
    public AnalyzerProjectStatusTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
