package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Statistics for CI/CD job analytics
 */
public class CiJobAnalyticsStatisticsCgBuilder extends CgTypeBuilder<CiJobAnalyticsStatisticsCgBuilder> {

    public CiJobAnalyticsStatisticsCgBuilder() {
        super("CiJobAnalyticsStatistics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobAnalyticsStatisticsCgBuilder $_addAllFields() {
        $_field("count");
        $_field("rate");
        return this;
    }

    /**
     * Count of jobs, optionally filtered by status.
     */
    public CiJobAnalyticsStatisticsCgBuilder count() {
        return $_field("count");
    }

    /**
     * Count of jobs, optionally filtered by status.
     */
    public CiJobAnalyticsStatisticsCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * Duration statistics for the jobs.
     */
    public CiJobAnalyticsStatisticsCgBuilder durationStatistics(Consumer<CiDurationStatisticsCgBuilder> selection) {
        return $_field("durationStatistics", new CiDurationStatisticsCgBuilder(), selection);
    }

    /**
     * Duration statistics for the jobs.
     */
    public CiJobAnalyticsStatisticsCgBuilder durationStatistics(CiDurationStatisticsCgBuilder selection) {
        return $_field("durationStatistics", selection);
    }

    /**
     * Duration statistics for the jobs.
     */
    public CiJobAnalyticsStatisticsCgBuilder durationStatistics(Consumer<CiDurationStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationStatistics", new CiDurationStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duration statistics for the jobs.
     */
    public CiJobAnalyticsStatisticsCgBuilder durationStatistics(CiDurationStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationStatistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Percentage of jobs, optionally filtered by status. SUCCESS and FAILED rates use (success + failed) as the denominator; OTHER (canceled or skipped) uses the total job count.
     */
    public CiJobAnalyticsStatisticsCgBuilder rate() {
        return $_field("rate");
    }

    /**
     * Percentage of jobs, optionally filtered by status. SUCCESS and FAILED rates use (success + failed) as the denominator; OTHER (canceled or skipped) uses the total job count.
     */
    public CiJobAnalyticsStatisticsCgBuilder rate(Consumer<RateArgs> options) {
        return $_field("rate", new RateArgs(), options);
    }

    /**
     * Arguments of <code>count</code>. The required ones are always parameters of the method.
     */
    public static class CountArgs extends CgFieldBuilder<CountArgs> {

        public CountArgs $_addAllArgs() {
            $_arg("status");
            return this;
        }

        /**
         * Filter job count by status.
         */
        public CountArgs status() {
            return $_arg("status");
        }

        /**
         * Filter job count by status.
         */
        public CountArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }
    }

    /**
     * Arguments of <code>rate</code>. The required ones are always parameters of the method.
     */
    public static class RateArgs extends CgFieldBuilder<RateArgs> {

        public RateArgs $_addAllArgs() {
            $_arg("status");
            return this;
        }

        /**
         * Filter job rate by status. If not specified, returns 100.0 (representing all jobs).
         */
        public RateArgs status() {
            return $_arg("status");
        }

        /**
         * Filter job rate by status. If not specified, returns 100.0 (representing all jobs).
         */
        public RateArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }
    }
}
