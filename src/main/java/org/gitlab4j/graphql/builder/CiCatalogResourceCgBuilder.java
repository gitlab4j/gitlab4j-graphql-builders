package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiCatalogResourceCgBuilder extends CgTypeBuilder<CiCatalogResourceCgBuilder> {

    public CiCatalogResourceCgBuilder() {
        super("CiCatalogResource");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceCgBuilder $_addAllFields() {
        $_field("archived");
        $_field("description");
        $_field("icon");
        $_field("id");
        $_field("name");
        $_field("starCount");
        $_field("starrersPath");
        $_field("topics");
        $_field("verificationLevel");
        $_field("visibilityLevel");
        return this;
    }

    /**
     * Indicates the archived status of the project.
     */
    public CiCatalogResourceCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Indicates the archived status of the project.
     */
    public CiCatalogResourceCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the catalog resource.
     */
    public CiCatalogResourceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the catalog resource.
     */
    public CiCatalogResourceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full project path of the catalog resource. Introduced in GitLab 16.11: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full project path of the catalog resource. Introduced in GitLab 16.11: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Icon for the catalog resource.
     */
    public CiCatalogResourceCgBuilder icon() {
        return $_field("icon");
    }

    /**
     * Icon for the catalog resource.
     */
    public CiCatalogResourceCgBuilder icon(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("icon", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the catalog resource.
     */
    public CiCatalogResourceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the catalog resource.
     */
    public CiCatalogResourceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique projects that used a component from this catalog project in a pipeline by using `include:component` in the last 30 days. Introduced in GitLab 17.0: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder last30DayUsageCount() {
        return $_field("last30DayUsageCount");
    }

    /**
     * Number of unique projects that used a component from this catalog project in a pipeline by using `include:component` in the last 30 days. Introduced in GitLab 17.0: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder last30DayUsageCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("last30DayUsageCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Release date of the catalog resource's latest version. Introduced in GitLab 16.5: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder latestReleasedAt() {
        return $_field("latestReleasedAt");
    }

    /**
     * Release date of the catalog resource's latest version. Introduced in GitLab 16.5: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder latestReleasedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestReleasedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the catalog resource.
     */
    public CiCatalogResourceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the catalog resource.
     */
    public CiCatalogResourceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects using components from this catalog resource. Only available to maintainers of the catalog resource project. This field can only be resolved for one catalog resource in any single request. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder projectComponentUsages(Consumer<CiCatalogResourceProjectUsageConnectionCgBuilder> selection) {
        return $_field("projectComponentUsages", new CiCatalogResourceProjectUsageConnectionCgBuilder(), selection);
    }

    /**
     * Projects using components from this catalog resource. Only available to maintainers of the catalog resource project. This field can only be resolved for one catalog resource in any single request. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder projectComponentUsages(CiCatalogResourceProjectUsageConnectionCgBuilder selection) {
        return $_field("projectComponentUsages", selection);
    }

    /**
     * Projects using components from this catalog resource. Only available to maintainers of the catalog resource project. This field can only be resolved for one catalog resource in any single request. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder projectComponentUsages(Consumer<CiCatalogResourceProjectUsageConnectionCgBuilder> selection, Consumer<ProjectComponentUsagesArgs> options) {
        return $_field("projectComponentUsages", new CiCatalogResourceProjectUsageConnectionCgBuilder(), selection, new ProjectComponentUsagesArgs(), options);
    }

    /**
     * Projects using components from this catalog resource. Only available to maintainers of the catalog resource project. This field can only be resolved for one catalog resource in any single request. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder projectComponentUsages(CiCatalogResourceProjectUsageConnectionCgBuilder selection, Consumer<ProjectComponentUsagesArgs> options) {
        return $_field("projectComponentUsages", selection, new ProjectComponentUsagesArgs(), options);
    }

    /**
     * Number of times the catalog resource has been starred.
     */
    public CiCatalogResourceCgBuilder starCount() {
        return $_field("starCount");
    }

    /**
     * Number of times the catalog resource has been starred.
     */
    public CiCatalogResourceCgBuilder starCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("starCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative path to the starrers page for the catalog resource project.
     */
    public CiCatalogResourceCgBuilder starrersPath() {
        return $_field("starrersPath");
    }

    /**
     * Relative path to the starrers page for the catalog resource project.
     */
    public CiCatalogResourceCgBuilder starrersPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("starrersPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Topics for the catalog resource.
     */
    public CiCatalogResourceCgBuilder topics() {
        return $_field("topics");
    }

    /**
     * Topics for the catalog resource.
     */
    public CiCatalogResourceCgBuilder topics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("topics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification level of the catalog resource.
     */
    public CiCatalogResourceCgBuilder verificationLevel() {
        return $_field("verificationLevel");
    }

    /**
     * Verification level of the catalog resource.
     */
    public CiCatalogResourceCgBuilder verificationLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versions of the catalog resource. This field can only be resolved for one catalog resource in any single request.
     */
    public CiCatalogResourceCgBuilder versions(Consumer<CiCatalogResourceVersionConnectionCgBuilder> selection) {
        return $_field("versions", new CiCatalogResourceVersionConnectionCgBuilder(), selection);
    }

    /**
     * Versions of the catalog resource. This field can only be resolved for one catalog resource in any single request.
     */
    public CiCatalogResourceCgBuilder versions(CiCatalogResourceVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * Versions of the catalog resource. This field can only be resolved for one catalog resource in any single request.
     */
    public CiCatalogResourceCgBuilder versions(Consumer<CiCatalogResourceVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new CiCatalogResourceVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * Versions of the catalog resource. This field can only be resolved for one catalog resource in any single request.
     */
    public CiCatalogResourceCgBuilder versions(CiCatalogResourceVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * Visibility level of the catalog resource.
     */
    public CiCatalogResourceCgBuilder visibilityLevel() {
        return $_field("visibilityLevel");
    }

    /**
     * Visibility level of the catalog resource.
     */
    public CiCatalogResourceCgBuilder visibilityLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibilityLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the catalog resource. Introduced in GitLab 16.1: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the catalog resource. Introduced in GitLab 16.1: Status: Experiment.
     */
    public CiCatalogResourceCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>projectComponentUsages</code>. The required ones are always parameters of the method.
     */
    public static class ProjectComponentUsagesArgs extends CgFieldBuilder<ProjectComponentUsagesArgs> {

        public ProjectComponentUsagesArgs $_addAllArgs() {
            $_arg("versionId");
            $_arg("versionIds");
            $_arg("componentName");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter to projects using a specific version of the catalog resource.
         */
        public ProjectComponentUsagesArgs versionId() {
            return $_arg("versionId");
        }

        /**
         * Filter to projects using a specific version of the catalog resource.
         */
        public ProjectComponentUsagesArgs versionId(Consumer<CgArgBuilder> options) {
            return $_arg("versionId", options);
        }

        /**
         * Returns projects that used one or more specific versions of the catalog resource.
         */
        public ProjectComponentUsagesArgs versionIds() {
            return $_arg("versionIds");
        }

        /**
         * Returns projects that used one or more specific versions of the catalog resource.
         */
        public ProjectComponentUsagesArgs versionIds(Consumer<CgArgBuilder> options) {
            return $_arg("versionIds", options);
        }

        /**
         * Filter to projects using a component with this name. Matches across all versions of the catalog resource.
         */
        public ProjectComponentUsagesArgs componentName() {
            return $_arg("componentName");
        }

        /**
         * Filter to projects using a component with this name. Matches across all versions of the catalog resource.
         */
        public ProjectComponentUsagesArgs componentName(Consumer<CgArgBuilder> options) {
            return $_arg("componentName", options);
        }

        /**
         * Sort projects by given criteria.
         */
        public ProjectComponentUsagesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort projects by given criteria.
         */
        public ProjectComponentUsagesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectComponentUsagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectComponentUsagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectComponentUsagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectComponentUsagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectComponentUsagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectComponentUsagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectComponentUsagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectComponentUsagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>versions</code>. The required ones are always parameters of the method.
     */
    public static class VersionsArgs extends CgFieldBuilder<VersionsArgs> {

        public VersionsArgs $_addAllArgs() {
            $_arg("name");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Name of the version.
         */
        public VersionsArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the version.
         */
        public VersionsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Search term to filter versions by name.
         */
        public VersionsArgs search() {
            return $_arg("search");
        }

        /**
         * Search term to filter versions by name.
         */
        public VersionsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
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
