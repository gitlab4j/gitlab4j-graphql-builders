package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo sync and verification state of a Merge Request diff
 */
public class MergeRequestDiffRegistryCgBuilder extends CgTypeBuilder<MergeRequestDiffRegistryCgBuilder> {

    public MergeRequestDiffRegistryCgBuilder() {
        super("MergeRequestDiffRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestDiffRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("lastSyncFailure");
        $_field("lastSyncedAt");
        $_field("mergeRequestDiffId");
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
     * Indicate if the checksums of the MergeRequestDiffRegistry do not match on the primary and secondary.
     */
    public MergeRequestDiffRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the MergeRequestDiffRegistry do not match on the primary and secondary.
     */
    public MergeRequestDiffRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the MergeRequestDiffRegistry was created
     */
    public MergeRequestDiffRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the MergeRequestDiffRegistry was created
     */
    public MergeRequestDiffRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public MergeRequestDiffRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public MergeRequestDiffRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Merge Request diff.
     */
    public MergeRequestDiffRegistryCgBuilder mergeRequestDiffId() {
        return $_field("mergeRequestDiffId");
    }

    /**
     * ID of the Merge Request diff.
     */
    public MergeRequestDiffRegistryCgBuilder mergeRequestDiffId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestDiffId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the MergeRequestDiffRegistry is missing on primary.
     */
    public MergeRequestDiffRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the MergeRequestDiffRegistry is missing on primary.
     */
    public MergeRequestDiffRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the MergeRequestDiffRegistry's model record.
     */
    public MergeRequestDiffRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the MergeRequestDiffRegistry's model record.
     */
    public MergeRequestDiffRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the MergeRequestDiffRegistry is resynced
     */
    public MergeRequestDiffRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the MergeRequestDiffRegistry is resynced
     */
    public MergeRequestDiffRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the MergeRequestDiffRegistry in case of mismatch.
     */
    public MergeRequestDiffRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the MergeRequestDiffRegistry in case of mismatch.
     */
    public MergeRequestDiffRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the MergeRequestDiffRegistry is reverified
     */
    public MergeRequestDiffRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the MergeRequestDiffRegistry is reverified
     */
    public MergeRequestDiffRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of MergeRequestDiffRegistry started
     */
    public MergeRequestDiffRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of MergeRequestDiffRegistry started
     */
    public MergeRequestDiffRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the MergeRequestDiffRegistry
     */
    public MergeRequestDiffRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
