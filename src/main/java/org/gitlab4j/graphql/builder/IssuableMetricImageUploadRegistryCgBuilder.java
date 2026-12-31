package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a `issuable_metric_image_upload`
 */
public class IssuableMetricImageUploadRegistryCgBuilder extends CgTypeBuilder<IssuableMetricImageUploadRegistryCgBuilder> {

    public IssuableMetricImageUploadRegistryCgBuilder() {
        super("IssuableMetricImageUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IssuableMetricImageUploadRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("issuableMetricImageUploadId");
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
     * Indicate if the checksums of the IssuableMetricImageUploadRegistry do not match on the primary and secondary.
     */
    public IssuableMetricImageUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the IssuableMetricImageUploadRegistry do not match on the primary and secondary.
     */
    public IssuableMetricImageUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the IssuableMetricImageUploadRegistry was created
     */
    public IssuableMetricImageUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the IssuableMetricImageUploadRegistry was created
     */
    public IssuableMetricImageUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public IssuableMetricImageUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public IssuableMetricImageUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Issuable Metric Image Upload.
     */
    public IssuableMetricImageUploadRegistryCgBuilder issuableMetricImageUploadId() {
        return $_field("issuableMetricImageUploadId");
    }

    /**
     * ID of the Issuable Metric Image Upload.
     */
    public IssuableMetricImageUploadRegistryCgBuilder issuableMetricImageUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuableMetricImageUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the IssuableMetricImageUploadRegistry is missing on primary.
     */
    public IssuableMetricImageUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the IssuableMetricImageUploadRegistry is missing on primary.
     */
    public IssuableMetricImageUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the IssuableMetricImageUploadRegistry's model record.
     */
    public IssuableMetricImageUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the IssuableMetricImageUploadRegistry's model record.
     */
    public IssuableMetricImageUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the IssuableMetricImageUploadRegistry is resynced
     */
    public IssuableMetricImageUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the IssuableMetricImageUploadRegistry is resynced
     */
    public IssuableMetricImageUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the IssuableMetricImageUploadRegistry in case of mismatch.
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the IssuableMetricImageUploadRegistry in case of mismatch.
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the IssuableMetricImageUploadRegistry is reverified
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the IssuableMetricImageUploadRegistry is reverified
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of IssuableMetricImageUploadRegistry started
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of IssuableMetricImageUploadRegistry started
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the IssuableMetricImageUploadRegistry
     */
    public IssuableMetricImageUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
