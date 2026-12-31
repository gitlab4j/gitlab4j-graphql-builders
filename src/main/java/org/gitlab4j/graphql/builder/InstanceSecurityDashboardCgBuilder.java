package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class InstanceSecurityDashboardCgBuilder extends CgTypeBuilder<InstanceSecurityDashboardCgBuilder> {

    public InstanceSecurityDashboardCgBuilder() {
        super("InstanceSecurityDashboard");
    }

    /**
     * Cluster agents associated with projects selected in the Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder clusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("clusterAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * Cluster agents associated with projects selected in the Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder clusterAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("clusterAgents", selection);
    }

    /**
     * Cluster agents associated with projects selected in the Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder clusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<ClusterAgentsArgs> options) {
        return $_field("clusterAgents", new ClusterAgentConnectionCgBuilder(), selection, new ClusterAgentsArgs(), options);
    }

    /**
     * Cluster agents associated with projects selected in the Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder clusterAgents(ClusterAgentConnectionCgBuilder selection, Consumer<ClusterAgentsArgs> options) {
        return $_field("clusterAgents", selection, new ClusterAgentsArgs(), options);
    }

    /**
     * Projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Represents vulnerable project counts for each grade.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilityGrades(Consumer<VulnerableProjectsByGradeCgBuilder> selection) {
        return $_field("vulnerabilityGrades", new VulnerableProjectsByGradeCgBuilder(), selection);
    }

    /**
     * Represents vulnerable project counts for each grade.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilityGrades(VulnerableProjectsByGradeCgBuilder selection) {
        return $_field("vulnerabilityGrades", selection);
    }

    /**
     * Represents vulnerable project counts for each grade.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilityGrades(Consumer<VulnerableProjectsByGradeCgBuilder> selection, Consumer<VulnerabilityGradesArgs> options) {
        return $_field("vulnerabilityGrades", new VulnerableProjectsByGradeCgBuilder(), selection, new VulnerabilityGradesArgs(), options);
    }

    /**
     * Represents vulnerable project counts for each grade.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilityGrades(VulnerableProjectsByGradeCgBuilder selection, Consumer<VulnerabilityGradesArgs> options) {
        return $_field("vulnerabilityGrades", selection, new VulnerabilityGradesArgs(), options);
    }

    /**
     * Vulnerability scanners reported on the vulnerabilities from projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilityScanners(Consumer<VulnerabilityScannerConnectionCgBuilder> selection) {
        return $_field("vulnerabilityScanners", new VulnerabilityScannerConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability scanners reported on the vulnerabilities from projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilityScanners(VulnerabilityScannerConnectionCgBuilder selection) {
        return $_field("vulnerabilityScanners", selection);
    }

    /**
     * Vulnerability scanners reported on the vulnerabilities from projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilityScanners(Consumer<VulnerabilityScannerConnectionCgBuilder> selection, Consumer<VulnerabilityScannersArgs> options) {
        return $_field("vulnerabilityScanners", new VulnerabilityScannerConnectionCgBuilder(), selection, new VulnerabilityScannersArgs(), options);
    }

    /**
     * Vulnerability scanners reported on the vulnerabilities from projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilityScanners(VulnerabilityScannerConnectionCgBuilder selection, Consumer<VulnerabilityScannersArgs> options) {
        return $_field("vulnerabilityScanners", selection, new VulnerabilityScannersArgs(), options);
    }

    /**
     * Counts for each vulnerability severity from projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilitySeveritiesCount(Consumer<VulnerabilitySeveritiesCountCgBuilder> selection) {
        return $_field("vulnerabilitySeveritiesCount", new VulnerabilitySeveritiesCountCgBuilder(), selection);
    }

    /**
     * Counts for each vulnerability severity from projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilitySeveritiesCount(VulnerabilitySeveritiesCountCgBuilder selection) {
        return $_field("vulnerabilitySeveritiesCount", selection);
    }

    /**
     * Counts for each vulnerability severity from projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilitySeveritiesCount(Consumer<VulnerabilitySeveritiesCountCgBuilder> selection, Consumer<VulnerabilitySeveritiesCountArgs> options) {
        return $_field("vulnerabilitySeveritiesCount", new VulnerabilitySeveritiesCountCgBuilder(), selection, new VulnerabilitySeveritiesCountArgs(), options);
    }

    /**
     * Counts for each vulnerability severity from projects selected in Instance Security Dashboard.
     */
    public InstanceSecurityDashboardCgBuilder vulnerabilitySeveritiesCount(VulnerabilitySeveritiesCountCgBuilder selection, Consumer<VulnerabilitySeveritiesCountArgs> options) {
        return $_field("vulnerabilitySeveritiesCount", selection, new VulnerabilitySeveritiesCountArgs(), options);
    }

    /**
     * Arguments of <code>clusterAgents</code>. The required ones are always parameters of the method.
     */
    public static class ClusterAgentsArgs extends CgFieldBuilder<ClusterAgentsArgs> {

        public ClusterAgentsArgs $_addAllArgs() {
            $_arg("hasVulnerabilities");
            $_arg("hasRemoteDevelopmentAgentConfig");
            $_arg("hasWorkspacesAgentConfig");
            $_arg("hasRemoteDevelopmentEnabled");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns only cluster agents which have vulnerabilities.
         */
        public ClusterAgentsArgs hasVulnerabilities() {
            return $_arg("hasVulnerabilities");
        }

        /**
         * Returns only cluster agents which have vulnerabilities.
         */
        public ClusterAgentsArgs hasVulnerabilities(Consumer<CgArgBuilder> options) {
            return $_arg("hasVulnerabilities", options);
        }

        /**
         * Returns only cluster agents which have an associated remote development agent config. Deprecated in GitLab 17.10: Use has_workspaces_agent_config filter instead.
         *
         * @deprecated Use has_workspaces_agent_config filter instead. Deprecated in GitLab 17.10.
         */
        @Deprecated
        public ClusterAgentsArgs hasRemoteDevelopmentAgentConfig() {
            return $_arg("hasRemoteDevelopmentAgentConfig");
        }

        /**
         * Returns only cluster agents which have an associated remote development agent config. Deprecated in GitLab 17.10: Use has_workspaces_agent_config filter instead.
         *
         * @deprecated Use has_workspaces_agent_config filter instead. Deprecated in GitLab 17.10.
         */
        @Deprecated
        public ClusterAgentsArgs hasRemoteDevelopmentAgentConfig(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemoteDevelopmentAgentConfig", options);
        }

        /**
         * Returns only cluster agents which have an associated workspaces agent config.
         */
        public ClusterAgentsArgs hasWorkspacesAgentConfig() {
            return $_arg("hasWorkspacesAgentConfig");
        }

        /**
         * Returns only cluster agents which have an associated workspaces agent config.
         */
        public ClusterAgentsArgs hasWorkspacesAgentConfig(Consumer<CgArgBuilder> options) {
            return $_arg("hasWorkspacesAgentConfig", options);
        }

        /**
         * Returns only cluster agents which have been enabled with the remote development feature.
         */
        public ClusterAgentsArgs hasRemoteDevelopmentEnabled() {
            return $_arg("hasRemoteDevelopmentEnabled");
        }

        /**
         * Returns only cluster agents which have been enabled with the remote development feature.
         */
        public ClusterAgentsArgs hasRemoteDevelopmentEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemoteDevelopmentEnabled", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ClusterAgentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ClusterAgentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ClusterAgentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ClusterAgentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ClusterAgentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ClusterAgentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ClusterAgentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ClusterAgentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public ProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public ProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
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

    /**
     * Arguments of <code>vulnerabilityGrades</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityGradesArgs extends CgFieldBuilder<VulnerabilityGradesArgs> {

        public VulnerabilityGradesArgs $_addAllArgs() {
            $_arg("letterGrade");
            return this;
        }

        /**
         * Filter the response by given letter grade.
         */
        public VulnerabilityGradesArgs letterGrade() {
            return $_arg("letterGrade");
        }

        /**
         * Filter the response by given letter grade.
         */
        public VulnerabilityGradesArgs letterGrade(Consumer<CgArgBuilder> options) {
            return $_arg("letterGrade", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityScanners</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityScannersArgs extends CgFieldBuilder<VulnerabilityScannersArgs> {

        public VulnerabilityScannersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityScannersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityScannersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityScannersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityScannersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityScannersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityScannersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityScannersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityScannersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilitySeveritiesCount</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitySeveritiesCountArgs extends CgFieldBuilder<VulnerabilitySeveritiesCountArgs> {

        public VulnerabilitySeveritiesCountArgs $_addAllArgs() {
            $_arg("projectId");
            $_arg("reportType");
            $_arg("severity");
            $_arg("state");
            $_arg("owaspTopTen");
            $_arg("owaspTopTen2021");
            $_arg("owaspTopTen2025");
            $_arg("scanner");
            $_arg("scannerId");
            $_arg("hasIssues");
            $_arg("hasResolution");
            $_arg("hasAiResolution");
            $_arg("image");
            $_arg("clusterAgentId");
            $_arg("hasMergeRequest");
            $_arg("dismissalReason");
            $_arg("hasRemediations");
            $_arg("capped");
            $_arg("identifierName");
            $_arg("reachability");
            $_arg("validityCheck");
            $_arg("policyViolations");
            $_arg("policyAutoDismissed");
            $_arg("falsePositive");
            $_arg("trackedRefIds");
            $_arg("trackedRefsScope");
            $_arg("malware");
            $_arg("securityAttributesFilters");
            return this;
        }

        /**
         * Filter vulnerabilities by project.
         */
        public VulnerabilitySeveritiesCountArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Filter vulnerabilities by project.
         */
        public VulnerabilitySeveritiesCountArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Filter vulnerabilities by report type.
         */
        public VulnerabilitySeveritiesCountArgs reportType() {
            return $_arg("reportType");
        }

        /**
         * Filter vulnerabilities by report type.
         */
        public VulnerabilitySeveritiesCountArgs reportType(Consumer<CgArgBuilder> options) {
            return $_arg("reportType", options);
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitySeveritiesCountArgs severity() {
            return $_arg("severity");
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitySeveritiesCountArgs severity(Consumer<CgArgBuilder> options) {
            return $_arg("severity", options);
        }

        /**
         * Filter vulnerabilities by state.
         */
        public VulnerabilitySeveritiesCountArgs state() {
            return $_arg("state");
        }

        /**
         * Filter vulnerabilities by state.
         */
        public VulnerabilitySeveritiesCountArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2017 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 values.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen() {
            return $_arg("owaspTopTen");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2017 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 values.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2021 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2021 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.1: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen2021() {
            return $_arg("owaspTopTen2021");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2021 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2021 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.1: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen2021(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen2021", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2025 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2025 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 19.0: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen2025() {
            return $_arg("owaspTopTen2025");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2025 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2025 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 19.0: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen2025(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen2025", options);
        }

        /**
         * Filter vulnerabilities by scanner.
         */
        public VulnerabilitySeveritiesCountArgs scanner() {
            return $_arg("scanner");
        }

        /**
         * Filter vulnerabilities by scanner.
         */
        public VulnerabilitySeveritiesCountArgs scanner(Consumer<CgArgBuilder> options) {
            return $_arg("scanner", options);
        }

        /**
         * Filter vulnerabilities by scanner ID.
         */
        public VulnerabilitySeveritiesCountArgs scannerId() {
            return $_arg("scannerId");
        }

        /**
         * Filter vulnerabilities by scanner ID.
         */
        public VulnerabilitySeveritiesCountArgs scannerId(Consumer<CgArgBuilder> options) {
            return $_arg("scannerId", options);
        }

        /**
         * Filter vulnerabilities that do or do not have issues.
         */
        public VulnerabilitySeveritiesCountArgs hasIssues() {
            return $_arg("hasIssues");
        }

        /**
         * Filter vulnerabilities that do or do not have issues.
         */
        public VulnerabilitySeveritiesCountArgs hasIssues(Consumer<CgArgBuilder> options) {
            return $_arg("hasIssues", options);
        }

        /**
         * Filter vulnerabilities that do or do not have a resolution.
         */
        public VulnerabilitySeveritiesCountArgs hasResolution() {
            return $_arg("hasResolution");
        }

        /**
         * Filter vulnerabilities that do or do not have a resolution.
         */
        public VulnerabilitySeveritiesCountArgs hasResolution(Consumer<CgArgBuilder> options) {
            return $_arg("hasResolution", options);
        }

        /**
         * Filters vulnerabilities which can or can not be resolved by GitLab Duo Vulnerability Resolution.
         */
        public VulnerabilitySeveritiesCountArgs hasAiResolution() {
            return $_arg("hasAiResolution");
        }

        /**
         * Filters vulnerabilities which can or can not be resolved by GitLab Duo Vulnerability Resolution.
         */
        public VulnerabilitySeveritiesCountArgs hasAiResolution(Consumer<CgArgBuilder> options) {
            return $_arg("hasAiResolution", options);
        }

        /**
         * Filter vulnerabilities by location image. When this filter is present, the response only matches entries for a `reportType` that includes `container_scanning`, `cluster_image_scanning`.
         */
        public VulnerabilitySeveritiesCountArgs image() {
            return $_arg("image");
        }

        /**
         * Filter vulnerabilities by location image. When this filter is present, the response only matches entries for a `reportType` that includes `container_scanning`, `cluster_image_scanning`.
         */
        public VulnerabilitySeveritiesCountArgs image(Consumer<CgArgBuilder> options) {
            return $_arg("image", options);
        }

        /**
         * Filter vulnerabilities by `cluster_agent_id`. Vulnerabilities with a `reportType` of `cluster_image_scanning` are only included with this filter.
         */
        public VulnerabilitySeveritiesCountArgs clusterAgentId() {
            return $_arg("clusterAgentId");
        }

        /**
         * Filter vulnerabilities by `cluster_agent_id`. Vulnerabilities with a `reportType` of `cluster_image_scanning` are only included with this filter.
         */
        public VulnerabilitySeveritiesCountArgs clusterAgentId(Consumer<CgArgBuilder> options) {
            return $_arg("clusterAgentId", options);
        }

        /**
         * Filter vulnerabilities that do or do not have a merge request.
         */
        public VulnerabilitySeveritiesCountArgs hasMergeRequest() {
            return $_arg("hasMergeRequest");
        }

        /**
         * Filter vulnerabilities that do or do not have a merge request.
         */
        public VulnerabilitySeveritiesCountArgs hasMergeRequest(Consumer<CgArgBuilder> options) {
            return $_arg("hasMergeRequest", options);
        }

        /**
         * Filter by dismissal reason.
         */
        public VulnerabilitySeveritiesCountArgs dismissalReason() {
            return $_arg("dismissalReason");
        }

        /**
         * Filter by dismissal reason.
         */
        public VulnerabilitySeveritiesCountArgs dismissalReason(Consumer<CgArgBuilder> options) {
            return $_arg("dismissalReason", options);
        }

        /**
         * Filter vulnerabilities that do or do not have remediations.
         */
        public VulnerabilitySeveritiesCountArgs hasRemediations() {
            return $_arg("hasRemediations");
        }

        /**
         * Filter vulnerabilities that do or do not have remediations.
         */
        public VulnerabilitySeveritiesCountArgs hasRemediations(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemediations", options);
        }

        /**
         * Default value is false. When set to true, the count returned for each severity is capped at a maximum of 1001. Ignored when used along with any argument that requires advanced vulnerability management.
         */
        public VulnerabilitySeveritiesCountArgs capped() {
            return $_arg("capped");
        }

        /**
         * Default value is false. When set to true, the count returned for each severity is capped at a maximum of 1001. Ignored when used along with any argument that requires advanced vulnerability management.
         */
        public VulnerabilitySeveritiesCountArgs capped(Consumer<CgArgBuilder> options) {
            return $_arg("capped", options);
        }

        /**
         * Filter vulnerabilities by identifier name. Ignored when applied on instance security dashboard queries. Introduced in GitLab 17.7: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs identifierName() {
            return $_arg("identifierName");
        }

        /**
         * Filter vulnerabilities by identifier name. Ignored when applied on instance security dashboard queries. Introduced in GitLab 17.7: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs identifierName(Consumer<CgArgBuilder> options) {
            return $_arg("identifierName", options);
        }

        /**
         * Filter vulnerabilities by reachability. Introduced in GitLab 18.2: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs reachability() {
            return $_arg("reachability");
        }

        /**
         * Filter vulnerabilities by reachability. Introduced in GitLab 18.2: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs reachability(Consumer<CgArgBuilder> options) {
            return $_arg("reachability", options);
        }

        /**
         * Filter vulnerabilities by token status. Introduced in GitLab 18.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs validityCheck() {
            return $_arg("validityCheck");
        }

        /**
         * Filter vulnerabilities by token status. Introduced in GitLab 18.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs validityCheck(Consumer<CgArgBuilder> options) {
            return $_arg("validityCheck", options);
        }

        /**
         * Filter by security policy violations. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.6: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs policyViolations() {
            return $_arg("policyViolations");
        }

        /**
         * Filter by security policy violations. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.6: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs policyViolations(Consumer<CgArgBuilder> options) {
            return $_arg("policyViolations", options);
        }

        /**
         * Filter by policy auto dismissed. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs policyAutoDismissed() {
            return $_arg("policyAutoDismissed");
        }

        /**
         * Filter by policy auto dismissed. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs policyAutoDismissed(Consumer<CgArgBuilder> options) {
            return $_arg("policyAutoDismissed", options);
        }

        /**
         * Returns only the vulnerabilities with false positive flag. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs falsePositive() {
            return $_arg("falsePositive");
        }

        /**
         * Returns only the vulnerabilities with false positive flag. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs falsePositive(Consumer<CgArgBuilder> options) {
            return $_arg("falsePositive", options);
        }

        /**
         * Filter vulnerabilities by tracked ref IDs. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs trackedRefIds() {
            return $_arg("trackedRefIds");
        }

        /**
         * Filter vulnerabilities by tracked ref IDs. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs trackedRefIds(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefIds", options);
        }

        /**
         * Filter by tracked ref scope. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs trackedRefsScope() {
            return $_arg("trackedRefsScope");
        }

        /**
         * Filter by tracked ref scope. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs trackedRefsScope(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefsScope", options);
        }

        /**
         * Filter vulnerabilities by malware status. When true, returns only malware vulnerabilities (identified by GLAM-* identifiers). When false, returns only non-malware vulnerabilities. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public VulnerabilitySeveritiesCountArgs malware() {
            return $_arg("malware");
        }

        /**
         * Filter vulnerabilities by malware status. When true, returns only malware vulnerabilities (identified by GLAM-* identifiers). When false, returns only non-malware vulnerabilities. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public VulnerabilitySeveritiesCountArgs malware(Consumer<CgArgBuilder> options) {
            return $_arg("malware", options);
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs securityAttributesFilters() {
            return $_arg("securityAttributesFilters");
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs securityAttributesFilters(Consumer<AttributeFilterInputCgBuilder> selection) {
            return $_arg("securityAttributesFilters", new AttributeFilterInputCgBuilder(), selection);
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs securityAttributesFilters(Consumer<AttributeFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("securityAttributesFilters", new AttributeFilterInputCgBuilder(), selection, options);
        }
    }
}
