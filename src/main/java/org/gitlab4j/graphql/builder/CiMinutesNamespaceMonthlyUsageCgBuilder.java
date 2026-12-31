package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiMinutesNamespaceMonthlyUsageCgBuilder extends CgTypeBuilder<CiMinutesNamespaceMonthlyUsageCgBuilder> {

    public CiMinutesNamespaceMonthlyUsageCgBuilder() {
        super("CiMinutesNamespaceMonthlyUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder $_addAllFields() {
        $_field("minutes");
        $_field("month");
        $_field("monthIso8601");
        $_field("sharedRunnersDuration");
        return this;
    }

    /**
     * Total number of compute minutes used by all projects in the namespace.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder minutes() {
        return $_field("minutes");
    }

    /**
     * Total number of compute minutes used by all projects in the namespace.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder minutes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minutes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Month related to the usage data.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder month() {
        return $_field("month");
    }

    /**
     * Month related to the usage data.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder month(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("month", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Month related to the usage data in ISO 8601 date format.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder monthIso8601() {
        return $_field("monthIso8601");
    }

    /**
     * Month related to the usage data in ISO 8601 date format.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder monthIso8601(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthIso8601", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compute usage data for projects in the namespace. Deprecated in GitLab 19.1: Use `ciMinutesProjectMonthlyUsage`.
     *
     * @deprecated Use `ciMinutesProjectMonthlyUsage`. Deprecated in GitLab 19.1.
     */
    @Deprecated
    public CiMinutesNamespaceMonthlyUsageCgBuilder projects(Consumer<CiMinutesProjectMonthlyUsageConnectionCgBuilder> selection) {
        return $_field("projects", new CiMinutesProjectMonthlyUsageConnectionCgBuilder(), selection);
    }

    /**
     * Compute usage data for projects in the namespace. Deprecated in GitLab 19.1: Use `ciMinutesProjectMonthlyUsage`.
     *
     * @deprecated Use `ciMinutesProjectMonthlyUsage`. Deprecated in GitLab 19.1.
     */
    @Deprecated
    public CiMinutesNamespaceMonthlyUsageCgBuilder projects(CiMinutesProjectMonthlyUsageConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Compute usage data for projects in the namespace. Deprecated in GitLab 19.1: Use `ciMinutesProjectMonthlyUsage`.
     *
     * @deprecated Use `ciMinutesProjectMonthlyUsage`. Deprecated in GitLab 19.1.
     */
    @Deprecated
    public CiMinutesNamespaceMonthlyUsageCgBuilder projects(Consumer<CiMinutesProjectMonthlyUsageConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new CiMinutesProjectMonthlyUsageConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Compute usage data for projects in the namespace. Deprecated in GitLab 19.1: Use `ciMinutesProjectMonthlyUsage`.
     *
     * @deprecated Use `ciMinutesProjectMonthlyUsage`. Deprecated in GitLab 19.1.
     */
    @Deprecated
    public CiMinutesNamespaceMonthlyUsageCgBuilder projects(CiMinutesProjectMonthlyUsageConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Total duration (in seconds) of shared runners use by the namespace for the month.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder sharedRunnersDuration() {
        return $_field("sharedRunnersDuration");
    }

    /**
     * Total duration (in seconds) of shared runners use by the namespace for the month.
     */
    public CiMinutesNamespaceMonthlyUsageCgBuilder sharedRunnersDuration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sharedRunnersDuration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
