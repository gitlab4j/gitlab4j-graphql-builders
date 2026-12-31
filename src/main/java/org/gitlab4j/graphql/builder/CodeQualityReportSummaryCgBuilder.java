package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Code Quality report for a pipeline
 */
public class CodeQualityReportSummaryCgBuilder extends CgTypeBuilder<CodeQualityReportSummaryCgBuilder> {

    public CodeQualityReportSummaryCgBuilder() {
        super("CodeQualityReportSummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodeQualityReportSummaryCgBuilder $_addAllFields() {
        $_field("blocker");
        $_field("count");
        $_field("critical");
        $_field("info");
        $_field("major");
        $_field("minor");
        $_field("unknown");
        return this;
    }

    /**
     * Total number of blocker status.
     */
    public CodeQualityReportSummaryCgBuilder blocker() {
        return $_field("blocker");
    }

    /**
     * Total number of blocker status.
     */
    public CodeQualityReportSummaryCgBuilder blocker(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blocker", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of Code Quality reports.
     */
    public CodeQualityReportSummaryCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of Code Quality reports.
     */
    public CodeQualityReportSummaryCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of critical status.
     */
    public CodeQualityReportSummaryCgBuilder critical() {
        return $_field("critical");
    }

    /**
     * Total number of critical status.
     */
    public CodeQualityReportSummaryCgBuilder critical(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("critical", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of info status.
     */
    public CodeQualityReportSummaryCgBuilder info() {
        return $_field("info");
    }

    /**
     * Total number of info status.
     */
    public CodeQualityReportSummaryCgBuilder info(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("info", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of major status.
     */
    public CodeQualityReportSummaryCgBuilder major() {
        return $_field("major");
    }

    /**
     * Total number of major status.
     */
    public CodeQualityReportSummaryCgBuilder major(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("major", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of minor status.
     */
    public CodeQualityReportSummaryCgBuilder minor() {
        return $_field("minor");
    }

    /**
     * Total number of minor status.
     */
    public CodeQualityReportSummaryCgBuilder minor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of unknown status.
     */
    public CodeQualityReportSummaryCgBuilder unknown() {
        return $_field("unknown");
    }

    /**
     * Total number of unknown status.
     */
    public CodeQualityReportSummaryCgBuilder unknown(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unknown", new CgFieldBuilder.WithoutArgs(), options);
    }
}
