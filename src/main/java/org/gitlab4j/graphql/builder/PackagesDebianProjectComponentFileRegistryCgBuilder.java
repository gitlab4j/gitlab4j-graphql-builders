package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a packages_debian_project_component_file
 */
public class PackagesDebianProjectComponentFileRegistryCgBuilder extends CgTypeBuilder<PackagesDebianProjectComponentFileRegistryCgBuilder> {

    public PackagesDebianProjectComponentFileRegistryCgBuilder() {
        super("PackagesDebianProjectComponentFileRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("lastSyncFailure");
        $_field("lastSyncedAt");
        $_field("missingOnPrimary");
        $_field("modelRecordId");
        $_field("packagesDebianProjectComponentFileId");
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
     * Indicate if the checksums of the PackagesDebianProjectComponentFileRegistry do not match on the primary and secondary.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the PackagesDebianProjectComponentFileRegistry do not match on the primary and secondary.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the PackagesDebianProjectComponentFileRegistry was created
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the PackagesDebianProjectComponentFileRegistry was created
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public PackagesDebianProjectComponentFileRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public PackagesDebianProjectComponentFileRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the PackagesDebianProjectComponentFileRegistry is missing on primary.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the PackagesDebianProjectComponentFileRegistry is missing on primary.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the PackagesDebianProjectComponentFileRegistry's model record.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the PackagesDebianProjectComponentFileRegistry's model record.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Packages::Debian::ProjectComponentFile.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder packagesDebianProjectComponentFileId() {
        return $_field("packagesDebianProjectComponentFileId");
    }

    /**
     * ID of the Packages::Debian::ProjectComponentFile.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder packagesDebianProjectComponentFileId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesDebianProjectComponentFileId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the PackagesDebianProjectComponentFileRegistry is resynced
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the PackagesDebianProjectComponentFileRegistry is resynced
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the PackagesDebianProjectComponentFileRegistry in case of mismatch.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the PackagesDebianProjectComponentFileRegistry in case of mismatch.
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the PackagesDebianProjectComponentFileRegistry is reverified
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the PackagesDebianProjectComponentFileRegistry is reverified
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of PackagesDebianProjectComponentFileRegistry started
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of PackagesDebianProjectComponentFileRegistry started
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the PackagesDebianProjectComponentFileRegistry
     */
    public PackagesDebianProjectComponentFileRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
