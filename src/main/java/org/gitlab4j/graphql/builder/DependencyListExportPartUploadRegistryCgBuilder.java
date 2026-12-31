package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a `dependency_list_export_part_upload`
 */
public class DependencyListExportPartUploadRegistryCgBuilder extends CgTypeBuilder<DependencyListExportPartUploadRegistryCgBuilder> {

    public DependencyListExportPartUploadRegistryCgBuilder() {
        super("DependencyListExportPartUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyListExportPartUploadRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("dependencyListExportPartUploadId");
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
     * Indicate if the checksums of the DependencyListExportPartUploadRegistry do not match on the primary and secondary.
     */
    public DependencyListExportPartUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the DependencyListExportPartUploadRegistry do not match on the primary and secondary.
     */
    public DependencyListExportPartUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the DependencyListExportPartUploadRegistry was created
     */
    public DependencyListExportPartUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the DependencyListExportPartUploadRegistry was created
     */
    public DependencyListExportPartUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Dependency List Export Part Upload.
     */
    public DependencyListExportPartUploadRegistryCgBuilder dependencyListExportPartUploadId() {
        return $_field("dependencyListExportPartUploadId");
    }

    /**
     * ID of the Dependency List Export Part Upload.
     */
    public DependencyListExportPartUploadRegistryCgBuilder dependencyListExportPartUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyListExportPartUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public DependencyListExportPartUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public DependencyListExportPartUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the DependencyListExportPartUploadRegistry is missing on primary.
     */
    public DependencyListExportPartUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the DependencyListExportPartUploadRegistry is missing on primary.
     */
    public DependencyListExportPartUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the DependencyListExportPartUploadRegistry's model record.
     */
    public DependencyListExportPartUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the DependencyListExportPartUploadRegistry's model record.
     */
    public DependencyListExportPartUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the DependencyListExportPartUploadRegistry is resynced
     */
    public DependencyListExportPartUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the DependencyListExportPartUploadRegistry is resynced
     */
    public DependencyListExportPartUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the DependencyListExportPartUploadRegistry in case of mismatch.
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the DependencyListExportPartUploadRegistry in case of mismatch.
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the DependencyListExportPartUploadRegistry is reverified
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the DependencyListExportPartUploadRegistry is reverified
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of DependencyListExportPartUploadRegistry started
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of DependencyListExportPartUploadRegistry started
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the DependencyListExportPartUploadRegistry
     */
    public DependencyListExportPartUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
