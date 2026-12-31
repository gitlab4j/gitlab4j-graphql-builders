package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a job_artifact.
 */
public class JobArtifactRegistryCgBuilder extends CgTypeBuilder<JobArtifactRegistryCgBuilder> {

    public JobArtifactRegistryCgBuilder() {
        super("JobArtifactRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JobArtifactRegistryCgBuilder $_addAllFields() {
        $_field("artifactId");
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("lastSyncFailure");
        $_field("lastSyncedAt");
        $_field("missingOnPrimary");
        $_field("modelRecordId");
        $_field("retryAt");
        $_field("retryCount");
        $_field("state");
        $_field("verificationChecksum");
        $_field("verificationChecksumMismatched");
        $_field("verificationFailure");
        $_field("verificationRetryAt");
        $_field("verificationRetryCount");
        $_field("verificationStartedAt");
        $_field("verificationState");
        $_field("verifiedAt");
        return this;
    }

    /**
     * ID of the Job Artifact.
     */
    public JobArtifactRegistryCgBuilder artifactId() {
        return $_field("artifactId");
    }

    /**
     * ID of the Job Artifact.
     */
    public JobArtifactRegistryCgBuilder artifactId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the checksums of the JobArtifactRegistry do not match on the primary and secondary.
     */
    public JobArtifactRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the JobArtifactRegistry do not match on the primary and secondary.
     */
    public JobArtifactRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the JobArtifactRegistry was created
     */
    public JobArtifactRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the JobArtifactRegistry was created
     */
    public JobArtifactRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public JobArtifactRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public JobArtifactRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the JobArtifactRegistry is missing on primary.
     */
    public JobArtifactRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the JobArtifactRegistry is missing on primary.
     */
    public JobArtifactRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the JobArtifactRegistry's model record.
     */
    public JobArtifactRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the JobArtifactRegistry's model record.
     */
    public JobArtifactRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the JobArtifactRegistry is resynced
     */
    public JobArtifactRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the JobArtifactRegistry is resynced
     */
    public JobArtifactRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the JobArtifactRegistry in case of mismatch.
     */
    public JobArtifactRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the JobArtifactRegistry in case of mismatch.
     */
    public JobArtifactRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the JobArtifactRegistry is reverified
     */
    public JobArtifactRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the JobArtifactRegistry is reverified
     */
    public JobArtifactRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of JobArtifactRegistry started
     */
    public JobArtifactRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of JobArtifactRegistry started
     */
    public JobArtifactRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the JobArtifactRegistry
     */
    public JobArtifactRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
