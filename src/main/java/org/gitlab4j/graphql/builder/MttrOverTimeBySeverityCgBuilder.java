package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Mean time to remediation for a single severity within a weekly bucket
 */
public class MttrOverTimeBySeverityCgBuilder extends CgTypeBuilder<MttrOverTimeBySeverityCgBuilder> {

    public MttrOverTimeBySeverityCgBuilder() {
        super("MttrOverTimeBySeverity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MttrOverTimeBySeverityCgBuilder $_addAllFields() {
        $_field("count");
        $_field("mttr");
        $_field("severity");
        $_field("sumDays");
        return this;
    }

    /**
     * Number of vulnerabilities of the severity remediated in the bucket.
     */
    public MttrOverTimeBySeverityCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of vulnerabilities of the severity remediated in the bucket.
     */
    public MttrOverTimeBySeverityCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean time to remediation for the severity, in days (sumDays / count). Null when the count is 0.
     */
    public MttrOverTimeBySeverityCgBuilder mttr() {
        return $_field("mttr");
    }

    /**
     * Mean time to remediation for the severity, in days (sumDays / count). Null when the count is 0.
     */
    public MttrOverTimeBySeverityCgBuilder mttr(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mttr", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity the breakdown applies to.
     */
    public MttrOverTimeBySeverityCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity the breakdown applies to.
     */
    public MttrOverTimeBySeverityCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sum of remediation time, in days, across vulnerabilities of the severity remediated in the bucket.
     */
    public MttrOverTimeBySeverityCgBuilder sumDays() {
        return $_field("sumDays");
    }

    /**
     * Sum of remediation time, in days, across vulnerabilities of the severity remediated in the bucket.
     */
    public MttrOverTimeBySeverityCgBuilder sumDays(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sumDays", new CgFieldBuilder.WithoutArgs(), options);
    }
}
