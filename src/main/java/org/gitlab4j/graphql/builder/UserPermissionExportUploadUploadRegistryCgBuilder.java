package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a `user_permission_export_upload_upload`.
 */
public class UserPermissionExportUploadUploadRegistryCgBuilder extends CgTypeBuilder<UserPermissionExportUploadUploadRegistryCgBuilder> {

    public UserPermissionExportUploadUploadRegistryCgBuilder() {
        super("UserPermissionExportUploadUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder $_addAllFields() {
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
        $_field("userPermissionExportUploadUploadId");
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
     * Indicate if the checksums of the UserPermissionExportUploadUploadRegistry do not match on the primary and secondary.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the UserPermissionExportUploadUploadRegistry do not match on the primary and secondary.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the UserPermissionExportUploadUploadRegistry was created
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the UserPermissionExportUploadUploadRegistry was created
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public UserPermissionExportUploadUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public UserPermissionExportUploadUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the UserPermissionExportUploadUploadRegistry is missing on primary.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the UserPermissionExportUploadUploadRegistry is missing on primary.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the UserPermissionExportUploadUploadRegistry's model record.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the UserPermissionExportUploadUploadRegistry's model record.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the UserPermissionExportUploadUploadRegistry is resynced
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the UserPermissionExportUploadUploadRegistry is resynced
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the User Permission Export File Upload.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder userPermissionExportUploadUploadId() {
        return $_field("userPermissionExportUploadUploadId");
    }

    /**
     * ID of the User Permission Export File Upload.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder userPermissionExportUploadUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissionExportUploadUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the UserPermissionExportUploadUploadRegistry in case of mismatch.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the UserPermissionExportUploadUploadRegistry in case of mismatch.
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the UserPermissionExportUploadUploadRegistry is reverified
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the UserPermissionExportUploadUploadRegistry is reverified
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of UserPermissionExportUploadUploadRegistry started
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of UserPermissionExportUploadUploadRegistry started
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the UserPermissionExportUploadUploadRegistry
     */
    public UserPermissionExportUploadUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
