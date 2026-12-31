package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents vulnerability metrics by age with filtering and grouping capabilities
 */
public class VulnerabilitiesByAgeCgBuilder extends CgTypeBuilder<VulnerabilitiesByAgeCgBuilder> {

    public VulnerabilitiesByAgeCgBuilder() {
        super("VulnerabilitiesByAge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerabilitiesByAgeCgBuilder $_addAllFields() {
        $_field("count");
        $_field("name");
        return this;
    }

    /**
     * Vulnerability counts grouped by report type.
     */
    public VulnerabilitiesByAgeCgBuilder byReportType(Consumer<VulnerabilityReportTypeCountCgBuilder> selection) {
        return $_field("byReportType", new VulnerabilityReportTypeCountCgBuilder(), selection);
    }

    /**
     * Vulnerability counts grouped by report type.
     */
    public VulnerabilitiesByAgeCgBuilder byReportType(VulnerabilityReportTypeCountCgBuilder selection) {
        return $_field("byReportType", selection);
    }

    /**
     * Vulnerability counts grouped by report type.
     */
    public VulnerabilitiesByAgeCgBuilder byReportType(Consumer<VulnerabilityReportTypeCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("byReportType", new VulnerabilityReportTypeCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability counts grouped by report type.
     */
    public VulnerabilitiesByAgeCgBuilder byReportType(VulnerabilityReportTypeCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("byReportType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesByAgeCgBuilder bySeverity(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("bySeverity", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesByAgeCgBuilder bySeverity(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("bySeverity", selection);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesByAgeCgBuilder bySeverity(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bySeverity", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesByAgeCgBuilder bySeverity(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bySeverity", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of vulnerabilities in the age band.
     */
    public VulnerabilitiesByAgeCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of vulnerabilities in the age band.
     */
    public VulnerabilitiesByAgeCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Age band name ("&lt; 7 days", "7 - 14 days",<br>
     * "15 - 30 days", "31 - 60 days", "61 - 90 days", "91 - 180 days", "&gt; 180 days" ).
     */
    public VulnerabilitiesByAgeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Age band name ("&lt; 7 days", "7 - 14 days",<br>
     * "15 - 30 days", "31 - 60 days", "61 - 90 days", "91 - 180 days", "&gt; 180 days" ).
     */
    public VulnerabilitiesByAgeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
