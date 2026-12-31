package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a dependency_proxy_manifest
 */
public class DependencyProxyManifestRegistryCgBuilder extends CgTypeBuilder<DependencyProxyManifestRegistryCgBuilder> {

    public DependencyProxyManifestRegistryCgBuilder() {
        super("DependencyProxyManifestRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyProxyManifestRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("dependencyProxyManifestId");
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
     * Indicate if the checksums of the DependencyProxyManifestRegistry do not match on the primary and secondary.
     */
    public DependencyProxyManifestRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the DependencyProxyManifestRegistry do not match on the primary and secondary.
     */
    public DependencyProxyManifestRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the DependencyProxyManifestRegistry was created
     */
    public DependencyProxyManifestRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the DependencyProxyManifestRegistry was created
     */
    public DependencyProxyManifestRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Dependency Proxy Manifest.
     */
    public DependencyProxyManifestRegistryCgBuilder dependencyProxyManifestId() {
        return $_field("dependencyProxyManifestId");
    }

    /**
     * ID of the Dependency Proxy Manifest.
     */
    public DependencyProxyManifestRegistryCgBuilder dependencyProxyManifestId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyManifestId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public DependencyProxyManifestRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public DependencyProxyManifestRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the DependencyProxyManifestRegistry is missing on primary.
     */
    public DependencyProxyManifestRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the DependencyProxyManifestRegistry is missing on primary.
     */
    public DependencyProxyManifestRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the DependencyProxyManifestRegistry's model record.
     */
    public DependencyProxyManifestRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the DependencyProxyManifestRegistry's model record.
     */
    public DependencyProxyManifestRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the DependencyProxyManifestRegistry is resynced
     */
    public DependencyProxyManifestRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the DependencyProxyManifestRegistry is resynced
     */
    public DependencyProxyManifestRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the DependencyProxyManifestRegistry in case of mismatch.
     */
    public DependencyProxyManifestRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the DependencyProxyManifestRegistry in case of mismatch.
     */
    public DependencyProxyManifestRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the DependencyProxyManifestRegistry is reverified
     */
    public DependencyProxyManifestRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the DependencyProxyManifestRegistry is reverified
     */
    public DependencyProxyManifestRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of DependencyProxyManifestRegistry started
     */
    public DependencyProxyManifestRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of DependencyProxyManifestRegistry started
     */
    public DependencyProxyManifestRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the DependencyProxyManifestRegistry
     */
    public DependencyProxyManifestRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
