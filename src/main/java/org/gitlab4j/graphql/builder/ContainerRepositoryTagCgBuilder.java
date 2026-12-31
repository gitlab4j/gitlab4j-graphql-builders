package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A tag from a container repository
 */
public class ContainerRepositoryTagCgBuilder extends CgTypeBuilder<ContainerRepositoryTagCgBuilder> {

    public ContainerRepositoryTagCgBuilder() {
        super("ContainerRepositoryTag");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryTagCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("digest");
        $_field("location");
        $_field("mediaType");
        $_field("name");
        $_field("path");
        $_field("publishedAt");
        $_field("revision");
        $_field("shortRevision");
        $_field("totalSize");
        return this;
    }

    /**
     * Timestamp when the tag was created.
     */
    public ContainerRepositoryTagCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the tag was created.
     */
    public ContainerRepositoryTagCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digest of the tag.
     */
    public ContainerRepositoryTagCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Digest of the tag.
     */
    public ContainerRepositoryTagCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the tag.
     */
    public ContainerRepositoryTagCgBuilder location() {
        return $_field("location");
    }

    /**
     * URL of the tag.
     */
    public ContainerRepositoryTagCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Media type of the tag.
     */
    public ContainerRepositoryTagCgBuilder mediaType() {
        return $_field("mediaType");
    }

    /**
     * Media type of the tag.
     */
    public ContainerRepositoryTagCgBuilder mediaType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mediaType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the tag.
     */
    public ContainerRepositoryTagCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the tag.
     */
    public ContainerRepositoryTagCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the tag.
     */
    public ContainerRepositoryTagCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the tag.
     */
    public ContainerRepositoryTagCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to push and delete container image tags. If the value is `nil`, no minimum access level is enforced. Users with the Developer role or higher can push tags by default.
     */
    public ContainerRepositoryTagCgBuilder protection(Consumer<ContainerProtectionAccessLevelCgBuilder> selection) {
        return $_field("protection", new ContainerProtectionAccessLevelCgBuilder(), selection);
    }

    /**
     * Minimum GitLab access level required to push and delete container image tags. If the value is `nil`, no minimum access level is enforced. Users with the Developer role or higher can push tags by default.
     */
    public ContainerRepositoryTagCgBuilder protection(ContainerProtectionAccessLevelCgBuilder selection) {
        return $_field("protection", selection);
    }

    /**
     * Minimum GitLab access level required to push and delete container image tags. If the value is `nil`, no minimum access level is enforced. Users with the Developer role or higher can push tags by default.
     */
    public ContainerRepositoryTagCgBuilder protection(Consumer<ContainerProtectionAccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protection", new ContainerProtectionAccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum GitLab access level required to push and delete container image tags. If the value is `nil`, no minimum access level is enforced. Users with the Developer role or higher can push tags by default.
     */
    public ContainerRepositoryTagCgBuilder protection(ContainerProtectionAccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protection", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the tag was published.
     */
    public ContainerRepositoryTagCgBuilder publishedAt() {
        return $_field("publishedAt");
    }

    /**
     * Timestamp when the tag was published.
     */
    public ContainerRepositoryTagCgBuilder publishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Referrers for the tag.
     */
    public ContainerRepositoryTagCgBuilder referrers(Consumer<ContainerRepositoryReferrerCgBuilder> selection) {
        return $_field("referrers", new ContainerRepositoryReferrerCgBuilder(), selection);
    }

    /**
     * Referrers for the tag.
     */
    public ContainerRepositoryTagCgBuilder referrers(ContainerRepositoryReferrerCgBuilder selection) {
        return $_field("referrers", selection);
    }

    /**
     * Referrers for the tag.
     */
    public ContainerRepositoryTagCgBuilder referrers(Consumer<ContainerRepositoryReferrerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("referrers", new ContainerRepositoryReferrerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Referrers for the tag.
     */
    public ContainerRepositoryTagCgBuilder referrers(ContainerRepositoryReferrerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("referrers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Revision of the tag.
     */
    public ContainerRepositoryTagCgBuilder revision() {
        return $_field("revision");
    }

    /**
     * Revision of the tag.
     */
    public ContainerRepositoryTagCgBuilder revision(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revision", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Short revision of the tag.
     */
    public ContainerRepositoryTagCgBuilder shortRevision() {
        return $_field("shortRevision");
    }

    /**
     * Short revision of the tag.
     */
    public ContainerRepositoryTagCgBuilder shortRevision(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shortRevision", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the tag.
     */
    public ContainerRepositoryTagCgBuilder totalSize() {
        return $_field("totalSize");
    }

    /**
     * Size of the tag.
     */
    public ContainerRepositoryTagCgBuilder totalSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryTagCgBuilder userPermissions(Consumer<ContainerRepositoryTagPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ContainerRepositoryTagPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryTagCgBuilder userPermissions(ContainerRepositoryTagPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryTagCgBuilder userPermissions(Consumer<ContainerRepositoryTagPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ContainerRepositoryTagPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryTagCgBuilder userPermissions(ContainerRepositoryTagPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
