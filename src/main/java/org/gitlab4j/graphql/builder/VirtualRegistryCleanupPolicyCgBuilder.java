package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a virtual registry cleanup policy
 */
public class VirtualRegistryCleanupPolicyCgBuilder extends CgTypeBuilder<VirtualRegistryCleanupPolicyCgBuilder> {

    public VirtualRegistryCleanupPolicyCgBuilder() {
        super("VirtualRegistryCleanupPolicy");
    }

    /**
     * Frequency in days for running the cleanup policy. Valid values: 1, 7, 14, 30, 90. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder cadence() {
        return $_field("cadence");
    }

    /**
     * Frequency in days for running the cleanup policy. Valid values: 1, 7, 14, 30, 90. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder cadence(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cadence", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the cleanup policy was created. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the cleanup policy was created. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the cleanup policy is enabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether the cleanup policy is enabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message when the cleanup policy fails. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder failureMessage() {
        return $_field("failureMessage");
    }

    /**
     * Error message when the cleanup policy fails. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder failureMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failureMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of days to keep cached entries after their last download. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder keepNDaysAfterDownload() {
        return $_field("keepNDaysAfterDownload");
    }

    /**
     * Number of days to keep cached entries after their last download. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder keepNDaysAfterDownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keepNDaysAfterDownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last time that the virtual registry cleanup policy executed. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunAt() {
        return $_field("lastRunAt");
    }

    /**
     * Last time that the virtual registry cleanup policy executed. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of entries deleted during the last cleanup run. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunDeletedEntriesCount() {
        return $_field("lastRunDeletedEntriesCount");
    }

    /**
     * Number of entries deleted during the last cleanup run. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunDeletedEntriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastRunDeletedEntriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size in bytes of data deleted during the last cleanup run. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunDeletedSize() {
        return $_field("lastRunDeletedSize");
    }

    /**
     * Size in bytes of data deleted during the last cleanup run. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunDeletedSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastRunDeletedSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed metrics from the last cleanup run. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunDetailedMetrics(Consumer<CleanupPolicyLastRunDetailedMetricsCgBuilder> selection) {
        return $_field("lastRunDetailedMetrics", new CleanupPolicyLastRunDetailedMetricsCgBuilder(), selection);
    }

    /**
     * Detailed metrics from the last cleanup run. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunDetailedMetrics(CleanupPolicyLastRunDetailedMetricsCgBuilder selection) {
        return $_field("lastRunDetailedMetrics", selection);
    }

    /**
     * Detailed metrics from the last cleanup run. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunDetailedMetrics(Consumer<CleanupPolicyLastRunDetailedMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastRunDetailedMetrics", new CleanupPolicyLastRunDetailedMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed metrics from the last cleanup run. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder lastRunDetailedMetrics(CleanupPolicyLastRunDetailedMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastRunDetailedMetrics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Next time the virtual registry cleanup policy runs. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder nextRunAt() {
        return $_field("nextRunAt");
    }

    /**
     * Next time the virtual registry cleanup policy runs. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder nextRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Boolean to notify group owners on failed cleanup runs. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder notifyOnFailure() {
        return $_field("notifyOnFailure");
    }

    /**
     * Boolean to notify group owners on failed cleanup runs. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder notifyOnFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notifyOnFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Boolean to notify group owners on successful cleanup runs. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder notifyOnSuccess() {
        return $_field("notifyOnSuccess");
    }

    /**
     * Boolean to notify group owners on successful cleanup runs. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder notifyOnSuccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notifyOnSuccess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current execution status of the cleanup policy. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder status() {
        return $_field("status");
    }

    /**
     * Current execution status of the cleanup policy. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the cleanup policy was last updated. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the cleanup policy was last updated. Introduced in GitLab 18.7: Status: Experiment.
     */
    public VirtualRegistryCleanupPolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
