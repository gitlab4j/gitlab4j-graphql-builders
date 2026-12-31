package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Counts for each analyzer status in the group and subgroups.
 */
public class AnalyzerGroupStatusTypeCgBuilder extends CgTypeBuilder<AnalyzerGroupStatusTypeCgBuilder> {

    public AnalyzerGroupStatusTypeCgBuilder() {
        super("AnalyzerGroupStatusType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AnalyzerGroupStatusTypeCgBuilder $_addAllFields() {
        $_field("analyzerType");
        $_field("failure");
        $_field("namespaceId");
        $_field("notConfigured");
        $_field("stale");
        $_field("success");
        $_field("totalProjectsCount");
        $_field("updatedAt");
        return this;
    }

    /**
     * Analyzer type.
     */
    public AnalyzerGroupStatusTypeCgBuilder analyzerType() {
        return $_field("analyzerType");
    }

    /**
     * Analyzer type.
     */
    public AnalyzerGroupStatusTypeCgBuilder analyzerType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analyzerType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects where `analyzer_type` failed to execute.
     */
    public AnalyzerGroupStatusTypeCgBuilder failure() {
        return $_field("failure");
    }

    /**
     * Number of projects where `analyzer_type` failed to execute.
     */
    public AnalyzerGroupStatusTypeCgBuilder failure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace ID.
     */
    public AnalyzerGroupStatusTypeCgBuilder namespaceId() {
        return $_field("namespaceId");
    }

    /**
     * Namespace ID.
     */
    public AnalyzerGroupStatusTypeCgBuilder namespaceId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects where `analyzer_type` is not configured.
     */
    public AnalyzerGroupStatusTypeCgBuilder notConfigured() {
        return $_field("notConfigured");
    }

    /**
     * Number of projects where `analyzer_type` is not configured.
     */
    public AnalyzerGroupStatusTypeCgBuilder notConfigured(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notConfigured", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects where `analyzer_type` has not run in three consecutive pipelines in the default branch.
     */
    public AnalyzerGroupStatusTypeCgBuilder stale() {
        return $_field("stale");
    }

    /**
     * Number of projects where `analyzer_type` has not run in three consecutive pipelines in the default branch.
     */
    public AnalyzerGroupStatusTypeCgBuilder stale(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stale", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects where `analyzer_type` completed successfully.
     */
    public AnalyzerGroupStatusTypeCgBuilder success() {
        return $_field("success");
    }

    /**
     * Number of projects where `analyzer_type` completed successfully.
     */
    public AnalyzerGroupStatusTypeCgBuilder success(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("success", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects descending from the group.
     */
    public AnalyzerGroupStatusTypeCgBuilder totalProjectsCount() {
        return $_field("totalProjectsCount");
    }

    /**
     * Total number of projects descending from the group.
     */
    public AnalyzerGroupStatusTypeCgBuilder totalProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the status was last updated.
     */
    public AnalyzerGroupStatusTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the status was last updated.
     */
    public AnalyzerGroupStatusTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
