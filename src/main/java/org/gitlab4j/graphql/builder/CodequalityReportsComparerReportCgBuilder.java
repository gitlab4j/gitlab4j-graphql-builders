package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents compared code quality report.
 */
public class CodequalityReportsComparerReportCgBuilder extends CgTypeBuilder<CodequalityReportsComparerReportCgBuilder> {

    public CodequalityReportsComparerReportCgBuilder() {
        super("CodequalityReportsComparerReport");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodequalityReportsComparerReportCgBuilder $_addAllFields() {
        $_field("status");
        return this;
    }

    /**
     * All code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder existingErrors(Consumer<CodequalityReportsComparerReportDegradationCgBuilder> selection) {
        return $_field("existingErrors", new CodequalityReportsComparerReportDegradationCgBuilder(), selection);
    }

    /**
     * All code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder existingErrors(CodequalityReportsComparerReportDegradationCgBuilder selection) {
        return $_field("existingErrors", selection);
    }

    /**
     * All code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder existingErrors(Consumer<CodequalityReportsComparerReportDegradationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("existingErrors", new CodequalityReportsComparerReportDegradationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder existingErrors(CodequalityReportsComparerReportDegradationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("existingErrors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder newErrors(Consumer<CodequalityReportsComparerReportDegradationCgBuilder> selection) {
        return $_field("newErrors", new CodequalityReportsComparerReportDegradationCgBuilder(), selection);
    }

    /**
     * New code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder newErrors(CodequalityReportsComparerReportDegradationCgBuilder selection) {
        return $_field("newErrors", selection);
    }

    /**
     * New code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder newErrors(Consumer<CodequalityReportsComparerReportDegradationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newErrors", new CodequalityReportsComparerReportDegradationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder newErrors(CodequalityReportsComparerReportDegradationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newErrors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resolved code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder resolvedErrors(Consumer<CodequalityReportsComparerReportDegradationCgBuilder> selection) {
        return $_field("resolvedErrors", new CodequalityReportsComparerReportDegradationCgBuilder(), selection);
    }

    /**
     * Resolved code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder resolvedErrors(CodequalityReportsComparerReportDegradationCgBuilder selection) {
        return $_field("resolvedErrors", selection);
    }

    /**
     * Resolved code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder resolvedErrors(Consumer<CodequalityReportsComparerReportDegradationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedErrors", new CodequalityReportsComparerReportDegradationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resolved code quality degradations.
     */
    public CodequalityReportsComparerReportCgBuilder resolvedErrors(CodequalityReportsComparerReportDegradationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedErrors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of report.
     */
    public CodequalityReportsComparerReportCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of report.
     */
    public CodequalityReportsComparerReportCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Codequality report summary.
     */
    public CodequalityReportsComparerReportCgBuilder summary(Consumer<CodequalityReportsComparerReportSummaryCgBuilder> selection) {
        return $_field("summary", new CodequalityReportsComparerReportSummaryCgBuilder(), selection);
    }

    /**
     * Codequality report summary.
     */
    public CodequalityReportsComparerReportCgBuilder summary(CodequalityReportsComparerReportSummaryCgBuilder selection) {
        return $_field("summary", selection);
    }

    /**
     * Codequality report summary.
     */
    public CodequalityReportsComparerReportCgBuilder summary(Consumer<CodequalityReportsComparerReportSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summary", new CodequalityReportsComparerReportSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Codequality report summary.
     */
    public CodequalityReportsComparerReportCgBuilder summary(CodequalityReportsComparerReportSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
