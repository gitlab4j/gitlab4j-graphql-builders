package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of an `organization_detail_upload`
 */
public class OrganizationDetailUploadRegistryCgBuilder extends CgTypeBuilder<OrganizationDetailUploadRegistryCgBuilder> {

    public OrganizationDetailUploadRegistryCgBuilder() {
        super("OrganizationDetailUploadRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrganizationDetailUploadRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("lastSyncFailure");
        $_field("lastSyncedAt");
        $_field("missingOnPrimary");
        $_field("modelRecordId");
        $_field("organizationDetailUploadId");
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
     * Indicate if the checksums of the OrganizationDetailUploadRegistry do not match on the primary and secondary.
     */
    public OrganizationDetailUploadRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the OrganizationDetailUploadRegistry do not match on the primary and secondary.
     */
    public OrganizationDetailUploadRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the OrganizationDetailUploadRegistry was created
     */
    public OrganizationDetailUploadRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the OrganizationDetailUploadRegistry was created
     */
    public OrganizationDetailUploadRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public OrganizationDetailUploadRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public OrganizationDetailUploadRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the OrganizationDetailUploadRegistry is missing on primary.
     */
    public OrganizationDetailUploadRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the OrganizationDetailUploadRegistry is missing on primary.
     */
    public OrganizationDetailUploadRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the OrganizationDetailUploadRegistry's model record.
     */
    public OrganizationDetailUploadRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the OrganizationDetailUploadRegistry's model record.
     */
    public OrganizationDetailUploadRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Organization Detail Upload.
     */
    public OrganizationDetailUploadRegistryCgBuilder organizationDetailUploadId() {
        return $_field("organizationDetailUploadId");
    }

    /**
     * ID of the Organization Detail Upload.
     */
    public OrganizationDetailUploadRegistryCgBuilder organizationDetailUploadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organizationDetailUploadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the OrganizationDetailUploadRegistry is resynced
     */
    public OrganizationDetailUploadRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the OrganizationDetailUploadRegistry is resynced
     */
    public OrganizationDetailUploadRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the OrganizationDetailUploadRegistry in case of mismatch.
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the OrganizationDetailUploadRegistry in case of mismatch.
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the OrganizationDetailUploadRegistry is reverified
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the OrganizationDetailUploadRegistry is reverified
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of OrganizationDetailUploadRegistry started
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of OrganizationDetailUploadRegistry started
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the OrganizationDetailUploadRegistry
     */
    public OrganizationDetailUploadRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
