package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a package with pipelines in the package registry
 */
public class PackageCgBuilder extends CgTypeBuilder<PackageCgBuilder> {

    public PackageCgBuilder() {
        super("Package");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("name");
        $_field("packageType");
        $_field("protectionRuleExists");
        $_field("status");
        $_field("statusMessage");
        $_field("updatedAt");
        $_field("version");
        return this;
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageCgBuilder _links(Consumer<PackageLinksCgBuilder> selection) {
        return $_field("_links", new PackageLinksCgBuilder(), selection);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageCgBuilder _links(PackageLinksCgBuilder selection) {
        return $_field("_links", selection);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageCgBuilder _links(Consumer<PackageLinksCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", new PackageLinksCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageCgBuilder _links(PackageLinksCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of creation.
     */
    public PackageCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public PackageCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the package.
     */
    public PackageCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the package.
     */
    public PackageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package metadata.
     */
    public PackageCgBuilder metadata(Consumer<PackageMetadataCgBuilder> selection) {
        return $_field("metadata", new PackageMetadataCgBuilder(), selection);
    }

    /**
     * Package metadata.
     */
    public PackageCgBuilder metadata(PackageMetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Package metadata.
     */
    public PackageCgBuilder metadata(Consumer<PackageMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new PackageMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package metadata.
     */
    public PackageCgBuilder metadata(PackageMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the package.
     */
    public PackageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the package.
     */
    public PackageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package type.
     */
    public PackageCgBuilder packageType() {
        return $_field("packageType");
    }

    /**
     * Package type.
     */
    public PackageCgBuilder packageType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipelines that built the package. Max page size 20.
     */
    public PackageCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection);
    }

    /**
     * Pipelines that built the package. Max page size 20.
     */
    public PackageCgBuilder pipelines(PipelineConnectionCgBuilder selection) {
        return $_field("pipelines", selection);
    }

    /**
     * Pipelines that built the package. Max page size 20.
     */
    public PackageCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection, new PipelinesArgs(), options);
    }

    /**
     * Pipelines that built the package. Max page size 20.
     */
    public PackageCgBuilder pipelines(PipelineConnectionCgBuilder selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", selection, new PipelinesArgs(), options);
    }

    /**
     * Project where the package is stored.
     */
    public PackageCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project where the package is stored.
     */
    public PackageCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project where the package is stored.
     */
    public PackageCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project where the package is stored.
     */
    public PackageCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether any matching package protection rule exists for the package.
     */
    public PackageCgBuilder protectionRuleExists() {
        return $_field("protectionRuleExists");
    }

    /**
     * Whether any matching package protection rule exists for the package.
     */
    public PackageCgBuilder protectionRuleExists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protectionRuleExists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package status.
     */
    public PackageCgBuilder status() {
        return $_field("status");
    }

    /**
     * Package status.
     */
    public PackageCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status message.
     */
    public PackageCgBuilder statusMessage() {
        return $_field("statusMessage");
    }

    /**
     * Status message.
     */
    public PackageCgBuilder statusMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package tags.
     */
    public PackageCgBuilder tags(Consumer<PackageTagConnectionCgBuilder> selection) {
        return $_field("tags", new PackageTagConnectionCgBuilder(), selection);
    }

    /**
     * Package tags.
     */
    public PackageCgBuilder tags(PackageTagConnectionCgBuilder selection) {
        return $_field("tags", selection);
    }

    /**
     * Package tags.
     */
    public PackageCgBuilder tags(Consumer<PackageTagConnectionCgBuilder> selection, Consumer<TagsArgs> options) {
        return $_field("tags", new PackageTagConnectionCgBuilder(), selection, new TagsArgs(), options);
    }

    /**
     * Package tags.
     */
    public PackageCgBuilder tags(PackageTagConnectionCgBuilder selection, Consumer<TagsArgs> options) {
        return $_field("tags", selection, new TagsArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public PackageCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public PackageCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageCgBuilder userPermissions(Consumer<PackagePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new PackagePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageCgBuilder userPermissions(PackagePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageCgBuilder userPermissions(Consumer<PackagePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new PackagePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageCgBuilder userPermissions(PackagePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version string.
     */
    public PackageCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version string.
     */
    public PackageCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>pipelines</code>. The required ones are always parameters of the method.
     */
    public static class PipelinesArgs extends CgFieldBuilder<PipelinesArgs> {

        public PipelinesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelinesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelinesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelinesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelinesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelinesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelinesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelinesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelinesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>tags</code>. The required ones are always parameters of the method.
     */
    public static class TagsArgs extends CgFieldBuilder<TagsArgs> {

        public TagsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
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
