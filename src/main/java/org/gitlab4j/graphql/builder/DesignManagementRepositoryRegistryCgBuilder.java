package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a Design Management Repository
 */
public class DesignManagementRepositoryRegistryCgBuilder extends CgTypeBuilder<DesignManagementRepositoryRegistryCgBuilder> {

    public DesignManagementRepositoryRegistryCgBuilder() {
        super("DesignManagementRepositoryRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignManagementRepositoryRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("designManagementRepositoryId");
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
     * Indicate if the checksums of the DesignManagementRepositoryRegistry do not match on the primary and secondary.
     */
    public DesignManagementRepositoryRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the DesignManagementRepositoryRegistry do not match on the primary and secondary.
     */
    public DesignManagementRepositoryRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the DesignManagementRepositoryRegistry was created
     */
    public DesignManagementRepositoryRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the DesignManagementRepositoryRegistry was created
     */
    public DesignManagementRepositoryRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Design Management Repository.
     */
    public DesignManagementRepositoryRegistryCgBuilder designManagementRepositoryId() {
        return $_field("designManagementRepositoryId");
    }

    /**
     * ID of the Design Management Repository.
     */
    public DesignManagementRepositoryRegistryCgBuilder designManagementRepositoryId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designManagementRepositoryId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public DesignManagementRepositoryRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public DesignManagementRepositoryRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the DesignManagementRepositoryRegistry is missing on primary.
     */
    public DesignManagementRepositoryRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the DesignManagementRepositoryRegistry is missing on primary.
     */
    public DesignManagementRepositoryRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the DesignManagementRepositoryRegistry's model record.
     */
    public DesignManagementRepositoryRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the DesignManagementRepositoryRegistry's model record.
     */
    public DesignManagementRepositoryRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the DesignManagementRepositoryRegistry is resynced
     */
    public DesignManagementRepositoryRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the DesignManagementRepositoryRegistry is resynced
     */
    public DesignManagementRepositoryRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the DesignManagementRepositoryRegistry in case of mismatch.
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the DesignManagementRepositoryRegistry in case of mismatch.
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the DesignManagementRepositoryRegistry is reverified
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the DesignManagementRepositoryRegistry is reverified
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of DesignManagementRepositoryRegistry started
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of DesignManagementRepositoryRegistry started
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the DesignManagementRepositoryRegistry
     */
    public DesignManagementRepositoryRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
