package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo sync and verification state of a group wiki repository
 */
public class GroupWikiRepositoryRegistryCgBuilder extends CgTypeBuilder<GroupWikiRepositoryRegistryCgBuilder> {

    public GroupWikiRepositoryRegistryCgBuilder() {
        super("GroupWikiRepositoryRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupWikiRepositoryRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("groupWikiRepositoryId");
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
     * Indicate if the checksums of the GroupWikiRepositoryRegistry do not match on the primary and secondary.
     */
    public GroupWikiRepositoryRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the GroupWikiRepositoryRegistry do not match on the primary and secondary.
     */
    public GroupWikiRepositoryRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the GroupWikiRepositoryRegistry was created
     */
    public GroupWikiRepositoryRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the GroupWikiRepositoryRegistry was created
     */
    public GroupWikiRepositoryRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public GroupWikiRepositoryRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public GroupWikiRepositoryRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Group Wiki Repository.
     */
    public GroupWikiRepositoryRegistryCgBuilder groupWikiRepositoryId() {
        return $_field("groupWikiRepositoryId");
    }

    /**
     * ID of the Group Wiki Repository.
     */
    public GroupWikiRepositoryRegistryCgBuilder groupWikiRepositoryId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupWikiRepositoryId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the GroupWikiRepositoryRegistry is missing on primary.
     */
    public GroupWikiRepositoryRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the GroupWikiRepositoryRegistry is missing on primary.
     */
    public GroupWikiRepositoryRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the GroupWikiRepositoryRegistry's model record.
     */
    public GroupWikiRepositoryRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the GroupWikiRepositoryRegistry's model record.
     */
    public GroupWikiRepositoryRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the GroupWikiRepositoryRegistry is resynced
     */
    public GroupWikiRepositoryRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the GroupWikiRepositoryRegistry is resynced
     */
    public GroupWikiRepositoryRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the GroupWikiRepositoryRegistry in case of mismatch.
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the GroupWikiRepositoryRegistry in case of mismatch.
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the GroupWikiRepositoryRegistry is reverified
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the GroupWikiRepositoryRegistry is reverified
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of GroupWikiRepositoryRegistry started
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of GroupWikiRepositoryRegistry started
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the GroupWikiRepositoryRegistry
     */
    public GroupWikiRepositoryRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
