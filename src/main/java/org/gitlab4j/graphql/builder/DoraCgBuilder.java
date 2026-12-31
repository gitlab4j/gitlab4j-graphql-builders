package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * All information related to DORA metrics.
 */
public class DoraCgBuilder extends CgTypeBuilder<DoraCgBuilder> {

    public DoraCgBuilder() {
        super("Dora");
    }

    /**
     * DORA metrics for the current group or project.
     */
    public DoraCgBuilder metrics(Consumer<DoraMetricCgBuilder> selection) {
        return $_field("metrics", new DoraMetricCgBuilder(), selection);
    }

    /**
     * DORA metrics for the current group or project.
     */
    public DoraCgBuilder metrics(DoraMetricCgBuilder selection) {
        return $_field("metrics", selection);
    }

    /**
     * DORA metrics for the current group or project.
     */
    public DoraCgBuilder metrics(Consumer<DoraMetricCgBuilder> selection, Consumer<MetricsArgs> options) {
        return $_field("metrics", new DoraMetricCgBuilder(), selection, new MetricsArgs(), options);
    }

    /**
     * DORA metrics for the current group or project.
     */
    public DoraCgBuilder metrics(DoraMetricCgBuilder selection, Consumer<MetricsArgs> options) {
        return $_field("metrics", selection, new MetricsArgs(), options);
    }

    /**
     * Arguments of <code>metrics</code>. The required ones are always parameters of the method.
     */
    public static class MetricsArgs extends CgFieldBuilder<MetricsArgs> {

        public MetricsArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("interval");
            $_arg("environmentTiers");
            return this;
        }

        /**
         * Date range to start from. Default is 3 months ago.
         */
        public MetricsArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Date range to start from. Default is 3 months ago.
         */
        public MetricsArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * Date range to end at. Default is the current date.
         */
        public MetricsArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * Date range to end at. Default is the current date.
         */
        public MetricsArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * How the metric should be aggregated. Defaults to `DAILY`. In the case of `ALL`, the `date` field in the response will be `null`.
         */
        public MetricsArgs interval() {
            return $_arg("interval");
        }

        /**
         * How the metric should be aggregated. Defaults to `DAILY`. In the case of `ALL`, the `date` field in the response will be `null`.
         */
        public MetricsArgs interval(Consumer<CgArgBuilder> options) {
            return $_arg("interval", options);
        }

        /**
         * Deployment tiers of the environments to return. Defaults to `[PRODUCTION]`.
         */
        public MetricsArgs environmentTiers() {
            return $_arg("environmentTiers");
        }

        /**
         * Deployment tiers of the environments to return. Defaults to `[PRODUCTION]`.
         */
        public MetricsArgs environmentTiers(Consumer<CgArgBuilder> options) {
            return $_arg("environmentTiers", options);
        }
    }
}
