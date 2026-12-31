package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a packages_nuget_symbol
 */
public class PackagesNugetSymbolRegistryCgBuilder extends CgTypeBuilder<PackagesNugetSymbolRegistryCgBuilder> {

    public PackagesNugetSymbolRegistryCgBuilder() {
        super("PackagesNugetSymbolRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesNugetSymbolRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("lastSyncFailure");
        $_field("lastSyncedAt");
        $_field("missingOnPrimary");
        $_field("modelRecordId");
        $_field("packagesNugetSymbolId");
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
     * Indicate if the checksums of the PackagesNugetSymbolRegistry do not match on the primary and secondary.
     */
    public PackagesNugetSymbolRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the PackagesNugetSymbolRegistry do not match on the primary and secondary.
     */
    public PackagesNugetSymbolRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the PackagesNugetSymbolRegistry was created
     */
    public PackagesNugetSymbolRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the PackagesNugetSymbolRegistry was created
     */
    public PackagesNugetSymbolRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public PackagesNugetSymbolRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public PackagesNugetSymbolRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the PackagesNugetSymbolRegistry is missing on primary.
     */
    public PackagesNugetSymbolRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the PackagesNugetSymbolRegistry is missing on primary.
     */
    public PackagesNugetSymbolRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the PackagesNugetSymbolRegistry's model record.
     */
    public PackagesNugetSymbolRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the PackagesNugetSymbolRegistry's model record.
     */
    public PackagesNugetSymbolRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Packages::Nuget::Symbol.
     */
    public PackagesNugetSymbolRegistryCgBuilder packagesNugetSymbolId() {
        return $_field("packagesNugetSymbolId");
    }

    /**
     * ID of the Packages::Nuget::Symbol.
     */
    public PackagesNugetSymbolRegistryCgBuilder packagesNugetSymbolId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesNugetSymbolId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the PackagesNugetSymbolRegistry is resynced
     */
    public PackagesNugetSymbolRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the PackagesNugetSymbolRegistry is resynced
     */
    public PackagesNugetSymbolRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the PackagesNugetSymbolRegistry in case of mismatch.
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the PackagesNugetSymbolRegistry in case of mismatch.
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the PackagesNugetSymbolRegistry is reverified
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the PackagesNugetSymbolRegistry is reverified
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of PackagesNugetSymbolRegistry started
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of PackagesNugetSymbolRegistry started
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the PackagesNugetSymbolRegistry
     */
    public PackagesNugetSymbolRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
