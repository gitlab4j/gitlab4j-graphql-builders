package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DependencyInterfaceCgBuilder extends CgTypeBuilder<DependencyInterfaceCgBuilder> {

    public DependencyInterfaceCgBuilder() {
        super("DependencyInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyInterfaceCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("packager");
        $_field("reachability");
        $_field("vulnerabilityCount");
        return this;
    }

    /**
     * Version of the dependency.
     */
    public DependencyInterfaceCgBuilder componentVersion(Consumer<ComponentVersionCgBuilder> selection) {
        return $_field("componentVersion", new ComponentVersionCgBuilder(), selection);
    }

    /**
     * Version of the dependency.
     */
    public DependencyInterfaceCgBuilder componentVersion(ComponentVersionCgBuilder selection) {
        return $_field("componentVersion", selection);
    }

    /**
     * Version of the dependency.
     */
    public DependencyInterfaceCgBuilder componentVersion(Consumer<ComponentVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("componentVersion", new ComponentVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the dependency.
     */
    public DependencyInterfaceCgBuilder componentVersion(ComponentVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("componentVersion", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ancestor dependency paths for a dependency. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public DependencyInterfaceCgBuilder dependencyPaths(Consumer<DependencyPathPageCgBuilder> selection) {
        return $_field("dependencyPaths", new DependencyPathPageCgBuilder(), selection);
    }

    /**
     * Ancestor dependency paths for a dependency. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public DependencyInterfaceCgBuilder dependencyPaths(DependencyPathPageCgBuilder selection) {
        return $_field("dependencyPaths", selection);
    }

    /**
     * Ancestor dependency paths for a dependency. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public DependencyInterfaceCgBuilder dependencyPaths(Consumer<DependencyPathPageCgBuilder> selection, Consumer<DependencyPathsArgs> options) {
        return $_field("dependencyPaths", new DependencyPathPageCgBuilder(), selection, new DependencyPathsArgs(), options);
    }

    /**
     * Ancestor dependency paths for a dependency. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public DependencyInterfaceCgBuilder dependencyPaths(DependencyPathPageCgBuilder selection, Consumer<DependencyPathsArgs> options) {
        return $_field("dependencyPaths", selection, new DependencyPathsArgs(), options);
    }

    /**
     * ID of the dependency.
     */
    public DependencyInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the dependency.
     */
    public DependencyInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Licenses associated to the dependency.
     */
    public DependencyInterfaceCgBuilder licenses(Consumer<LicenseCgBuilder> selection) {
        return $_field("licenses", new LicenseCgBuilder(), selection);
    }

    /**
     * Licenses associated to the dependency.
     */
    public DependencyInterfaceCgBuilder licenses(LicenseCgBuilder selection) {
        return $_field("licenses", selection);
    }

    /**
     * Licenses associated to the dependency.
     */
    public DependencyInterfaceCgBuilder licenses(Consumer<LicenseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenses", new LicenseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Licenses associated to the dependency.
     */
    public DependencyInterfaceCgBuilder licenses(LicenseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyInterfaceCgBuilder location(Consumer<LocationCgBuilder> selection) {
        return $_field("location", new LocationCgBuilder(), selection);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyInterfaceCgBuilder location(LocationCgBuilder selection) {
        return $_field("location", selection);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyInterfaceCgBuilder location(Consumer<LocationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new LocationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyInterfaceCgBuilder location(LocationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the dependency is a malware package. Returns `true` if a malware package is identified. Returns `false` if the package is not a malware package. Introduced in GitLab 19.1: Status: Experiment.
     */
    public DependencyInterfaceCgBuilder malware() {
        return $_field("malware");
    }

    /**
     * Indicates whether the dependency is a malware package. Returns `true` if a malware package is identified. Returns `false` if the package is not a malware package. Introduced in GitLab 19.1: Status: Experiment.
     */
    public DependencyInterfaceCgBuilder malware(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("malware", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the dependency.
     */
    public DependencyInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the dependency.
     */
    public DependencyInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the tool used to manage the dependency.
     */
    public DependencyInterfaceCgBuilder packager() {
        return $_field("packager");
    }

    /**
     * Description of the tool used to manage the dependency.
     */
    public DependencyInterfaceCgBuilder packager(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packager", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about reachability of a dependency.
     */
    public DependencyInterfaceCgBuilder reachability() {
        return $_field("reachability");
    }

    /**
     * Information about reachability of a dependency.
     */
    public DependencyInterfaceCgBuilder reachability(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reachability", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the dependency. Deprecated in GitLab 18.1: Replaced by component_version.
     *
     * @deprecated Replaced by component_version. Deprecated in GitLab 18.1.
     */
    @Deprecated
    public DependencyInterfaceCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the dependency. Deprecated in GitLab 18.1: Replaced by component_version.
     *
     * @deprecated Replaced by component_version. Deprecated in GitLab 18.1.
     */
    @Deprecated
    public DependencyInterfaceCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerabilities associated with the dependency.
     */
    public DependencyInterfaceCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerabilities associated with the dependency.
     */
    public DependencyInterfaceCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection) {
        return $_field("vulnerabilities", selection);
    }

    /**
     * Vulnerabilities associated with the dependency.
     */
    public DependencyInterfaceCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * Vulnerabilities associated with the dependency.
     */
    public DependencyInterfaceCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * Number of vulnerabilities within the dependency.
     */
    public DependencyInterfaceCgBuilder vulnerabilityCount() {
        return $_field("vulnerabilityCount");
    }

    /**
     * Number of vulnerabilities within the dependency.
     */
    public DependencyInterfaceCgBuilder vulnerabilityCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    public DependencyInterfaceCgBuilder $_onDependency(Consumer<DependencyCgBuilder> selection) {
        return $_on(new DependencyCgBuilder(), selection);
    }

    public DependencyInterfaceCgBuilder $_onDependency(DependencyCgBuilder selection) {
        return $_on(selection);
    }

    public DependencyInterfaceCgBuilder $_onDependencyAggregation(Consumer<DependencyAggregationCgBuilder> selection) {
        return $_on(new DependencyAggregationCgBuilder(), selection);
    }

    public DependencyInterfaceCgBuilder $_onDependencyAggregation(DependencyAggregationCgBuilder selection) {
        return $_on(selection);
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
