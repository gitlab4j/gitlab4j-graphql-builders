package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents security reports comparison for vulnerability findings.
 */
public class FindingReportsComparerCgBuilder extends CgTypeBuilder<FindingReportsComparerCgBuilder> {

    public FindingReportsComparerCgBuilder() {
        super("FindingReportsComparer");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public FindingReportsComparerCgBuilder $_addAllFields() {
        $_field("status");
        $_field("statusReason");
        return this;
    }

    /**
     * Compared security report. Introduced in GitLab 16.1: Status: Experiment.
     */
    public FindingReportsComparerCgBuilder report(Consumer<ComparedSecurityReportCgBuilder> selection) {
        return $_field("report", new ComparedSecurityReportCgBuilder(), selection);
    }

    /**
     * Compared security report. Introduced in GitLab 16.1: Status: Experiment.
     */
    public FindingReportsComparerCgBuilder report(ComparedSecurityReportCgBuilder selection) {
        return $_field("report", selection);
    }

    /**
     * Compared security report. Introduced in GitLab 16.1: Status: Experiment.
     */
    public FindingReportsComparerCgBuilder report(Consumer<ComparedSecurityReportCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("report", new ComparedSecurityReportCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compared security report. Introduced in GitLab 16.1: Status: Experiment.
     */
    public FindingReportsComparerCgBuilder report(ComparedSecurityReportCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("report", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Comparison status.
     */
    public FindingReportsComparerCgBuilder status() {
        return $_field("status");
    }

    /**
     * Comparison status.
     */
    public FindingReportsComparerCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text explaining the status.
     */
    public FindingReportsComparerCgBuilder statusReason() {
        return $_field("statusReason");
    }

    /**
     * Text explaining the status.
     */
    public FindingReportsComparerCgBuilder statusReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusReason", new CgFieldBuilder.WithoutArgs(), options);
    }
}
