package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a summary of the compared codequality report.
 */
public class CodequalityReportsComparerReportSummaryCgBuilder extends CgTypeBuilder<CodequalityReportsComparerReportSummaryCgBuilder> {

    public CodequalityReportsComparerReportSummaryCgBuilder() {
        super("CodequalityReportsComparerReportSummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodequalityReportsComparerReportSummaryCgBuilder $_addAllFields() {
        $_field("errored");
        $_field("resolved");
        $_field("total");
        return this;
    }

    /**
     * Count of code quality errors.
     */
    public CodequalityReportsComparerReportSummaryCgBuilder errored() {
        return $_field("errored");
    }

    /**
     * Count of code quality errors.
     */
    public CodequalityReportsComparerReportSummaryCgBuilder errored(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errored", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of resolved code quality degradations.
     */
    public CodequalityReportsComparerReportSummaryCgBuilder resolved() {
        return $_field("resolved");
    }

    /**
     * Count of resolved code quality degradations.
     */
    public CodequalityReportsComparerReportSummaryCgBuilder resolved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of code quality degradations.
     */
    public CodequalityReportsComparerReportSummaryCgBuilder total() {
        return $_field("total");
    }

    /**
     * Total count of code quality degradations.
     */
    public CodequalityReportsComparerReportSummaryCgBuilder total(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new CgFieldBuilder.WithoutArgs(), options);
    }
}
