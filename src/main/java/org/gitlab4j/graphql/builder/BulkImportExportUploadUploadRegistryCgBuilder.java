package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a `bulk_import_export_upload_upload`
 */
public class BulkImportExportUploadUploadRegistryCgBuilder extends CgTypeBuilder<BulkImportExportUploadUploadRegistryCgBuilder> {

    public BulkImportExportUploadUploadRegistryCgBuilder() {
        super("BulkImportExportUploadUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder $_addAllFields() {
        $_field("bulkImportExportUploadUploadId");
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
     * ID of the bulk import/export archive upload.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder bulkImportExportUploadUploadId() {
        return $_field("bulkImportExportUploadUploadId");
    }

    /**
     * ID of the bulk import/export archive upload.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder bulkImportExportUploadUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bulkImportExportUploadUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the checksums of the BulkImportExportUploadUploadRegistry do not match on the primary and secondary.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the BulkImportExportUploadUploadRegistry do not match on the primary and secondary.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the BulkImportExportUploadUploadRegistry was created
     */
    public BulkImportExportUploadUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the BulkImportExportUploadUploadRegistry was created
     */
    public BulkImportExportUploadUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public BulkImportExportUploadUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public BulkImportExportUploadUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the BulkImportExportUploadUploadRegistry is missing on primary.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the BulkImportExportUploadUploadRegistry is missing on primary.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the BulkImportExportUploadUploadRegistry's model record.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the BulkImportExportUploadUploadRegistry's model record.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the BulkImportExportUploadUploadRegistry is resynced
     */
    public BulkImportExportUploadUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the BulkImportExportUploadUploadRegistry is resynced
     */
    public BulkImportExportUploadUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the BulkImportExportUploadUploadRegistry in case of mismatch.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the BulkImportExportUploadUploadRegistry in case of mismatch.
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the BulkImportExportUploadUploadRegistry is reverified
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the BulkImportExportUploadUploadRegistry is reverified
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of BulkImportExportUploadUploadRegistry started
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of BulkImportExportUploadUploadRegistry started
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the BulkImportExportUploadUploadRegistry
     */
    public BulkImportExportUploadUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
