package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a alert_management_metric_image_upload
 */
public class AlertManagementMetricImageUploadRegistryCgBuilder extends CgTypeBuilder<AlertManagementMetricImageUploadRegistryCgBuilder> {

    public AlertManagementMetricImageUploadRegistryCgBuilder() {
        super("AlertManagementMetricImageUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder $_addAllFields() {
        $_field("alertManagementMetricImageUploadId");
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
     * ID of the Alert Management Metric Image Upload.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder alertManagementMetricImageUploadId() {
        return $_field("alertManagementMetricImageUploadId");
    }

    /**
     * ID of the Alert Management Metric Image Upload.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder alertManagementMetricImageUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("alertManagementMetricImageUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the checksums of the AlertManagementMetricImageUploadRegistry do not match on the primary and secondary.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the AlertManagementMetricImageUploadRegistry do not match on the primary and secondary.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the AlertManagementMetricImageUploadRegistry was created
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the AlertManagementMetricImageUploadRegistry was created
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public AlertManagementMetricImageUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public AlertManagementMetricImageUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the AlertManagementMetricImageUploadRegistry is missing on primary.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the AlertManagementMetricImageUploadRegistry is missing on primary.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the AlertManagementMetricImageUploadRegistry's model record.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the AlertManagementMetricImageUploadRegistry's model record.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the AlertManagementMetricImageUploadRegistry is resynced
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the AlertManagementMetricImageUploadRegistry is resynced
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the AlertManagementMetricImageUploadRegistry in case of mismatch.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the AlertManagementMetricImageUploadRegistry in case of mismatch.
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the AlertManagementMetricImageUploadRegistry is reverified
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the AlertManagementMetricImageUploadRegistry is reverified
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of AlertManagementMetricImageUploadRegistry started
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of AlertManagementMetricImageUploadRegistry started
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the AlertManagementMetricImageUploadRegistry
     */
    public AlertManagementMetricImageUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
