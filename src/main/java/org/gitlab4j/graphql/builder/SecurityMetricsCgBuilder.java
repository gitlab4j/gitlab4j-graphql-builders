package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents security metrics
 */
public class SecurityMetricsCgBuilder extends CgTypeBuilder<SecurityMetricsCgBuilder> {

    public SecurityMetricsCgBuilder() {
        super("SecurityMetrics");
    }

    /**
     * Weekly mean time to remediation (MTTR) of vulnerabilities. Each week only counts vulnerabilities detected no earlier than 90 days before the week starts, so a week's MTTR is at most about 97 days. Returns `null` unless the `security_dashboard_mttr_chart` feature flag is enabled.<br>
     * This feature is currently under development and not yet available for general use. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityMetricsCgBuilder mttrOverTime(Consumer<MttrOverTimeBucketCgBuilder> selection) {
        return $_field("mttrOverTime", new MttrOverTimeBucketCgBuilder(), selection);
    }

    /**
     * Weekly mean time to remediation (MTTR) of vulnerabilities. Each week only counts vulnerabilities detected no earlier than 90 days before the week starts, so a week's MTTR is at most about 97 days. Returns `null` unless the `security_dashboard_mttr_chart` feature flag is enabled.<br>
     * This feature is currently under development and not yet available for general use. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityMetricsCgBuilder mttrOverTime(MttrOverTimeBucketCgBuilder selection) {
        return $_field("mttrOverTime", selection);
    }

    /**
     * Weekly mean time to remediation (MTTR) of vulnerabilities. Each week only counts vulnerabilities detected no earlier than 90 days before the week starts, so a week's MTTR is at most about 97 days. Returns `null` unless the `security_dashboard_mttr_chart` feature flag is enabled.<br>
     * This feature is currently under development and not yet available for general use. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityMetricsCgBuilder mttrOverTime(Consumer<MttrOverTimeBucketCgBuilder> selection, Consumer<MttrOverTimeArgs> options) {
        return $_field("mttrOverTime", new MttrOverTimeBucketCgBuilder(), selection, new MttrOverTimeArgs(), options);
    }

    /**
     * Weekly mean time to remediation (MTTR) of vulnerabilities. Each week only counts vulnerabilities detected no earlier than 90 days before the week starts, so a week's MTTR is at most about 97 days. Returns `null` unless the `security_dashboard_mttr_chart` feature flag is enabled.<br>
     * This feature is currently under development and not yet available for general use. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityMetricsCgBuilder mttrOverTime(MttrOverTimeBucketCgBuilder selection, Consumer<MttrOverTimeArgs> options) {
        return $_field("mttrOverTime", selection, new MttrOverTimeArgs(), options);
    }

    /**
     * Total risk score information.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.4: Status: Experiment.
     */
    public SecurityMetricsCgBuilder riskScore(Consumer<RiskScoreCgBuilder> selection) {
        return $_field("riskScore", new RiskScoreCgBuilder(), selection);
    }

    /**
     * Total risk score information.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.4: Status: Experiment.
     */
    public SecurityMetricsCgBuilder riskScore(RiskScoreCgBuilder selection) {
        return $_field("riskScore", selection);
    }

    /**
     * Total risk score information.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.4: Status: Experiment.
     */
    public SecurityMetricsCgBuilder riskScore(Consumer<RiskScoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("riskScore", new RiskScoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total risk score information.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.4: Status: Experiment.
     */
    public SecurityMetricsCgBuilder riskScore(RiskScoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("riskScore", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability age statistics based on predefined age bands.<br>
     * See [`VulnerabilitiesByAge`](#vulnerabilitiesbyage) for details.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.9: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilitiesByAge(Consumer<VulnerabilitiesByAgeCgBuilder> selection) {
        return $_field("vulnerabilitiesByAge", new VulnerabilitiesByAgeCgBuilder(), selection);
    }

    /**
     * Vulnerability age statistics based on predefined age bands.<br>
     * See [`VulnerabilitiesByAge`](#vulnerabilitiesbyage) for details.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.9: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilitiesByAge(VulnerabilitiesByAgeCgBuilder selection) {
        return $_field("vulnerabilitiesByAge", selection);
    }

    /**
     * Vulnerability age statistics based on predefined age bands.<br>
     * See [`VulnerabilitiesByAge`](#vulnerabilitiesbyage) for details.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.9: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilitiesByAge(Consumer<VulnerabilitiesByAgeCgBuilder> selection, Consumer<VulnerabilitiesByAgeArgs> options) {
        return $_field("vulnerabilitiesByAge", new VulnerabilitiesByAgeCgBuilder(), selection, new VulnerabilitiesByAgeArgs(), options);
    }

    /**
     * Vulnerability age statistics based on predefined age bands.<br>
     * See [`VulnerabilitiesByAge`](#vulnerabilitiesbyage) for details.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.9: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilitiesByAge(VulnerabilitiesByAgeCgBuilder selection, Consumer<VulnerabilitiesByAgeArgs> options) {
        return $_field("vulnerabilitiesByAge", selection, new VulnerabilitiesByAgeArgs(), options);
    }

    /**
     * Vulnerability identifier statistics with filtering.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.10: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilitiesByIdentifier(Consumer<VulnerabilitiesByIdentifierCgBuilder> selection) {
        return $_field("vulnerabilitiesByIdentifier", new VulnerabilitiesByIdentifierCgBuilder(), selection);
    }

    /**
     * Vulnerability identifier statistics with filtering.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.10: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilitiesByIdentifier(VulnerabilitiesByIdentifierCgBuilder selection) {
        return $_field("vulnerabilitiesByIdentifier", selection);
    }

    /**
     * Vulnerability identifier statistics with filtering.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.10: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilitiesByIdentifier(Consumer<VulnerabilitiesByIdentifierCgBuilder> selection, Consumer<VulnerabilitiesByIdentifierArgs> options) {
        return $_field("vulnerabilitiesByIdentifier", new VulnerabilitiesByIdentifierCgBuilder(), selection, new VulnerabilitiesByIdentifierArgs(), options);
    }

    /**
     * Vulnerability identifier statistics with filtering.<br>
     * This feature is currently under development and not yet available for general use Introduced in GitLab 18.10: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilitiesByIdentifier(VulnerabilitiesByIdentifierCgBuilder selection, Consumer<VulnerabilitiesByIdentifierArgs> options) {
        return $_field("vulnerabilitiesByIdentifier", selection, new VulnerabilitiesByIdentifierArgs(), options);
    }

    /**
     * Vulnerability metrics over time with filtering and grouping capabilities.<br>
     * This feature is currently under development and not yet available for general use
     */
    public SecurityMetricsCgBuilder vulnerabilitiesOverTime(Consumer<VulnerabilitiesOverTimeConnectionCgBuilder> selection) {
        return $_field("vulnerabilitiesOverTime", new VulnerabilitiesOverTimeConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability metrics over time with filtering and grouping capabilities.<br>
     * This feature is currently under development and not yet available for general use
     */
    public SecurityMetricsCgBuilder vulnerabilitiesOverTime(VulnerabilitiesOverTimeConnectionCgBuilder selection) {
        return $_field("vulnerabilitiesOverTime", selection);
    }

    /**
     * Vulnerability metrics over time with filtering and grouping capabilities.<br>
     * This feature is currently under development and not yet available for general use
     */
    public SecurityMetricsCgBuilder vulnerabilitiesOverTime(Consumer<VulnerabilitiesOverTimeConnectionCgBuilder> selection, Consumer<VulnerabilitiesOverTimeArgs> options) {
        return $_field("vulnerabilitiesOverTime", new VulnerabilitiesOverTimeConnectionCgBuilder(), selection, new VulnerabilitiesOverTimeArgs(), options);
    }

    /**
     * Vulnerability metrics over time with filtering and grouping capabilities.<br>
     * This feature is currently under development and not yet available for general use
     */
    public SecurityMetricsCgBuilder vulnerabilitiesOverTime(VulnerabilitiesOverTimeConnectionCgBuilder selection, Consumer<VulnerabilitiesOverTimeArgs> options) {
        return $_field("vulnerabilitiesOverTime", selection, new VulnerabilitiesOverTimeArgs(), options);
    }

    /**
     * Count of open vulnerabilities per severity level.<br>
     * This feature is currently under development and not yet available for general use
     */
    public SecurityMetricsCgBuilder vulnerabilitiesPerSeverity(Consumer<VulnerabilitiesPerSeverityCgBuilder> selection) {
        return $_field("vulnerabilitiesPerSeverity", new VulnerabilitiesPerSeverityCgBuilder(), selection);
    }

    /**
     * Count of open vulnerabilities per severity level.<br>
     * This feature is currently under development and not yet available for general use
     */
    public SecurityMetricsCgBuilder vulnerabilitiesPerSeverity(VulnerabilitiesPerSeverityCgBuilder selection) {
        return $_field("vulnerabilitiesPerSeverity", selection);
    }

    /**
     * Count of open vulnerabilities per severity level.<br>
     * This feature is currently under development and not yet available for general use
     */
    public SecurityMetricsCgBuilder vulnerabilitiesPerSeverity(Consumer<VulnerabilitiesPerSeverityCgBuilder> selection, Consumer<VulnerabilitiesPerSeverityArgs> options) {
        return $_field("vulnerabilitiesPerSeverity", new VulnerabilitiesPerSeverityCgBuilder(), selection, new VulnerabilitiesPerSeverityArgs(), options);
    }

    /**
     * Count of open vulnerabilities per severity level.<br>
     * This feature is currently under development and not yet available for general use
     */
    public SecurityMetricsCgBuilder vulnerabilitiesPerSeverity(VulnerabilitiesPerSeverityCgBuilder selection, Consumer<VulnerabilitiesPerSeverityArgs> options) {
        return $_field("vulnerabilitiesPerSeverity", selection, new VulnerabilitiesPerSeverityArgs(), options);
    }

    /**
     * Adoption funnel for AI-assisted vulnerability resolution.<br>
     * This feature is currently under development and not yet available for general use. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilityResolutionFunnel(Consumer<VulnerabilityResolutionFunnelCgBuilder> selection) {
        return $_field("vulnerabilityResolutionFunnel", new VulnerabilityResolutionFunnelCgBuilder(), selection);
    }

    /**
     * Adoption funnel for AI-assisted vulnerability resolution.<br>
     * This feature is currently under development and not yet available for general use. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilityResolutionFunnel(VulnerabilityResolutionFunnelCgBuilder selection) {
        return $_field("vulnerabilityResolutionFunnel", selection);
    }

    /**
     * Adoption funnel for AI-assisted vulnerability resolution.<br>
     * This feature is currently under development and not yet available for general use. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilityResolutionFunnel(Consumer<VulnerabilityResolutionFunnelCgBuilder> selection, Consumer<VulnerabilityResolutionFunnelArgs> options) {
        return $_field("vulnerabilityResolutionFunnel", new VulnerabilityResolutionFunnelCgBuilder(), selection, new VulnerabilityResolutionFunnelArgs(), options);
    }

    /**
     * Adoption funnel for AI-assisted vulnerability resolution.<br>
     * This feature is currently under development and not yet available for general use. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecurityMetricsCgBuilder vulnerabilityResolutionFunnel(VulnerabilityResolutionFunnelCgBuilder selection, Consumer<VulnerabilityResolutionFunnelArgs> options) {
        return $_field("vulnerabilityResolutionFunnel", selection, new VulnerabilityResolutionFunnelArgs(), options);
    }

    /**
     * Arguments of <code>mttrOverTime</code>. The required ones are always parameters of the method.
     */
    public static class MttrOverTimeArgs extends CgFieldBuilder<MttrOverTimeArgs> {

        public MttrOverTimeArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("severity");
            return this;
        }

        /**
         * Start date of the time range. Snapped back to the start of its week (Monday) so results align to full Monday to Sunday buckets.
         */
        public MttrOverTimeArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Start date of the time range. Snapped back to the start of its week (Monday) so results align to full Monday to Sunday buckets.
         */
        public MttrOverTimeArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * End date of the time range. Snapped forward to the end of its week (Sunday), capped at the current date. The most recent week may be partial. The range can span at most 12 weeks.
         */
        public MttrOverTimeArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * End date of the time range. Snapped forward to the end of its week (Sunday), capped at the current date. The most recent week may be partial. The range can span at most 12 weeks.
         */
        public MttrOverTimeArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public MttrOverTimeArgs severity() {
            return $_arg("severity");
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public MttrOverTimeArgs severity(Consumer<CgArgBuilder> options) {
            return $_arg("severity", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilitiesByAge</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitiesByAgeArgs extends CgFieldBuilder<VulnerabilitiesByAgeArgs> {

        public VulnerabilitiesByAgeArgs $_addAllArgs() {
            $_arg("severity");
            return this;
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitiesByAgeArgs severity() {
            return $_arg("severity");
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitiesByAgeArgs severity(Consumer<CgArgBuilder> options) {
            return $_arg("severity", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilitiesByIdentifier</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitiesByIdentifierArgs extends CgFieldBuilder<VulnerabilitiesByIdentifierArgs> {

        public VulnerabilitiesByIdentifierArgs $_addAllArgs() {
            $_arg("severity");
            return this;
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitiesByIdentifierArgs severity() {
            return $_arg("severity");
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitiesByIdentifierArgs severity(Consumer<CgArgBuilder> options) {
            return $_arg("severity", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilitiesOverTime</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitiesOverTimeArgs extends CgFieldBuilder<VulnerabilitiesOverTimeArgs> {

        public VulnerabilitiesOverTimeArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("severity");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Start date for the vulnerability metrics time range.
         */
        public VulnerabilitiesOverTimeArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Start date for the vulnerability metrics time range.
         */
        public VulnerabilitiesOverTimeArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * End date for the vulnerability metrics time range. The end date should be within 31 days from the start date.
         */
        public VulnerabilitiesOverTimeArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * End date for the vulnerability metrics time range. The end date should be within 31 days from the start date.
         */
        public VulnerabilitiesOverTimeArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitiesOverTimeArgs severity() {
            return $_arg("severity");
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitiesOverTimeArgs severity(Consumer<CgArgBuilder> options) {
            return $_arg("severity", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilitiesOverTimeArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilitiesOverTimeArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilitiesOverTimeArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilitiesOverTimeArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilitiesOverTimeArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilitiesOverTimeArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilitiesOverTimeArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilitiesOverTimeArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilitiesPerSeverity</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitiesPerSeverityArgs extends CgFieldBuilder<VulnerabilitiesPerSeverityArgs> {

        public VulnerabilitiesPerSeverityArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            return this;
        }

        /**
         * Start date for the vulnerability metrics time range. Optional. Introduced in GitLab 18.3: Status: Experiment.
         */
        public VulnerabilitiesPerSeverityArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Start date for the vulnerability metrics time range. Optional. Introduced in GitLab 18.3: Status: Experiment.
         */
        public VulnerabilitiesPerSeverityArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * End date for the vulnerability metrics time range. Optional. Introduced in GitLab 18.3: Status: Experiment.
         */
        public VulnerabilitiesPerSeverityArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * End date for the vulnerability metrics time range. Optional. Introduced in GitLab 18.3: Status: Experiment.
         */
        public VulnerabilitiesPerSeverityArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityResolutionFunnel</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityResolutionFunnelArgs extends CgFieldBuilder<VulnerabilityResolutionFunnelArgs> {

        public VulnerabilityResolutionFunnelArgs $_addAllArgs() {
            $_arg("endDate");
            $_arg("startDate");
            return this;
        }

        /**
         * End date of the detection window (inclusive).
         */
        public VulnerabilityResolutionFunnelArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * End date of the detection window (inclusive).
         */
        public VulnerabilityResolutionFunnelArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Start date of the detection window (inclusive).
         */
        public VulnerabilityResolutionFunnelArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Start date of the detection window (inclusive).
         */
        public VulnerabilityResolutionFunnelArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }
    }
}
