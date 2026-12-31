package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a package in the package registry
 */
public class PackageBaseCgBuilder extends CgTypeBuilder<PackageBaseCgBuilder> {

    public PackageBaseCgBuilder() {
        super("PackageBase");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageBaseCgBuilder $_addAllFields() {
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
    public PackageBaseCgBuilder _links(Consumer<PackageLinksCgBuilder> selection) {
        return $_field("_links", new PackageLinksCgBuilder(), selection);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageBaseCgBuilder _links(PackageLinksCgBuilder selection) {
        return $_field("_links", selection);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageBaseCgBuilder _links(Consumer<PackageLinksCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", new PackageLinksCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageBaseCgBuilder _links(PackageLinksCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of creation.
     */
    public PackageBaseCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public PackageBaseCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the package.
     */
    public PackageBaseCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the package.
     */
    public PackageBaseCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package metadata.
     */
    public PackageBaseCgBuilder metadata(Consumer<PackageMetadataCgBuilder> selection) {
        return $_field("metadata", new PackageMetadataCgBuilder(), selection);
    }

    /**
     * Package metadata.
     */
    public PackageBaseCgBuilder metadata(PackageMetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Package metadata.
     */
    public PackageBaseCgBuilder metadata(Consumer<PackageMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new PackageMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package metadata.
     */
    public PackageBaseCgBuilder metadata(PackageMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the package.
     */
    public PackageBaseCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the package.
     */
    public PackageBaseCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package type.
     */
    public PackageBaseCgBuilder packageType() {
        return $_field("packageType");
    }

    /**
     * Package type.
     */
    public PackageBaseCgBuilder packageType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project where the package is stored.
     */
    public PackageBaseCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project where the package is stored.
     */
    public PackageBaseCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project where the package is stored.
     */
    public PackageBaseCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project where the package is stored.
     */
    public PackageBaseCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether any matching package protection rule exists for the package.
     */
    public PackageBaseCgBuilder protectionRuleExists() {
        return $_field("protectionRuleExists");
    }

    /**
     * Whether any matching package protection rule exists for the package.
     */
    public PackageBaseCgBuilder protectionRuleExists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protectionRuleExists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package status.
     */
    public PackageBaseCgBuilder status() {
        return $_field("status");
    }

    /**
     * Package status.
     */
    public PackageBaseCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status message.
     */
    public PackageBaseCgBuilder statusMessage() {
        return $_field("statusMessage");
    }

    /**
     * Status message.
     */
    public PackageBaseCgBuilder statusMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package tags.
     */
    public PackageBaseCgBuilder tags(Consumer<PackageTagConnectionCgBuilder> selection) {
        return $_field("tags", new PackageTagConnectionCgBuilder(), selection);
    }

    /**
     * Package tags.
     */
    public PackageBaseCgBuilder tags(PackageTagConnectionCgBuilder selection) {
        return $_field("tags", selection);
    }

    /**
     * Package tags.
     */
    public PackageBaseCgBuilder tags(Consumer<PackageTagConnectionCgBuilder> selection, Consumer<TagsArgs> options) {
        return $_field("tags", new PackageTagConnectionCgBuilder(), selection, new TagsArgs(), options);
    }

    /**
     * Package tags.
     */
    public PackageBaseCgBuilder tags(PackageTagConnectionCgBuilder selection, Consumer<TagsArgs> options) {
        return $_field("tags", selection, new TagsArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public PackageBaseCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public PackageBaseCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageBaseCgBuilder userPermissions(Consumer<PackagePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new PackagePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageBaseCgBuilder userPermissions(PackagePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageBaseCgBuilder userPermissions(Consumer<PackagePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new PackagePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageBaseCgBuilder userPermissions(PackagePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version string.
     */
    public PackageBaseCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version string.
     */
    public PackageBaseCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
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
