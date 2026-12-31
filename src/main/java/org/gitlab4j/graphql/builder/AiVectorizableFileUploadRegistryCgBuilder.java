package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of an `ai_vectorizable_file_upload`
 */
public class AiVectorizableFileUploadRegistryCgBuilder extends CgTypeBuilder<AiVectorizableFileUploadRegistryCgBuilder> {

    public AiVectorizableFileUploadRegistryCgBuilder() {
        super("AiVectorizableFileUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiVectorizableFileUploadRegistryCgBuilder $_addAllFields() {
        $_field("aiVectorizableFileUploadId");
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
     * ID of the AI Vectorizable File Upload.
     */
    public AiVectorizableFileUploadRegistryCgBuilder aiVectorizableFileUploadId() {
        return $_field("aiVectorizableFileUploadId");
    }

    /**
     * ID of the AI Vectorizable File Upload.
     */
    public AiVectorizableFileUploadRegistryCgBuilder aiVectorizableFileUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiVectorizableFileUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the checksums of the AiVectorizableFileUploadRegistry do not match on the primary and secondary.
     */
    public AiVectorizableFileUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the AiVectorizableFileUploadRegistry do not match on the primary and secondary.
     */
    public AiVectorizableFileUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the AiVectorizableFileUploadRegistry was created
     */
    public AiVectorizableFileUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the AiVectorizableFileUploadRegistry was created
     */
    public AiVectorizableFileUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public AiVectorizableFileUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public AiVectorizableFileUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the AiVectorizableFileUploadRegistry is missing on primary.
     */
    public AiVectorizableFileUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the AiVectorizableFileUploadRegistry is missing on primary.
     */
    public AiVectorizableFileUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the AiVectorizableFileUploadRegistry's model record.
     */
    public AiVectorizableFileUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the AiVectorizableFileUploadRegistry's model record.
     */
    public AiVectorizableFileUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the AiVectorizableFileUploadRegistry is resynced
     */
    public AiVectorizableFileUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the AiVectorizableFileUploadRegistry is resynced
     */
    public AiVectorizableFileUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the AiVectorizableFileUploadRegistry in case of mismatch.
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the AiVectorizableFileUploadRegistry in case of mismatch.
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the AiVectorizableFileUploadRegistry is reverified
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the AiVectorizableFileUploadRegistry is reverified
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of AiVectorizableFileUploadRegistry started
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of AiVectorizableFileUploadRegistry started
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the AiVectorizableFileUploadRegistry
     */
    public AiVectorizableFileUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
