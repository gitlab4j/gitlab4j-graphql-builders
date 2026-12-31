package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a relation export file upload project_import_export_relation_export_upload_upload
 */
public class ProjectImportExportRelationExportUploadUploadRegistryCgBuilder extends CgTypeBuilder<ProjectImportExportRelationExportUploadUploadRegistryCgBuilder> {

    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder() {
        super("ProjectImportExportRelationExportUploadUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("lastSyncFailure");
        $_field("lastSyncedAt");
        $_field("missingOnPrimary");
        $_field("modelRecordId");
        $_field("projectImportExportRelationExportUploadUploadId");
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
     * Indicate if the checksums of the ProjectImportExportRelationExportUploadUploadRegistry do not match on the primary and secondary.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the ProjectImportExportRelationExportUploadUploadRegistry do not match on the primary and secondary.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the ProjectImportExportRelationExportUploadUploadRegistry was created
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the ProjectImportExportRelationExportUploadUploadRegistry was created
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the ProjectImportExportRelationExportUploadUploadRegistry is missing on primary.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the ProjectImportExportRelationExportUploadUploadRegistry is missing on primary.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the ProjectImportExportRelationExportUploadUploadRegistry's model record.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the ProjectImportExportRelationExportUploadUploadRegistry's model record.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Relation Export File Upload.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder projectImportExportRelationExportUploadUploadId() {
        return $_field("projectImportExportRelationExportUploadUploadId");
    }

    /**
     * ID of the Relation Export File Upload.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder projectImportExportRelationExportUploadUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectImportExportRelationExportUploadUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the ProjectImportExportRelationExportUploadUploadRegistry is resynced
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the ProjectImportExportRelationExportUploadUploadRegistry is resynced
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the ProjectImportExportRelationExportUploadUploadRegistry in case of mismatch.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the ProjectImportExportRelationExportUploadUploadRegistry in case of mismatch.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the ProjectImportExportRelationExportUploadUploadRegistry is reverified
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the ProjectImportExportRelationExportUploadUploadRegistry is reverified
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of ProjectImportExportRelationExportUploadUploadRegistry started
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of ProjectImportExportRelationExportUploadUploadRegistry started
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the ProjectImportExportRelationExportUploadUploadRegistry
     */
    public ProjectImportExportRelationExportUploadUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
