package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of an import/export archive upload.
 */
public class ImportExportUploadUploadRegistryCgBuilder extends CgTypeBuilder<ImportExportUploadUploadRegistryCgBuilder> {

    public ImportExportUploadUploadRegistryCgBuilder() {
        super("ImportExportUploadUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ImportExportUploadUploadRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("importExportUploadUploadId");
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
     * Indicate if the checksums of the ImportExportUploadUploadRegistry do not match on the primary and secondary.
     */
    public ImportExportUploadUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the ImportExportUploadUploadRegistry do not match on the primary and secondary.
     */
    public ImportExportUploadUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the ImportExportUploadUploadRegistry was created
     */
    public ImportExportUploadUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the ImportExportUploadUploadRegistry was created
     */
    public ImportExportUploadUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public ImportExportUploadUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public ImportExportUploadUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the import/export archive upload.
     */
    public ImportExportUploadUploadRegistryCgBuilder importExportUploadUploadId() {
        return $_field("importExportUploadUploadId");
    }

    /**
     * ID of the import/export archive upload.
     */
    public ImportExportUploadUploadRegistryCgBuilder importExportUploadUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importExportUploadUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the ImportExportUploadUploadRegistry is missing on primary.
     */
    public ImportExportUploadUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the ImportExportUploadUploadRegistry is missing on primary.
     */
    public ImportExportUploadUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the ImportExportUploadUploadRegistry's model record.
     */
    public ImportExportUploadUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the ImportExportUploadUploadRegistry's model record.
     */
    public ImportExportUploadUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the ImportExportUploadUploadRegistry is resynced
     */
    public ImportExportUploadUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the ImportExportUploadUploadRegistry is resynced
     */
    public ImportExportUploadUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the ImportExportUploadUploadRegistry in case of mismatch.
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the ImportExportUploadUploadRegistry in case of mismatch.
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the ImportExportUploadUploadRegistry is reverified
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the ImportExportUploadUploadRegistry is reverified
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of ImportExportUploadUploadRegistry started
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of ImportExportUploadUploadRegistry started
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the ImportExportUploadUploadRegistry
     */
    public ImportExportUploadUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
