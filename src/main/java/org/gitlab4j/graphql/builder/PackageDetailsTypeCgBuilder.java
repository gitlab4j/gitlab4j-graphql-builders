package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a package details in the Package Registry
 */
public class PackageDetailsTypeCgBuilder extends CgTypeBuilder<PackageDetailsTypeCgBuilder> {

    public PackageDetailsTypeCgBuilder() {
        super("PackageDetailsType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageDetailsTypeCgBuilder $_addAllFields() {
        $_field("composerConfigRepositoryUrl");
        $_field("composerUrl");
        $_field("conanUrl");
        $_field("createdAt");
        $_field("id");
        $_field("lastDownloadedAt");
        $_field("mavenUrl");
        $_field("name");
        $_field("npmUrl");
        $_field("nugetUrl");
        $_field("packageType");
        $_field("protectionRuleExists");
        $_field("publicPackage");
        $_field("pypiSetupUrl");
        $_field("pypiUrl");
        $_field("status");
        $_field("statusMessage");
        $_field("updatedAt");
        $_field("version");
        return this;
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageDetailsTypeCgBuilder _links(Consumer<PackageLinksCgBuilder> selection) {
        return $_field("_links", new PackageLinksCgBuilder(), selection);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageDetailsTypeCgBuilder _links(PackageLinksCgBuilder selection) {
        return $_field("_links", selection);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageDetailsTypeCgBuilder _links(Consumer<PackageLinksCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", new PackageLinksCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Map of links to perform actions on the package.
     */
    public PackageDetailsTypeCgBuilder _links(PackageLinksCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Url of the Composer setup endpoint.
     */
    public PackageDetailsTypeCgBuilder composerConfigRepositoryUrl() {
        return $_field("composerConfigRepositoryUrl");
    }

    /**
     * Url of the Composer setup endpoint.
     */
    public PackageDetailsTypeCgBuilder composerConfigRepositoryUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("composerConfigRepositoryUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Url of the Composer endpoint.
     */
    public PackageDetailsTypeCgBuilder composerUrl() {
        return $_field("composerUrl");
    }

    /**
     * Url of the Composer endpoint.
     */
    public PackageDetailsTypeCgBuilder composerUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("composerUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Url of the Conan project endpoint.
     */
    public PackageDetailsTypeCgBuilder conanUrl() {
        return $_field("conanUrl");
    }

    /**
     * Url of the Conan project endpoint.
     */
    public PackageDetailsTypeCgBuilder conanUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conanUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of creation.
     */
    public PackageDetailsTypeCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public PackageDetailsTypeCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency link.
     */
    public PackageDetailsTypeCgBuilder dependencyLinks(Consumer<PackageDependencyLinkConnectionCgBuilder> selection) {
        return $_field("dependencyLinks", new PackageDependencyLinkConnectionCgBuilder(), selection);
    }

    /**
     * Dependency link.
     */
    public PackageDetailsTypeCgBuilder dependencyLinks(PackageDependencyLinkConnectionCgBuilder selection) {
        return $_field("dependencyLinks", selection);
    }

    /**
     * Dependency link.
     */
    public PackageDetailsTypeCgBuilder dependencyLinks(Consumer<PackageDependencyLinkConnectionCgBuilder> selection, Consumer<DependencyLinksArgs> options) {
        return $_field("dependencyLinks", new PackageDependencyLinkConnectionCgBuilder(), selection, new DependencyLinksArgs(), options);
    }

    /**
     * Dependency link.
     */
    public PackageDetailsTypeCgBuilder dependencyLinks(PackageDependencyLinkConnectionCgBuilder selection, Consumer<DependencyLinksArgs> options) {
        return $_field("dependencyLinks", selection, new DependencyLinksArgs(), options);
    }

    /**
     * ID of the package.
     */
    public PackageDetailsTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the package.
     */
    public PackageDetailsTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last time that a file of the package was downloaded.
     */
    public PackageDetailsTypeCgBuilder lastDownloadedAt() {
        return $_field("lastDownloadedAt");
    }

    /**
     * Last time that a file of the package was downloaded.
     */
    public PackageDetailsTypeCgBuilder lastDownloadedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDownloadedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Url of the Maven project endpoint.
     */
    public PackageDetailsTypeCgBuilder mavenUrl() {
        return $_field("mavenUrl");
    }

    /**
     * Url of the Maven project endpoint.
     */
    public PackageDetailsTypeCgBuilder mavenUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package metadata.
     */
    public PackageDetailsTypeCgBuilder metadata(Consumer<PackageMetadataCgBuilder> selection) {
        return $_field("metadata", new PackageMetadataCgBuilder(), selection);
    }

    /**
     * Package metadata.
     */
    public PackageDetailsTypeCgBuilder metadata(PackageMetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Package metadata.
     */
    public PackageDetailsTypeCgBuilder metadata(Consumer<PackageMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new PackageMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package metadata.
     */
    public PackageDetailsTypeCgBuilder metadata(PackageMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the package.
     */
    public PackageDetailsTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the package.
     */
    public PackageDetailsTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Url of the NPM project endpoint.
     */
    public PackageDetailsTypeCgBuilder npmUrl() {
        return $_field("npmUrl");
    }

    /**
     * Url of the NPM project endpoint.
     */
    public PackageDetailsTypeCgBuilder npmUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("npmUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Url of the Nuget project endpoint.
     */
    public PackageDetailsTypeCgBuilder nugetUrl() {
        return $_field("nugetUrl");
    }

    /**
     * Url of the Nuget project endpoint.
     */
    public PackageDetailsTypeCgBuilder nugetUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nugetUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package files.
     */
    public PackageDetailsTypeCgBuilder packageFiles(Consumer<PackageFileConnectionCgBuilder> selection) {
        return $_field("packageFiles", new PackageFileConnectionCgBuilder(), selection);
    }

    /**
     * Package files.
     */
    public PackageDetailsTypeCgBuilder packageFiles(PackageFileConnectionCgBuilder selection) {
        return $_field("packageFiles", selection);
    }

    /**
     * Package files.
     */
    public PackageDetailsTypeCgBuilder packageFiles(Consumer<PackageFileConnectionCgBuilder> selection, Consumer<PackageFilesArgs> options) {
        return $_field("packageFiles", new PackageFileConnectionCgBuilder(), selection, new PackageFilesArgs(), options);
    }

    /**
     * Package files.
     */
    public PackageDetailsTypeCgBuilder packageFiles(PackageFileConnectionCgBuilder selection, Consumer<PackageFilesArgs> options) {
        return $_field("packageFiles", selection, new PackageFilesArgs(), options);
    }

    /**
     * Package type.
     */
    public PackageDetailsTypeCgBuilder packageType() {
        return $_field("packageType");
    }

    /**
     * Package type.
     */
    public PackageDetailsTypeCgBuilder packageType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipelines that built the package. Max page size 20.
     */
    public PackageDetailsTypeCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection);
    }

    /**
     * Pipelines that built the package. Max page size 20.
     */
    public PackageDetailsTypeCgBuilder pipelines(PipelineConnectionCgBuilder selection) {
        return $_field("pipelines", selection);
    }

    /**
     * Pipelines that built the package. Max page size 20.
     */
    public PackageDetailsTypeCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection, new PipelinesArgs(), options);
    }

    /**
     * Pipelines that built the package. Max page size 20.
     */
    public PackageDetailsTypeCgBuilder pipelines(PipelineConnectionCgBuilder selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", selection, new PipelinesArgs(), options);
    }

    /**
     * Project where the package is stored.
     */
    public PackageDetailsTypeCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project where the package is stored.
     */
    public PackageDetailsTypeCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project where the package is stored.
     */
    public PackageDetailsTypeCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project where the package is stored.
     */
    public PackageDetailsTypeCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether any matching package protection rule exists for the package.
     */
    public PackageDetailsTypeCgBuilder protectionRuleExists() {
        return $_field("protectionRuleExists");
    }

    /**
     * Whether any matching package protection rule exists for the package.
     */
    public PackageDetailsTypeCgBuilder protectionRuleExists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protectionRuleExists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if there is public access to the package.
     */
    public PackageDetailsTypeCgBuilder publicPackage() {
        return $_field("publicPackage");
    }

    /**
     * Indicates if there is public access to the package.
     */
    public PackageDetailsTypeCgBuilder publicPackage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publicPackage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Url of the PyPi project setup endpoint.
     */
    public PackageDetailsTypeCgBuilder pypiSetupUrl() {
        return $_field("pypiSetupUrl");
    }

    /**
     * Url of the PyPi project setup endpoint.
     */
    public PackageDetailsTypeCgBuilder pypiSetupUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pypiSetupUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Url of the PyPi project endpoint.
     */
    public PackageDetailsTypeCgBuilder pypiUrl() {
        return $_field("pypiUrl");
    }

    /**
     * Url of the PyPi project endpoint.
     */
    public PackageDetailsTypeCgBuilder pypiUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pypiUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package status.
     */
    public PackageDetailsTypeCgBuilder status() {
        return $_field("status");
    }

    /**
     * Package status.
     */
    public PackageDetailsTypeCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status message.
     */
    public PackageDetailsTypeCgBuilder statusMessage() {
        return $_field("statusMessage");
    }

    /**
     * Status message.
     */
    public PackageDetailsTypeCgBuilder statusMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package tags.
     */
    public PackageDetailsTypeCgBuilder tags(Consumer<PackageTagConnectionCgBuilder> selection) {
        return $_field("tags", new PackageTagConnectionCgBuilder(), selection);
    }

    /**
     * Package tags.
     */
    public PackageDetailsTypeCgBuilder tags(PackageTagConnectionCgBuilder selection) {
        return $_field("tags", selection);
    }

    /**
     * Package tags.
     */
    public PackageDetailsTypeCgBuilder tags(Consumer<PackageTagConnectionCgBuilder> selection, Consumer<TagsArgs> options) {
        return $_field("tags", new PackageTagConnectionCgBuilder(), selection, new TagsArgs(), options);
    }

    /**
     * Package tags.
     */
    public PackageDetailsTypeCgBuilder tags(PackageTagConnectionCgBuilder selection, Consumer<TagsArgs> options) {
        return $_field("tags", selection, new TagsArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public PackageDetailsTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public PackageDetailsTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageDetailsTypeCgBuilder userPermissions(Consumer<PackagePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new PackagePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageDetailsTypeCgBuilder userPermissions(PackagePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageDetailsTypeCgBuilder userPermissions(Consumer<PackagePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new PackagePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PackageDetailsTypeCgBuilder userPermissions(PackagePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version string.
     */
    public PackageDetailsTypeCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version string.
     */
    public PackageDetailsTypeCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Other versions of the package.
     */
    public PackageDetailsTypeCgBuilder versions(Consumer<PackageBaseConnectionCgBuilder> selection) {
        return $_field("versions", new PackageBaseConnectionCgBuilder(), selection);
    }

    /**
     * Other versions of the package.
     */
    public PackageDetailsTypeCgBuilder versions(PackageBaseConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * Other versions of the package.
     */
    public PackageDetailsTypeCgBuilder versions(Consumer<PackageBaseConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new PackageBaseConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * Other versions of the package.
     */
    public PackageDetailsTypeCgBuilder versions(PackageBaseConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * Arguments of <code>dependencyLinks</code>. The required ones are always parameters of the method.
     */
    public static class DependencyLinksArgs extends CgFieldBuilder<DependencyLinksArgs> {

        public DependencyLinksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>packageFiles</code>. The required ones are always parameters of the method.
     */
    public static class PackageFilesArgs extends CgFieldBuilder<PackageFilesArgs> {

        public PackageFilesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackageFilesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackageFilesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackageFilesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackageFilesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackageFilesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackageFilesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackageFilesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackageFilesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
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

    /**
     * Arguments of <code>versions</code>. The required ones are always parameters of the method.
     */
    public static class VersionsArgs extends CgFieldBuilder<VersionsArgs> {

        public VersionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
