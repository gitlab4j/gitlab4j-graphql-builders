package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents vulnerability metrics over time with filtering and grouping capabilities
 */
public class VulnerabilitiesOverTimeCgBuilder extends CgTypeBuilder<VulnerabilitiesOverTimeCgBuilder> {

    public VulnerabilitiesOverTimeCgBuilder() {
        super("VulnerabilitiesOverTime");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerabilitiesOverTimeCgBuilder $_addAllFields() {
        $_field("count");
        $_field("date");
        return this;
    }

    /**
     * Vulnerability counts grouped by report type.
     */
    public VulnerabilitiesOverTimeCgBuilder byReportType(Consumer<VulnerabilityReportTypeCountCgBuilder> selection) {
        return $_field("byReportType", new VulnerabilityReportTypeCountCgBuilder(), selection);
    }

    /**
     * Vulnerability counts grouped by report type.
     */
    public VulnerabilitiesOverTimeCgBuilder byReportType(VulnerabilityReportTypeCountCgBuilder selection) {
        return $_field("byReportType", selection);
    }

    /**
     * Vulnerability counts grouped by report type.
     */
    public VulnerabilitiesOverTimeCgBuilder byReportType(Consumer<VulnerabilityReportTypeCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("byReportType", new VulnerabilityReportTypeCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability counts grouped by report type.
     */
    public VulnerabilitiesOverTimeCgBuilder byReportType(VulnerabilityReportTypeCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("byReportType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesOverTimeCgBuilder bySeverity(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("bySeverity", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesOverTimeCgBuilder bySeverity(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("bySeverity", selection);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesOverTimeCgBuilder bySeverity(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bySeverity", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesOverTimeCgBuilder bySeverity(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bySeverity", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of vulnerabilities for the date.
     */
    public VulnerabilitiesOverTimeCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of vulnerabilities for the date.
     */
    public VulnerabilitiesOverTimeCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date for the metrics.
     */
    public VulnerabilitiesOverTimeCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date for the metrics.
     */
    public VulnerabilitiesOverTimeCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }
}
