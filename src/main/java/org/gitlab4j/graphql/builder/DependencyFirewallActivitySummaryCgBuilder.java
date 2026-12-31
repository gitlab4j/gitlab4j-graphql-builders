package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregate dependency firewall enforcement activity totals for a group or project.
 */
public class DependencyFirewallActivitySummaryCgBuilder extends CgTypeBuilder<DependencyFirewallActivitySummaryCgBuilder> {

    public DependencyFirewallActivitySummaryCgBuilder() {
        super("DependencyFirewallActivitySummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyFirewallActivitySummaryCgBuilder $_addAllFields() {
        $_field("activeRules");
        $_field("allowed");
        $_field("blocked");
        $_field("blockingRules");
        $_field("totalTriggers");
        $_field("warned");
        $_field("warningRules");
        return this;
    }

    /**
     * Number of active (enabled) dependency firewall rules.
     */
    public DependencyFirewallActivitySummaryCgBuilder activeRules() {
        return $_field("activeRules");
    }

    /**
     * Number of active (enabled) dependency firewall rules.
     */
    public DependencyFirewallActivitySummaryCgBuilder activeRules(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activeRules", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total allowed (pass-through) enforcement events in the window.
     */
    public DependencyFirewallActivitySummaryCgBuilder allowed() {
        return $_field("allowed");
    }

    /**
     * Total allowed (pass-through) enforcement events in the window.
     */
    public DependencyFirewallActivitySummaryCgBuilder allowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total blocked enforcement events in the window.
     */
    public DependencyFirewallActivitySummaryCgBuilder blocked() {
        return $_field("blocked");
    }

    /**
     * Total blocked enforcement events in the window.
     */
    public DependencyFirewallActivitySummaryCgBuilder blocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of active rules in enforce (blocking) mode.
     */
    public DependencyFirewallActivitySummaryCgBuilder blockingRules() {
        return $_field("blockingRules");
    }

    /**
     * Number of active rules in enforce (blocking) mode.
     */
    public DependencyFirewallActivitySummaryCgBuilder blockingRules(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockingRules", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of distinct package versions blocked by license rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder licenseRisksPrevented() {
        return $_field("licenseRisksPrevented");
    }

    /**
     * Number of distinct package versions blocked by license rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder licenseRisksPrevented(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenseRisksPrevented", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of distinct package versions warned but never blocked by license rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder licenseRisksWarnedOnly() {
        return $_field("licenseRisksWarnedOnly");
    }

    /**
     * Number of distinct package versions warned but never blocked by license rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder licenseRisksWarnedOnly(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenseRisksWarnedOnly", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of distinct package versions blocked by malicious-package rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder maliciousPackagesPrevented() {
        return $_field("maliciousPackagesPrevented");
    }

    /**
     * Number of distinct package versions blocked by malicious-package rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder maliciousPackagesPrevented(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maliciousPackagesPrevented", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of distinct package versions warned but never blocked by malicious-package rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder maliciousPackagesWarnedOnly() {
        return $_field("maliciousPackagesWarnedOnly");
    }

    /**
     * Number of distinct package versions warned but never blocked by malicious-package rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder maliciousPackagesWarnedOnly(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maliciousPackagesWarnedOnly", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total enforcement events (blocked + warned + allowed) in the window.
     */
    public DependencyFirewallActivitySummaryCgBuilder totalTriggers() {
        return $_field("totalTriggers");
    }

    /**
     * Total enforcement events (blocked + warned + allowed) in the window.
     */
    public DependencyFirewallActivitySummaryCgBuilder totalTriggers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalTriggers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of distinct package versions blocked by vulnerability or risk-severity rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder vulnerabilitiesPrevented() {
        return $_field("vulnerabilitiesPrevented");
    }

    /**
     * Number of distinct package versions blocked by vulnerability or risk-severity rules. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder vulnerabilitiesPrevented(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilitiesPrevented", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Breakdown of prevented packages by their highest carried severity. Sums to the prevented total. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder vulnerabilitiesPreventedBySeverity(Consumer<DependencyFirewallSeverityCountCgBuilder> selection) {
        return $_field("vulnerabilitiesPreventedBySeverity", new DependencyFirewallSeverityCountCgBuilder(), selection);
    }

    /**
     * Breakdown of prevented packages by their highest carried severity. Sums to the prevented total. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder vulnerabilitiesPreventedBySeverity(DependencyFirewallSeverityCountCgBuilder selection) {
        return $_field("vulnerabilitiesPreventedBySeverity", selection);
    }

    /**
     * Breakdown of prevented packages by their highest carried severity. Sums to the prevented total. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder vulnerabilitiesPreventedBySeverity(Consumer<DependencyFirewallSeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilitiesPreventedBySeverity", new DependencyFirewallSeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Breakdown of prevented packages by their highest carried severity. Sums to the prevented total. Counts from `from` up to now; `to` does not apply. Null when not available, including for groups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyFirewallActivitySummaryCgBuilder vulnerabilitiesPreventedBySeverity(DependencyFirewallSeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilitiesPreventedBySeverity", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total warned enforcement events in the window.
     */
    public DependencyFirewallActivitySummaryCgBuilder warned() {
        return $_field("warned");
    }

    /**
     * Total warned enforcement events in the window.
     */
    public DependencyFirewallActivitySummaryCgBuilder warned(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warned", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of active rules in warn mode.
     */
    public DependencyFirewallActivitySummaryCgBuilder warningRules() {
        return $_field("warningRules");
    }

    /**
     * Number of active rules in warn mode.
     */
    public DependencyFirewallActivitySummaryCgBuilder warningRules(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warningRules", new CgFieldBuilder.WithoutArgs(), options);
    }
}
