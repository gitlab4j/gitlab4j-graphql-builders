package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a packages_helm_metadata_cache.
 */
public class PackagesHelmMetadataCacheRegistryCgBuilder extends CgTypeBuilder<PackagesHelmMetadataCacheRegistryCgBuilder> {

    public PackagesHelmMetadataCacheRegistryCgBuilder() {
        super("PackagesHelmMetadataCacheRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("lastSyncFailure");
        $_field("lastSyncedAt");
        $_field("missingOnPrimary");
        $_field("modelRecordId");
        $_field("packagesHelmMetadataCacheId");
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
     * Indicate if the checksums of the PackagesHelmMetadataCacheRegistry do not match on the primary and secondary.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the PackagesHelmMetadataCacheRegistry do not match on the primary and secondary.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the PackagesHelmMetadataCacheRegistry was created
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the PackagesHelmMetadataCacheRegistry was created
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public PackagesHelmMetadataCacheRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public PackagesHelmMetadataCacheRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the PackagesHelmMetadataCacheRegistry is missing on primary.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the PackagesHelmMetadataCacheRegistry is missing on primary.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the PackagesHelmMetadataCacheRegistry's model record.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the PackagesHelmMetadataCacheRegistry's model record.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Helm Metadata Cache.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder packagesHelmMetadataCacheId() {
        return $_field("packagesHelmMetadataCacheId");
    }

    /**
     * ID of the Helm Metadata Cache.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder packagesHelmMetadataCacheId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesHelmMetadataCacheId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the PackagesHelmMetadataCacheRegistry is resynced
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the PackagesHelmMetadataCacheRegistry is resynced
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the PackagesHelmMetadataCacheRegistry in case of mismatch.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the PackagesHelmMetadataCacheRegistry in case of mismatch.
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the PackagesHelmMetadataCacheRegistry is reverified
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the PackagesHelmMetadataCacheRegistry is reverified
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of PackagesHelmMetadataCacheRegistry started
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of PackagesHelmMetadataCacheRegistry started
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the PackagesHelmMetadataCacheRegistry
     */
    public PackagesHelmMetadataCacheRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
