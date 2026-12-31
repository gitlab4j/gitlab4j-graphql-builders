package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * All information related to group DORA metrics.
 */
public class GroupDoraCgBuilder extends CgTypeBuilder<GroupDoraCgBuilder> {

    public GroupDoraCgBuilder() {
        super("GroupDora");
    }

    /**
     * DORA metrics for the current group or project.
     */
    public GroupDoraCgBuilder metrics(Consumer<DoraMetricCgBuilder> selection) {
        return $_field("metrics", new DoraMetricCgBuilder(), selection);
    }

    /**
     * DORA metrics for the current group or project.
     */
    public GroupDoraCgBuilder metrics(DoraMetricCgBuilder selection) {
        return $_field("metrics", selection);
    }

    /**
     * DORA metrics for the current group or project.
     */
    public GroupDoraCgBuilder metrics(Consumer<DoraMetricCgBuilder> selection, Consumer<MetricsArgs> options) {
        return $_field("metrics", new DoraMetricCgBuilder(), selection, new MetricsArgs(), options);
    }

    /**
     * DORA metrics for the current group or project.
     */
    public GroupDoraCgBuilder metrics(DoraMetricCgBuilder selection, Consumer<MetricsArgs> options) {
        return $_field("metrics", selection, new MetricsArgs(), options);
    }

    /**
     * Projects within this group with at least 1 DORA metric for given period.
     */
    public GroupDoraCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects within this group with at least 1 DORA metric for given period.
     */
    public GroupDoraCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Projects within this group with at least 1 DORA metric for given period.
     */
    public GroupDoraCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Projects within this group with at least 1 DORA metric for given period.
     */
    public GroupDoraCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Arguments of <code>metrics</code>. The required ones are always parameters of the method.
     */
    public static class MetricsArgs extends CgFieldBuilder<MetricsArgs> {

        public MetricsArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("interval");
            $_arg("environmentTiers");
            return this;
        }

        /**
         * Date range to start from. Default is 3 months ago.
         */
        public MetricsArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Date range to start from. Default is 3 months ago.
         */
        public MetricsArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * Date range to end at. Default is the current date.
         */
        public MetricsArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * Date range to end at. Default is the current date.
         */
        public MetricsArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * How the metric should be aggregated. Defaults to `DAILY`. In the case of `ALL`, the `date` field in the response will be `null`.
         */
        public MetricsArgs interval() {
            return $_arg("interval");
        }

        /**
         * How the metric should be aggregated. Defaults to `DAILY`. In the case of `ALL`, the `date` field in the response will be `null`.
         */
        public MetricsArgs interval(Consumer<CgArgBuilder> options) {
            return $_arg("interval", options);
        }

        /**
         * Deployment tiers of the environments to return. Defaults to `[PRODUCTION]`.
         */
        public MetricsArgs environmentTiers() {
            return $_arg("environmentTiers");
        }

        /**
         * Deployment tiers of the environments to return. Defaults to `[PRODUCTION]`.
         */
        public MetricsArgs environmentTiers(Consumer<CgArgBuilder> options) {
            return $_arg("environmentTiers", options);
        }
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("includeSubgroups");
            $_arg("includeSiblingProjects");
            $_arg("includeArchived");
            $_arg("notAimedForDeletion");
            $_arg("search");
            $_arg("sort");
            $_arg("ids");
            $_arg("withIssuesEnabled");
            $_arg("withMergeRequestsEnabled");
            $_arg("withNamespaceDomainPages");
            $_arg("archivedOnly");
            $_arg("complianceFrameworkFilters");
            $_arg("hasCodeCoverage");
            $_arg("hasVulnerabilities");
            $_arg("sbomComponentId");
            $_arg("startDate");
            $_arg("endDate");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Include also subgroup projects.
         */
        public ProjectsArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include also subgroup projects.
         */
        public ProjectsArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Include also projects from parent group. Introduced in GitLab 17.2: Status: Experiment.
         */
        public ProjectsArgs includeSiblingProjects() {
            return $_arg("includeSiblingProjects");
        }

        /**
         * Include also projects from parent group. Introduced in GitLab 17.2: Status: Experiment.
         */
        public ProjectsArgs includeSiblingProjects(Consumer<CgArgBuilder> options) {
            return $_arg("includeSiblingProjects", options);
        }

        /**
         * Include also archived projects.
         */
        public ProjectsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Include also archived projects.
         */
        public ProjectsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * Include projects that are not aimed for deletion.
         */
        public ProjectsArgs notAimedForDeletion() {
            return $_arg("notAimedForDeletion");
        }

        /**
         * Include projects that are not aimed for deletion.
         */
        public ProjectsArgs notAimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("notAimedForDeletion", options);
        }

        /**
         * Search project with most similar names or paths.
         */
        public ProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search project with most similar names or paths.
         */
        public ProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort projects by the criteria.
         */
        public ProjectsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort projects by the criteria.
         */
        public ProjectsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter projects by IDs.
         */
        public ProjectsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter projects by IDs.
         */
        public ProjectsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Return only projects with issues enabled.
         */
        public ProjectsArgs withIssuesEnabled() {
            return $_arg("withIssuesEnabled");
        }

        /**
         * Return only projects with issues enabled.
         */
        public ProjectsArgs withIssuesEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("withIssuesEnabled", options);
        }

        /**
         * Return only projects with merge requests enabled.
         */
        public ProjectsArgs withMergeRequestsEnabled() {
            return $_arg("withMergeRequestsEnabled");
        }

        /**
         * Return only projects with merge requests enabled.
         */
        public ProjectsArgs withMergeRequestsEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("withMergeRequestsEnabled", options);
        }

        /**
         * Return only projects that use the namespace domain for pages projects.
         */
        public ProjectsArgs withNamespaceDomainPages() {
            return $_arg("withNamespaceDomainPages");
        }

        /**
         * Return only projects that use the namespace domain for pages projects.
         */
        public ProjectsArgs withNamespaceDomainPages(Consumer<CgArgBuilder> options) {
            return $_arg("withNamespaceDomainPages", options);
        }

        /**
         * Return only archived projects.
         */
        public ProjectsArgs archivedOnly() {
            return $_arg("archivedOnly");
        }

        /**
         * Return only archived projects.
         */
        public ProjectsArgs archivedOnly(Consumer<CgArgBuilder> options) {
            return $_arg("archivedOnly", options);
        }

        /**
         * Filters applied when selecting a compliance framework.
         */
        public ProjectsArgs complianceFrameworkFilters() {
            return $_arg("complianceFrameworkFilters");
        }

        /**
         * Filters applied when selecting a compliance framework.
         */
        public ProjectsArgs complianceFrameworkFilters(Consumer<ComplianceFrameworkFiltersCgBuilder> selection) {
            return $_arg("complianceFrameworkFilters", new ComplianceFrameworkFiltersCgBuilder(), selection);
        }

        /**
         * Filters applied when selecting a compliance framework.
         */
        public ProjectsArgs complianceFrameworkFilters(Consumer<ComplianceFrameworkFiltersCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("complianceFrameworkFilters", new ComplianceFrameworkFiltersCgBuilder(), selection, options);
        }

        /**
         * Returns only the projects which have code coverage.
         */
        public ProjectsArgs hasCodeCoverage() {
            return $_arg("hasCodeCoverage");
        }

        /**
         * Returns only the projects which have code coverage.
         */
        public ProjectsArgs hasCodeCoverage(Consumer<CgArgBuilder> options) {
            return $_arg("hasCodeCoverage", options);
        }

        /**
         * Returns only the projects which have vulnerabilities.
         */
        public ProjectsArgs hasVulnerabilities() {
            return $_arg("hasVulnerabilities");
        }

        /**
         * Returns only the projects which have vulnerabilities.
         */
        public ProjectsArgs hasVulnerabilities(Consumer<CgArgBuilder> options) {
            return $_arg("hasVulnerabilities", options);
        }

        /**
         * Return only the projects related to the specified SBOM component.
         */
        public ProjectsArgs sbomComponentId() {
            return $_arg("sbomComponentId");
        }

        /**
         * Return only the projects related to the specified SBOM component.
         */
        public ProjectsArgs sbomComponentId(Consumer<CgArgBuilder> options) {
            return $_arg("sbomComponentId", options);
        }

        /**
         * Date range to start DORA lookup from.
         */
        public ProjectsArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Date range to start DORA lookup from.
         */
        public ProjectsArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * Date range to end DORA lookup at.
         */
        public ProjectsArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * Date range to end DORA lookup at.
         */
        public ProjectsArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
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
