package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Snapshot
 */
public class DevopsAdoptionSnapshotCgBuilder extends CgTypeBuilder<DevopsAdoptionSnapshotCgBuilder> {

    public DevopsAdoptionSnapshotCgBuilder() {
        super("DevopsAdoptionSnapshot");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DevopsAdoptionSnapshotCgBuilder $_addAllFields() {
        $_field("codeOwnersUsedCount");
        $_field("coverageFuzzingEnabledCount");
        $_field("dastEnabledCount");
        $_field("dependencyScanningEnabledCount");
        $_field("deploySucceeded");
        $_field("endTime");
        $_field("issueOpened");
        $_field("mergeRequestApproved");
        $_field("mergeRequestOpened");
        $_field("pipelineSucceeded");
        $_field("recordedAt");
        $_field("runnerConfigured");
        $_field("sastEnabledCount");
        $_field("startTime");
        $_field("totalProjectsCount");
        $_field("vulnerabilityManagementUsedCount");
        return this;
    }

    /**
     * Total number of projects with existing CODEOWNERS file.
     */
    public DevopsAdoptionSnapshotCgBuilder codeOwnersUsedCount() {
        return $_field("codeOwnersUsedCount");
    }

    /**
     * Total number of projects with existing CODEOWNERS file.
     */
    public DevopsAdoptionSnapshotCgBuilder codeOwnersUsedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeOwnersUsedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects with enabled coverage fuzzing.
     */
    public DevopsAdoptionSnapshotCgBuilder coverageFuzzingEnabledCount() {
        return $_field("coverageFuzzingEnabledCount");
    }

    /**
     * Total number of projects with enabled coverage fuzzing.
     */
    public DevopsAdoptionSnapshotCgBuilder coverageFuzzingEnabledCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coverageFuzzingEnabledCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects with enabled DAST.
     */
    public DevopsAdoptionSnapshotCgBuilder dastEnabledCount() {
        return $_field("dastEnabledCount");
    }

    /**
     * Total number of projects with enabled DAST.
     */
    public DevopsAdoptionSnapshotCgBuilder dastEnabledCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastEnabledCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects with enabled dependency scanning.
     */
    public DevopsAdoptionSnapshotCgBuilder dependencyScanningEnabledCount() {
        return $_field("dependencyScanningEnabledCount");
    }

    /**
     * Total number of projects with enabled dependency scanning.
     */
    public DevopsAdoptionSnapshotCgBuilder dependencyScanningEnabledCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyScanningEnabledCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * At least one deployment succeeded.
     */
    public DevopsAdoptionSnapshotCgBuilder deploySucceeded() {
        return $_field("deploySucceeded");
    }

    /**
     * At least one deployment succeeded.
     */
    public DevopsAdoptionSnapshotCgBuilder deploySucceeded(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deploySucceeded", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * End time for the snapshot where the data points were collected.
     */
    public DevopsAdoptionSnapshotCgBuilder endTime() {
        return $_field("endTime");
    }

    /**
     * End time for the snapshot where the data points were collected.
     */
    public DevopsAdoptionSnapshotCgBuilder endTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * At least one issue was opened.
     */
    public DevopsAdoptionSnapshotCgBuilder issueOpened() {
        return $_field("issueOpened");
    }

    /**
     * At least one issue was opened.
     */
    public DevopsAdoptionSnapshotCgBuilder issueOpened(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issueOpened", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * At least one merge request was approved.
     */
    public DevopsAdoptionSnapshotCgBuilder mergeRequestApproved() {
        return $_field("mergeRequestApproved");
    }

    /**
     * At least one merge request was approved.
     */
    public DevopsAdoptionSnapshotCgBuilder mergeRequestApproved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestApproved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * At least one merge request was opened.
     */
    public DevopsAdoptionSnapshotCgBuilder mergeRequestOpened() {
        return $_field("mergeRequestOpened");
    }

    /**
     * At least one merge request was opened.
     */
    public DevopsAdoptionSnapshotCgBuilder mergeRequestOpened(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestOpened", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * At least one pipeline succeeded.
     */
    public DevopsAdoptionSnapshotCgBuilder pipelineSucceeded() {
        return $_field("pipelineSucceeded");
    }

    /**
     * At least one pipeline succeeded.
     */
    public DevopsAdoptionSnapshotCgBuilder pipelineSucceeded(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineSucceeded", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the snapshot was recorded.
     */
    public DevopsAdoptionSnapshotCgBuilder recordedAt() {
        return $_field("recordedAt");
    }

    /**
     * Time the snapshot was recorded.
     */
    public DevopsAdoptionSnapshotCgBuilder recordedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recordedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * At least one runner was used.
     */
    public DevopsAdoptionSnapshotCgBuilder runnerConfigured() {
        return $_field("runnerConfigured");
    }

    /**
     * At least one runner was used.
     */
    public DevopsAdoptionSnapshotCgBuilder runnerConfigured(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runnerConfigured", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects with enabled SAST.
     */
    public DevopsAdoptionSnapshotCgBuilder sastEnabledCount() {
        return $_field("sastEnabledCount");
    }

    /**
     * Total number of projects with enabled SAST.
     */
    public DevopsAdoptionSnapshotCgBuilder sastEnabledCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sastEnabledCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start time for the snapshot where the data points were collected.
     */
    public DevopsAdoptionSnapshotCgBuilder startTime() {
        return $_field("startTime");
    }

    /**
     * Start time for the snapshot where the data points were collected.
     */
    public DevopsAdoptionSnapshotCgBuilder startTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects.
     */
    public DevopsAdoptionSnapshotCgBuilder totalProjectsCount() {
        return $_field("totalProjectsCount");
    }

    /**
     * Total number of projects.
     */
    public DevopsAdoptionSnapshotCgBuilder totalProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects with vulnerability management used at least once.
     */
    public DevopsAdoptionSnapshotCgBuilder vulnerabilityManagementUsedCount() {
        return $_field("vulnerabilityManagementUsedCount");
    }

    /**
     * Total number of projects with vulnerability management used at least once.
     */
    public DevopsAdoptionSnapshotCgBuilder vulnerabilityManagementUsedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityManagementUsedCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
