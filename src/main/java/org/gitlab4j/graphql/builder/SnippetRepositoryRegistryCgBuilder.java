package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo sync and verification state of a snippet repository
 */
public class SnippetRepositoryRegistryCgBuilder extends CgTypeBuilder<SnippetRepositoryRegistryCgBuilder> {

    public SnippetRepositoryRegistryCgBuilder() {
        super("SnippetRepositoryRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SnippetRepositoryRegistryCgBuilder $_addAllFields() {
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
        $_field("snippetRepositoryId");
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
     * Indicate if the checksums of the SnippetRepositoryRegistry do not match on the primary and secondary.
     */
    public SnippetRepositoryRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the SnippetRepositoryRegistry do not match on the primary and secondary.
     */
    public SnippetRepositoryRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the SnippetRepositoryRegistry was created
     */
    public SnippetRepositoryRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the SnippetRepositoryRegistry was created
     */
    public SnippetRepositoryRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public SnippetRepositoryRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public SnippetRepositoryRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the SnippetRepositoryRegistry is missing on primary.
     */
    public SnippetRepositoryRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the SnippetRepositoryRegistry is missing on primary.
     */
    public SnippetRepositoryRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the SnippetRepositoryRegistry's model record.
     */
    public SnippetRepositoryRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the SnippetRepositoryRegistry's model record.
     */
    public SnippetRepositoryRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the SnippetRepositoryRegistry is resynced
     */
    public SnippetRepositoryRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the SnippetRepositoryRegistry is resynced
     */
    public SnippetRepositoryRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Snippet Repository.
     */
    public SnippetRepositoryRegistryCgBuilder snippetRepositoryId() {
        return $_field("snippetRepositoryId");
    }

    /**
     * ID of the Snippet Repository.
     */
    public SnippetRepositoryRegistryCgBuilder snippetRepositoryId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snippetRepositoryId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the SnippetRepositoryRegistry in case of mismatch.
     */
    public SnippetRepositoryRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the SnippetRepositoryRegistry in case of mismatch.
     */
    public SnippetRepositoryRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the SnippetRepositoryRegistry is reverified
     */
    public SnippetRepositoryRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the SnippetRepositoryRegistry is reverified
     */
    public SnippetRepositoryRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of SnippetRepositoryRegistry started
     */
    public SnippetRepositoryRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of SnippetRepositoryRegistry started
     */
    public SnippetRepositoryRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the SnippetRepositoryRegistry
     */
    public SnippetRepositoryRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
