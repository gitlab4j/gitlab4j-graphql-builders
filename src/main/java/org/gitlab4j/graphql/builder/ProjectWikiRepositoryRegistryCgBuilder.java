package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Geo replication and verification state of a project_wiki_repository
 */
public class ProjectWikiRepositoryRegistryCgBuilder extends CgTypeBuilder<ProjectWikiRepositoryRegistryCgBuilder> {

    public ProjectWikiRepositoryRegistryCgBuilder() {
        super("ProjectWikiRepositoryRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectWikiRepositoryRegistryCgBuilder $_addAllFields() {
        $_field("checksumMismatch");
        $_field("createdAt");
        $_field("dataManagementDetailsPath");
        $_field("id");
        $_field("lastSyncFailure");
        $_field("lastSyncedAt");
        $_field("missingOnPrimary");
        $_field("modelRecordId");
        $_field("projectWikiRepositoryId");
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
     * Indicate if the checksums of the ProjectWikiRepositoryRegistry do not match on the primary and secondary.
     */
    public ProjectWikiRepositoryRegistryCgBuilder checksumMismatch() {
        return $_field("checksumMismatch");
    }

    /**
     * Indicate if the checksums of the ProjectWikiRepositoryRegistry do not match on the primary and secondary.
     */
    public ProjectWikiRepositoryRegistryCgBuilder checksumMismatch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksumMismatch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the ProjectWikiRepositoryRegistry was created
     */
    public ProjectWikiRepositoryRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the ProjectWikiRepositoryRegistry was created
     */
    public ProjectWikiRepositoryRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the data management view for this ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder dataManagementDetailsPath() {
        return $_field("dataManagementDetailsPath");
    }

    /**
     * Path to the data management view for this ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder dataManagementDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataManagementDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public ProjectWikiRepositoryRegistryCgBuilder forceToRedownload() {
        return $_field("forceToRedownload");
    }

    /**
     * Indicate if a forced redownload is to be performed. Deprecated in GitLab 17.10: Removed from registry tables in the database in favor of the newer reusable framework.
     *
     * @deprecated Removed from registry tables in the database in favor of the newer reusable framework. Deprecated in GitLab 17.10.
     */
    @Deprecated
    public ProjectWikiRepositoryRegistryCgBuilder forceToRedownload(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceToRedownload", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during sync of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder lastSyncFailure() {
        return $_field("lastSyncFailure");
    }

    /**
     * Error message during sync of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder lastSyncFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful sync of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder lastSyncedAt() {
        return $_field("lastSyncedAt");
    }

    /**
     * Timestamp of the most recent successful sync of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder lastSyncedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSyncedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicate if the ProjectWikiRepositoryRegistry is missing on primary.
     */
    public ProjectWikiRepositoryRegistryCgBuilder missingOnPrimary() {
        return $_field("missingOnPrimary");
    }

    /**
     * Indicate if the ProjectWikiRepositoryRegistry is missing on primary.
     */
    public ProjectWikiRepositoryRegistryCgBuilder missingOnPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("missingOnPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the ProjectWikiRepositoryRegistry's model record.
     */
    public ProjectWikiRepositoryRegistryCgBuilder modelRecordId() {
        return $_field("modelRecordId");
    }

    /**
     * ID of the ProjectWikiRepositoryRegistry's model record.
     */
    public ProjectWikiRepositoryRegistryCgBuilder modelRecordId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelRecordId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Project Wiki Repository.
     */
    public ProjectWikiRepositoryRegistryCgBuilder projectWikiRepositoryId() {
        return $_field("projectWikiRepositoryId");
    }

    /**
     * ID of the Project Wiki Repository.
     */
    public ProjectWikiRepositoryRegistryCgBuilder projectWikiRepositoryId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectWikiRepositoryId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the ProjectWikiRepositoryRegistry is resynced
     */
    public ProjectWikiRepositoryRegistryCgBuilder retryAt() {
        return $_field("retryAt");
    }

    /**
     * Timestamp after which the ProjectWikiRepositoryRegistry is resynced
     */
    public ProjectWikiRepositoryRegistryCgBuilder retryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed sync attempts of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder retryCount() {
        return $_field("retryCount");
    }

    /**
     * Number of consecutive failed sync attempts of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder retryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sync state of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder state() {
        return $_field("state");
    }

    /**
     * Sync state of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The local checksum of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationChecksum() {
        return $_field("verificationChecksum");
    }

    /**
     * The local checksum of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationChecksum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The expected checksum of the ProjectWikiRepositoryRegistry in case of mismatch.
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationChecksumMismatched() {
        return $_field("verificationChecksumMismatched");
    }

    /**
     * The expected checksum of the ProjectWikiRepositoryRegistry in case of mismatch.
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationChecksumMismatched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationChecksumMismatched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message during verification of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationFailure() {
        return $_field("verificationFailure");
    }

    /**
     * Error message during verification of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp after which the ProjectWikiRepositoryRegistry is reverified
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationRetryAt() {
        return $_field("verificationRetryAt");
    }

    /**
     * Timestamp after which the ProjectWikiRepositoryRegistry is reverified
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationRetryAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed verification attempts of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationRetryCount() {
        return $_field("verificationRetryCount");
    }

    /**
     * Number of consecutive failed verification attempts of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationRetryCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationRetryCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the verification of ProjectWikiRepositoryRegistry started
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationStartedAt() {
        return $_field("verificationStartedAt");
    }

    /**
     * Timestamp when the verification of ProjectWikiRepositoryRegistry started
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification state of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationState() {
        return $_field("verificationState");
    }

    /**
     * Verification state of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verificationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent successful verification of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verifiedAt() {
        return $_field("verifiedAt");
    }

    /**
     * Timestamp of the most recent successful verification of the ProjectWikiRepositoryRegistry
     */
    public ProjectWikiRepositoryRegistryCgBuilder verifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
