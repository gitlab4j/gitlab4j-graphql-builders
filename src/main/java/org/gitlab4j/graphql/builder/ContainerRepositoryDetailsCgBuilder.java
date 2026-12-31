package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Details of a container repository
 */
public class ContainerRepositoryDetailsCgBuilder extends CgTypeBuilder<ContainerRepositoryDetailsCgBuilder> {

    public ContainerRepositoryDetailsCgBuilder() {
        super("ContainerRepositoryDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryDetailsCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("expirationPolicyCleanupStatus");
        $_field("expirationPolicyStartedAt");
        $_field("id");
        $_field("lastCleanupDeletedTagsCount");
        $_field("lastPublishedAt");
        $_field("location");
        $_field("name");
        $_field("path");
        $_field("protectionRuleExists");
        $_field("size");
        $_field("status");
        $_field("tagsCount");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp when the container repository was created.
     */
    public ContainerRepositoryDetailsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the container repository was created.
     */
    public ContainerRepositoryDetailsCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags cleanup status for the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder expirationPolicyCleanupStatus() {
        return $_field("expirationPolicyCleanupStatus");
    }

    /**
     * Tags cleanup status for the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder expirationPolicyCleanupStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expirationPolicyCleanupStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the cleanup done by the expiration policy was started on the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder expirationPolicyStartedAt() {
        return $_field("expirationPolicyStartedAt");
    }

    /**
     * Timestamp when the cleanup done by the expiration policy was started on the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder expirationPolicyStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expirationPolicyStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of deleted tags from the last cleanup.
     */
    public ContainerRepositoryDetailsCgBuilder lastCleanupDeletedTagsCount() {
        return $_field("lastCleanupDeletedTagsCount");
    }

    /**
     * Number of deleted tags from the last cleanup.
     */
    public ContainerRepositoryDetailsCgBuilder lastCleanupDeletedTagsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastCleanupDeletedTagsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when a repository tag was last created or updated. Only present for repositories that had tags created or updated after GitLab 16.11.
     */
    public ContainerRepositoryDetailsCgBuilder lastPublishedAt() {
        return $_field("lastPublishedAt");
    }

    /**
     * Timestamp when a repository tag was last created or updated. Only present for repositories that had tags created or updated after GitLab 16.11.
     */
    public ContainerRepositoryDetailsCgBuilder lastPublishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastPublishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder location() {
        return $_field("location");
    }

    /**
     * URL of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * An image manifest from the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder manifest() {
        return $_field("manifest");
    }

    /**
     * An image manifest from the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder manifest(Consumer<ManifestArgs> options) {
        return $_field("manifest", new ManifestArgs(), options);
    }

    /**
     * Migration state of the container repository. Deprecated in GitLab 17.0: Returns an empty string. This was used for the migration of GitLab.com, which is now complete. Not used by Self-managed instances.
     *
     * @deprecated Returns an empty string. This was used for the migration of GitLab.com, which is now complete. Not used by Self-managed instances. Deprecated in GitLab 17.0.
     */
    @Deprecated
    public ContainerRepositoryDetailsCgBuilder migrationState() {
        return $_field("migrationState");
    }

    /**
     * Migration state of the container repository. Deprecated in GitLab 17.0: Returns an empty string. This was used for the migration of GitLab.com, which is now complete. Not used by Self-managed instances.
     *
     * @deprecated Returns an empty string. This was used for the migration of GitLab.com, which is now complete. Not used by Self-managed instances. Deprecated in GitLab 17.0.
     */
    @Deprecated
    public ContainerRepositoryDetailsCgBuilder migrationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("migrationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the container registry.
     */
    public ContainerRepositoryDetailsCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the container registry.
     */
    public ContainerRepositoryDetailsCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the container registry.
     */
    public ContainerRepositoryDetailsCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the container registry.
     */
    public ContainerRepositoryDetailsCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether any matching container protection rule exists for the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder protectionRuleExists() {
        return $_field("protectionRuleExists");
    }

    /**
     * Whether any matching container protection rule exists for the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder protectionRuleExists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protectionRuleExists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deduplicated size of the image repository in bytes. This is only available on GitLab.com for repositories created after `2021-11-04`.
     */
    public ContainerRepositoryDetailsCgBuilder size() {
        return $_field("size");
    }

    /**
     * Deduplicated size of the image repository in bytes. This is only available on GitLab.com for repositories created after `2021-11-04`.
     */
    public ContainerRepositoryDetailsCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details for a specific tag in the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder tagDetails(Consumer<ContainerRepositoryTagDetailsCgBuilder> selection) {
        return $_field("tagDetails", new ContainerRepositoryTagDetailsCgBuilder(), selection);
    }

    /**
     * Details for a specific tag in the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder tagDetails(ContainerRepositoryTagDetailsCgBuilder selection) {
        return $_field("tagDetails", selection);
    }

    /**
     * Details for a specific tag in the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder tagDetails(Consumer<ContainerRepositoryTagDetailsCgBuilder> selection, Consumer<TagDetailsArgs> options) {
        return $_field("tagDetails", new ContainerRepositoryTagDetailsCgBuilder(), selection, new TagDetailsArgs(), options);
    }

    /**
     * Details for a specific tag in the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder tagDetails(ContainerRepositoryTagDetailsCgBuilder selection, Consumer<TagDetailsArgs> options) {
        return $_field("tagDetails", selection, new TagDetailsArgs(), options);
    }

    /**
     * Tags of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder tags(Consumer<ContainerRepositoryTagConnectionCgBuilder> selection) {
        return $_field("tags", new ContainerRepositoryTagConnectionCgBuilder(), selection);
    }

    /**
     * Tags of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder tags(ContainerRepositoryTagConnectionCgBuilder selection) {
        return $_field("tags", selection);
    }

    /**
     * Tags of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder tags(Consumer<ContainerRepositoryTagConnectionCgBuilder> selection, Consumer<TagsArgs> options) {
        return $_field("tags", new ContainerRepositoryTagConnectionCgBuilder(), selection, new TagsArgs(), options);
    }

    /**
     * Tags of the container repository.
     */
    public ContainerRepositoryDetailsCgBuilder tags(ContainerRepositoryTagConnectionCgBuilder selection, Consumer<TagsArgs> options) {
        return $_field("tags", selection, new TagsArgs(), options);
    }

    /**
     * Number of tags associated with the image.
     */
    public ContainerRepositoryDetailsCgBuilder tagsCount() {
        return $_field("tagsCount");
    }

    /**
     * Number of tags associated with the image.
     */
    public ContainerRepositoryDetailsCgBuilder tagsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the container repository was updated.
     */
    public ContainerRepositoryDetailsCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the container repository was updated.
     */
    public ContainerRepositoryDetailsCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryDetailsCgBuilder userPermissions(Consumer<ContainerRepositoryPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ContainerRepositoryPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryDetailsCgBuilder userPermissions(ContainerRepositoryPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryDetailsCgBuilder userPermissions(Consumer<ContainerRepositoryPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ContainerRepositoryPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryDetailsCgBuilder userPermissions(ContainerRepositoryPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>manifest</code>. The required ones are always parameters of the method.
     */
    public static class ManifestArgs extends CgFieldBuilder<ManifestArgs> {

        public ManifestArgs $_addAllArgs() {
            $_arg("reference");
            return this;
        }

        /**
         * Tag name or digest of the manifest.
         */
        public ManifestArgs reference() {
            return $_arg("reference");
        }

        /**
         * Tag name or digest of the manifest.
         */
        public ManifestArgs reference(Consumer<CgArgBuilder> options) {
            return $_arg("reference", options);
        }
    }

    /**
     * Arguments of <code>tagDetails</code>. The required ones are always parameters of the method.
     */
    public static class TagDetailsArgs extends CgFieldBuilder<TagDetailsArgs> {

        public TagDetailsArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        /**
         * Name of the tag.
         */
        public TagDetailsArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the tag.
         */
        public TagDetailsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>tags</code>. The required ones are always parameters of the method.
     */
    public static class TagsArgs extends CgFieldBuilder<TagsArgs> {

        public TagsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("name");
            $_arg("referrers");
            $_arg("referrerType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort tags by these criteria.
         */
        public TagsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort tags by these criteria.
         */
        public TagsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Search by tag name.
         */
        public TagsArgs name() {
            return $_arg("name");
        }

        /**
         * Search by tag name.
         */
        public TagsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Include tag referrers.
         */
        public TagsArgs referrers() {
            return $_arg("referrers");
        }

        /**
         * Include tag referrers.
         */
        public TagsArgs referrers(Consumer<CgArgBuilder> options) {
            return $_arg("referrers", options);
        }

        /**
         * Comma-separated list of artifact types used to filter referrers. Applies only when `referrers` is set to `true`.
         */
        public TagsArgs referrerType() {
            return $_arg("referrerType");
        }

        /**
         * Comma-separated list of artifact types used to filter referrers. Applies only when `referrers` is set to `true`.
         */
        public TagsArgs referrerType(Consumer<CgArgBuilder> options) {
            return $_arg("referrerType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TagsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TagsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TagsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TagsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TagsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TagsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TagsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TagsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
