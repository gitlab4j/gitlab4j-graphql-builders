package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Mean time to remediation for a single report type within a weekly bucket
 */
public class MttrOverTimeByReportTypeCgBuilder extends CgTypeBuilder<MttrOverTimeByReportTypeCgBuilder> {

    public MttrOverTimeByReportTypeCgBuilder() {
        super("MttrOverTimeByReportType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MttrOverTimeByReportTypeCgBuilder $_addAllFields() {
        $_field("count");
        $_field("mttr");
        $_field("reportType");
        $_field("sumDays");
        return this;
    }

    /**
     * Number of vulnerabilities of the report type remediated in the bucket.
     */
    public MttrOverTimeByReportTypeCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of vulnerabilities of the report type remediated in the bucket.
     */
    public MttrOverTimeByReportTypeCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean time to remediation for the report type, in days (sumDays / count). Null when the count is 0.
     */
    public MttrOverTimeByReportTypeCgBuilder mttr() {
        return $_field("mttr");
    }

    /**
     * Mean time to remediation for the report type, in days (sumDays / count). Null when the count is 0.
     */
    public MttrOverTimeByReportTypeCgBuilder mttr(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mttr", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Report type the breakdown applies to.
     */
    public MttrOverTimeByReportTypeCgBuilder reportType() {
        return $_field("reportType");
    }

    /**
     * Report type the breakdown applies to.
     */
    public MttrOverTimeByReportTypeCgBuilder reportType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sum of remediation time, in days, across vulnerabilities of the report type remediated in the bucket.
     */
    public MttrOverTimeByReportTypeCgBuilder sumDays() {
        return $_field("sumDays");
    }

    /**
     * Sum of remediation time, in days, across vulnerabilities of the report type remediated in the bucket.
     */
    public MttrOverTimeByReportTypeCgBuilder sumDays(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sumDays", new CgFieldBuilder.WithoutArgs(), options);
    }
}
