package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Mean time to remediation for a single weekly (Monday to Sunday) bucket, with optional breakdowns by severity and report type
 */
public class MttrOverTimeBucketCgBuilder extends CgTypeBuilder<MttrOverTimeBucketCgBuilder> {

    public MttrOverTimeBucketCgBuilder() {
        super("MttrOverTimeBucket");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MttrOverTimeBucketCgBuilder $_addAllFields() {
        $_field("count");
        $_field("endDate");
        $_field("mttr");
        $_field("startDate");
        $_field("sumDays");
        return this;
    }

    /**
     * Remediation metrics for the bucket broken down by report type.
     */
    public MttrOverTimeBucketCgBuilder byReportType(Consumer<MttrOverTimeByReportTypeCgBuilder> selection) {
        return $_field("byReportType", new MttrOverTimeByReportTypeCgBuilder(), selection);
    }

    /**
     * Remediation metrics for the bucket broken down by report type.
     */
    public MttrOverTimeBucketCgBuilder byReportType(MttrOverTimeByReportTypeCgBuilder selection) {
        return $_field("byReportType", selection);
    }

    /**
     * Remediation metrics for the bucket broken down by report type.
     */
    public MttrOverTimeBucketCgBuilder byReportType(Consumer<MttrOverTimeByReportTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("byReportType", new MttrOverTimeByReportTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Remediation metrics for the bucket broken down by report type.
     */
    public MttrOverTimeBucketCgBuilder byReportType(MttrOverTimeByReportTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("byReportType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Remediation metrics for the bucket broken down by severity.
     */
    public MttrOverTimeBucketCgBuilder bySeverity(Consumer<MttrOverTimeBySeverityCgBuilder> selection) {
        return $_field("bySeverity", new MttrOverTimeBySeverityCgBuilder(), selection);
    }

    /**
     * Remediation metrics for the bucket broken down by severity.
     */
    public MttrOverTimeBucketCgBuilder bySeverity(MttrOverTimeBySeverityCgBuilder selection) {
        return $_field("bySeverity", selection);
    }

    /**
     * Remediation metrics for the bucket broken down by severity.
     */
    public MttrOverTimeBucketCgBuilder bySeverity(Consumer<MttrOverTimeBySeverityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bySeverity", new MttrOverTimeBySeverityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Remediation metrics for the bucket broken down by severity.
     */
    public MttrOverTimeBucketCgBuilder bySeverity(MttrOverTimeBySeverityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bySeverity", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of vulnerabilities remediated in the bucket. Denominator of the MTTR average.
     */
    public MttrOverTimeBucketCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of vulnerabilities remediated in the bucket. Denominator of the MTTR average.
     */
    public MttrOverTimeBucketCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * End of the weekly bucket (Sunday). Capped at the current date, so the most recent bucket may be partial.
     */
    public MttrOverTimeBucketCgBuilder endDate() {
        return $_field("endDate");
    }

    /**
     * End of the weekly bucket (Sunday). Capped at the current date, so the most recent bucket may be partial.
     */
    public MttrOverTimeBucketCgBuilder endDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean time to remediation, in days (sumDays / count). Null when no vulnerabilities were remediated in the bucket.
     */
    public MttrOverTimeBucketCgBuilder mttr() {
        return $_field("mttr");
    }

    /**
     * Mean time to remediation, in days (sumDays / count). Null when no vulnerabilities were remediated in the bucket.
     */
    public MttrOverTimeBucketCgBuilder mttr(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mttr", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start of the weekly bucket (Monday).
     */
    public MttrOverTimeBucketCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Start of the weekly bucket (Monday).
     */
    public MttrOverTimeBucketCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sum of remediation time, in days, across vulnerabilities remediated in the bucket. Numerator of the MTTR average.
     */
    public MttrOverTimeBucketCgBuilder sumDays() {
        return $_field("sumDays");
    }

    /**
     * Sum of remediation time, in days, across vulnerabilities remediated in the bucket. Numerator of the MTTR average.
     */
    public MttrOverTimeBucketCgBuilder sumDays(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sumDays", new CgFieldBuilder.WithoutArgs(), options);
    }
}
