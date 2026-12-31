package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents reports comparison for code quality.
 */
public class CodequalityReportsComparerCgBuilder extends CgTypeBuilder<CodequalityReportsComparerCgBuilder> {

    public CodequalityReportsComparerCgBuilder() {
        super("CodequalityReportsComparer");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodequalityReportsComparerCgBuilder $_addAllFields() {
        $_field("status");
        return this;
    }

    /**
     * Compared codequality report.
     */
    public CodequalityReportsComparerCgBuilder report(Consumer<CodequalityReportsComparerReportCgBuilder> selection) {
        return $_field("report", new CodequalityReportsComparerReportCgBuilder(), selection);
    }

    /**
     * Compared codequality report.
     */
    public CodequalityReportsComparerCgBuilder report(CodequalityReportsComparerReportCgBuilder selection) {
        return $_field("report", selection);
    }

    /**
     * Compared codequality report.
     */
    public CodequalityReportsComparerCgBuilder report(Consumer<CodequalityReportsComparerReportCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("report", new CodequalityReportsComparerReportCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compared codequality report.
     */
    public CodequalityReportsComparerCgBuilder report(CodequalityReportsComparerReportCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("report", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compared codequality report generation status.
     */
    public CodequalityReportsComparerCgBuilder status() {
        return $_field("status");
    }

    /**
     * Compared codequality report generation status.
     */
    public CodequalityReportsComparerCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
