package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A software dependency aggregation used by a group
 */
public class DependencyAggregationCgBuilder extends CgTypeBuilder<DependencyAggregationCgBuilder> {

    public DependencyAggregationCgBuilder() {
        super("DependencyAggregation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyAggregationCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("occurrenceCount");
        $_field("packager");
        $_field("reachability");
        $_field("vulnerabilityCount");
        return this;
    }

    /**
     * Version of the dependency.
     */
    public DependencyAggregationCgBuilder componentVersion(Consumer<ComponentVersionCgBuilder> selection) {
        return $_field("componentVersion", new ComponentVersionCgBuilder(), selection);
    }

    /**
     * Version of the dependency.
     */
    public DependencyAggregationCgBuilder componentVersion(ComponentVersionCgBuilder selection) {
        return $_field("componentVersion", selection);
    }

    /**
     * Version of the dependency.
     */
    public DependencyAggregationCgBuilder componentVersion(Consumer<ComponentVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("componentVersion", new ComponentVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the dependency.
     */
    public DependencyAggregationCgBuilder componentVersion(ComponentVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("componentVersion", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ancestor dependency paths for a dependency. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public DependencyAggregationCgBuilder dependencyPaths(Consumer<DependencyPathPageCgBuilder> selection) {
        return $_field("dependencyPaths", new DependencyPathPageCgBuilder(), selection);
    }

    /**
     * Ancestor dependency paths for a dependency. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public DependencyAggregationCgBuilder dependencyPaths(DependencyPathPageCgBuilder selection) {
        return $_field("dependencyPaths", selection);
    }

    /**
     * Ancestor dependency paths for a dependency. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public DependencyAggregationCgBuilder dependencyPaths(Consumer<DependencyPathPageCgBuilder> selection, Consumer<DependencyPathsArgs> options) {
        return $_field("dependencyPaths", new DependencyPathPageCgBuilder(), selection, new DependencyPathsArgs(), options);
    }

    /**
     * Ancestor dependency paths for a dependency. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public DependencyAggregationCgBuilder dependencyPaths(DependencyPathPageCgBuilder selection, Consumer<DependencyPathsArgs> options) {
        return $_field("dependencyPaths", selection, new DependencyPathsArgs(), options);
    }

    /**
     * ID of the dependency.
     */
    public DependencyAggregationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the dependency.
     */
    public DependencyAggregationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Licenses associated to the dependency.
     */
    public DependencyAggregationCgBuilder licenses(Consumer<LicenseCgBuilder> selection) {
        return $_field("licenses", new LicenseCgBuilder(), selection);
    }

    /**
     * Licenses associated to the dependency.
     */
    public DependencyAggregationCgBuilder licenses(LicenseCgBuilder selection) {
        return $_field("licenses", selection);
    }

    /**
     * Licenses associated to the dependency.
     */
    public DependencyAggregationCgBuilder licenses(Consumer<LicenseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenses", new LicenseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Licenses associated to the dependency.
     */
    public DependencyAggregationCgBuilder licenses(LicenseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyAggregationCgBuilder location(Consumer<LocationCgBuilder> selection) {
        return $_field("location", new LocationCgBuilder(), selection);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyAggregationCgBuilder location(LocationCgBuilder selection) {
        return $_field("location", selection);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyAggregationCgBuilder location(Consumer<LocationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new LocationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyAggregationCgBuilder location(LocationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the dependency is a malware package. Returns `true` if a malware package is identified. Returns `false` if the package is not a malware package. Introduced in GitLab 19.1: Status: Experiment.
     */
    public DependencyAggregationCgBuilder malware() {
        return $_field("malware");
    }

    /**
     * Indicates whether the dependency is a malware package. Returns `true` if a malware package is identified. Returns `false` if the package is not a malware package. Introduced in GitLab 19.1: Status: Experiment.
     */
    public DependencyAggregationCgBuilder malware(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("malware", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the dependency.
     */
    public DependencyAggregationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the dependency.
     */
    public DependencyAggregationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of occurrences of the dependency across projects.
     */
    public DependencyAggregationCgBuilder occurrenceCount() {
        return $_field("occurrenceCount");
    }

    /**
     * Number of occurrences of the dependency across projects.
     */
    public DependencyAggregationCgBuilder occurrenceCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("occurrenceCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the tool used to manage the dependency.
     */
    public DependencyAggregationCgBuilder packager() {
        return $_field("packager");
    }

    /**
     * Description of the tool used to manage the dependency.
     */
    public DependencyAggregationCgBuilder packager(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packager", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects that use the dependency. Introduced in GitLab 19.2: Status: Experiment.
     */
    public DependencyAggregationCgBuilder projectCount() {
        return $_field("projectCount");
    }

    /**
     * Number of projects that use the dependency. Introduced in GitLab 19.2: Status: Experiment.
     */
    public DependencyAggregationCgBuilder projectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about reachability of a dependency.
     */
    public DependencyAggregationCgBuilder reachability() {
        return $_field("reachability");
    }

    /**
     * Information about reachability of a dependency.
     */
    public DependencyAggregationCgBuilder reachability(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reachability", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the dependency. Deprecated in GitLab 18.1: Replaced by component_version.
     *
     * @deprecated Replaced by component_version. Deprecated in GitLab 18.1.
     */
    @Deprecated
    public DependencyAggregationCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the dependency. Deprecated in GitLab 18.1: Replaced by component_version.
     *
     * @deprecated Replaced by component_version. Deprecated in GitLab 18.1.
     */
    @Deprecated
    public DependencyAggregationCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerabilities associated with the dependency.
     */
    public DependencyAggregationCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerabilities associated with the dependency.
     */
    public DependencyAggregationCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection) {
        return $_field("vulnerabilities", selection);
    }

    /**
     * Vulnerabilities associated with the dependency.
     */
    public DependencyAggregationCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * Vulnerabilities associated with the dependency.
     */
    public DependencyAggregationCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * Number of vulnerabilities within the dependency.
     */
    public DependencyAggregationCgBuilder vulnerabilityCount() {
        return $_field("vulnerabilityCount");
    }

    /**
     * Number of vulnerabilities within the dependency.
     */
    public DependencyAggregationCgBuilder vulnerabilityCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>dependencyPaths</code>. The required ones are always parameters of the method.
     */
    public static class DependencyPathsArgs extends CgFieldBuilder<DependencyPathsArgs> {

        public DependencyPathsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("limit");
            return this;
        }

        /**
         * Fetch paths after the cursor.
         */
        public DependencyPathsArgs after() {
            return $_arg("after");
        }

        /**
         * Fetch paths after the cursor.
         */
        public DependencyPathsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Fetch paths before the cursor.
         */
        public DependencyPathsArgs before() {
            return $_arg("before");
        }

        /**
         * Fetch paths before the cursor.
         */
        public DependencyPathsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Number of paths to fetch.
         */
        public DependencyPathsArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of paths to fetch.
         */
        public DependencyPathsArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilities</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitiesArgs extends CgFieldBuilder<VulnerabilitiesArgs> {

        public VulnerabilitiesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilitiesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilitiesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilitiesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilitiesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilitiesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilitiesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilitiesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilitiesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
