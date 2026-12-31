package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo sync and verification state of a terraform state version
 */
public class TerraformStateVersionRegistryCgBuilder extends CgTypeBuilder<TerraformStateVersionRegistryCgBuilder> {

    public TerraformStateVersionRegistryCgBuilder() {
        super("TerraformStateVersionRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformStateVersionRegistryCgBuilder $_addAllFields() {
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
        $_field("terraformStateVersionId");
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
     * Indicate if the checksums of the TerraformStateVersionRegistry do not match on the primary and secondary.
     */
    public TerraformStateVersionRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the TerraformStateVersionRegistry do not match on the primary and secondary.
     */
    public TerraformStateVersionRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the TerraformStateVersionRegistry was created
     */
    public TerraformStateVersionRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the TerraformStateVersionRegistry was created
     */
    public TerraformStateVersionRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public TerraformStateVersionRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public TerraformStateVersionRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the TerraformStateVersionRegistry is missing on primary.
     */
    public TerraformStateVersionRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the TerraformStateVersionRegistry is missing on primary.
     */
    public TerraformStateVersionRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the TerraformStateVersionRegistry's model record.
     */
    public TerraformStateVersionRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the TerraformStateVersionRegistry's model record.
     */
    public TerraformStateVersionRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the TerraformStateVersionRegistry is resynced
     */
    public TerraformStateVersionRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the TerraformStateVersionRegistry is resynced
     */
    public TerraformStateVersionRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the terraform state version.
     */
    public TerraformStateVersionRegistryCgBuilder terraformStateVersionId() {
        return $_field("terraformStateVersionId");
    }

    /**
     * ID of the terraform state version.
     */
    public TerraformStateVersionRegistryCgBuilder terraformStateVersionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("terraformStateVersionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the TerraformStateVersionRegistry in case of mismatch.
     */
    public TerraformStateVersionRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the TerraformStateVersionRegistry in case of mismatch.
     */
    public TerraformStateVersionRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the TerraformStateVersionRegistry is reverified
     */
    public TerraformStateVersionRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the TerraformStateVersionRegistry is reverified
     */
    public TerraformStateVersionRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of TerraformStateVersionRegistry started
     */
    public TerraformStateVersionRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of TerraformStateVersionRegistry started
     */
    public TerraformStateVersionRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the TerraformStateVersionRegistry
     */
    public TerraformStateVersionRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
