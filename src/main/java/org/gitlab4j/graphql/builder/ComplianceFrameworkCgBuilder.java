package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a ComplianceFramework associated with a Project
 */
public class ComplianceFrameworkCgBuilder extends CgTypeBuilder<ComplianceFrameworkCgBuilder> {

    public ComplianceFrameworkCgBuilder() {
        super("ComplianceFramework");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworkCgBuilder $_addAllFields() {
        $_field("color");
        $_field("default");
        $_field("description");
        $_field("editPath");
        $_field("id");
        $_field("name");
        $_field("namespaceId");
        $_field("updatedAt");
        return this;
    }

    /**
     * Approval Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder approvalPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection) {
        return $_field("approvalPolicies", new ScanResultPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Approval Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder approvalPolicies(ScanResultPolicyConnectionCgBuilder selection) {
        return $_field("approvalPolicies", selection);
    }

    /**
     * Approval Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder approvalPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection, Consumer<ApprovalPoliciesArgs> options) {
        return $_field("approvalPolicies", new ScanResultPolicyConnectionCgBuilder(), selection, new ApprovalPoliciesArgs(), options);
    }

    /**
     * Approval Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder approvalPolicies(ScanResultPolicyConnectionCgBuilder selection, Consumer<ApprovalPoliciesArgs> options) {
        return $_field("approvalPolicies", selection, new ApprovalPoliciesArgs(), options);
    }

    /**
     * Hexadecimal representation of compliance framework's label color.
     */
    public ComplianceFrameworkCgBuilder color() {
        return $_field("color");
    }

    /**
     * Hexadecimal representation of compliance framework's label color.
     */
    public ComplianceFrameworkCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance requirements of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder complianceRequirements(Consumer<ComplianceRequirementConnectionCgBuilder> selection) {
        return $_field("complianceRequirements", new ComplianceRequirementConnectionCgBuilder(), selection);
    }

    /**
     * Compliance requirements of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder complianceRequirements(ComplianceRequirementConnectionCgBuilder selection) {
        return $_field("complianceRequirements", selection);
    }

    /**
     * Compliance requirements of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder complianceRequirements(Consumer<ComplianceRequirementConnectionCgBuilder> selection, Consumer<ComplianceRequirementsArgs> options) {
        return $_field("complianceRequirements", new ComplianceRequirementConnectionCgBuilder(), selection, new ComplianceRequirementsArgs(), options);
    }

    /**
     * Compliance requirements of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder complianceRequirements(ComplianceRequirementConnectionCgBuilder selection, Consumer<ComplianceRequirementsArgs> options) {
        return $_field("complianceRequirements", selection, new ComplianceRequirementsArgs(), options);
    }

    /**
     * Default compliance framework for the group.
     */
    public ComplianceFrameworkCgBuilder default_() {
        return $_field("default");
    }

    /**
     * Default compliance framework for the group.
     */
    public ComplianceFrameworkCgBuilder default_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("default", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web UI path to edit the compliance framework.
     */
    public ComplianceFrameworkCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Web UI path to edit the compliance framework.
     */
    public ComplianceFrameworkCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance framework ID.
     */
    public ComplianceFrameworkCgBuilder id() {
        return $_field("id");
    }

    /**
     * Compliance framework ID.
     */
    public ComplianceFrameworkCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace ID.
     */
    public ComplianceFrameworkCgBuilder namespaceId() {
        return $_field("namespaceId");
    }

    /**
     * Namespace ID.
     */
    public ComplianceFrameworkCgBuilder namespaceId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the compliance pipeline configuration stored in a project repository, such as `.gitlab/.compliance-gitlab-ci.yml@compliance/hipaa`. Ultimate only. Deprecated in GitLab 17.4: Use pipeline execution policies instead.
     *
     * @deprecated Use pipeline execution policies instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public ComplianceFrameworkCgBuilder pipelineConfigurationFullPath() {
        return $_field("pipelineConfigurationFullPath");
    }

    /**
     * Full path of the compliance pipeline configuration stored in a project repository, such as `.gitlab/.compliance-gitlab-ci.yml@compliance/hipaa`. Ultimate only. Deprecated in GitLab 17.4: Use pipeline execution policies instead.
     *
     * @deprecated Use pipeline execution policies instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public ComplianceFrameworkCgBuilder pipelineConfigurationFullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineConfigurationFullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline Execution Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder pipelineExecutionPolicies(Consumer<PipelineExecutionPolicyConnectionCgBuilder> selection) {
        return $_field("pipelineExecutionPolicies", new PipelineExecutionPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline Execution Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder pipelineExecutionPolicies(PipelineExecutionPolicyConnectionCgBuilder selection) {
        return $_field("pipelineExecutionPolicies", selection);
    }

    /**
     * Pipeline Execution Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder pipelineExecutionPolicies(Consumer<PipelineExecutionPolicyConnectionCgBuilder> selection, Consumer<PipelineExecutionPoliciesArgs> options) {
        return $_field("pipelineExecutionPolicies", new PipelineExecutionPolicyConnectionCgBuilder(), selection, new PipelineExecutionPoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder pipelineExecutionPolicies(PipelineExecutionPolicyConnectionCgBuilder selection, Consumer<PipelineExecutionPoliciesArgs> options) {
        return $_field("pipelineExecutionPolicies", selection, new PipelineExecutionPoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Schedule Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder pipelineExecutionSchedulePolicies(Consumer<PipelineExecutionSchedulePolicyConnectionCgBuilder> selection) {
        return $_field("pipelineExecutionSchedulePolicies", new PipelineExecutionSchedulePolicyConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline Execution Schedule Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder pipelineExecutionSchedulePolicies(PipelineExecutionSchedulePolicyConnectionCgBuilder selection) {
        return $_field("pipelineExecutionSchedulePolicies", selection);
    }

    /**
     * Pipeline Execution Schedule Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder pipelineExecutionSchedulePolicies(Consumer<PipelineExecutionSchedulePolicyConnectionCgBuilder> selection, Consumer<PipelineExecutionSchedulePoliciesArgs> options) {
        return $_field("pipelineExecutionSchedulePolicies", new PipelineExecutionSchedulePolicyConnectionCgBuilder(), selection, new PipelineExecutionSchedulePoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Schedule Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder pipelineExecutionSchedulePolicies(PipelineExecutionSchedulePolicyConnectionCgBuilder selection, Consumer<PipelineExecutionSchedulePoliciesArgs> options) {
        return $_field("pipelineExecutionSchedulePolicies", selection, new PipelineExecutionSchedulePoliciesArgs(), options);
    }

    /**
     * Projects associated with the compliance framework.
     */
    public ComplianceFrameworkCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects associated with the compliance framework.
     */
    public ComplianceFrameworkCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Projects associated with the compliance framework.
     */
    public ComplianceFrameworkCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Projects associated with the compliance framework.
     */
    public ComplianceFrameworkCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Scan Execution Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder scanExecutionPolicies(Consumer<ScanExecutionPolicyConnectionCgBuilder> selection) {
        return $_field("scanExecutionPolicies", new ScanExecutionPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Scan Execution Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder scanExecutionPolicies(ScanExecutionPolicyConnectionCgBuilder selection) {
        return $_field("scanExecutionPolicies", selection);
    }

    /**
     * Scan Execution Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder scanExecutionPolicies(Consumer<ScanExecutionPolicyConnectionCgBuilder> selection, Consumer<ScanExecutionPoliciesArgs> options) {
        return $_field("scanExecutionPolicies", new ScanExecutionPolicyConnectionCgBuilder(), selection, new ScanExecutionPoliciesArgs(), options);
    }

    /**
     * Scan Execution Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder scanExecutionPolicies(ScanExecutionPolicyConnectionCgBuilder selection, Consumer<ScanExecutionPoliciesArgs> options) {
        return $_field("scanExecutionPolicies", selection, new ScanExecutionPoliciesArgs(), options);
    }

    /**
     * Scan Result Policies of the compliance framework. Deprecated in GitLab 19.0: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 19.0.
     */
    @Deprecated
    public ComplianceFrameworkCgBuilder scanResultPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection) {
        return $_field("scanResultPolicies", new ScanResultPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Scan Result Policies of the compliance framework. Deprecated in GitLab 19.0: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 19.0.
     */
    @Deprecated
    public ComplianceFrameworkCgBuilder scanResultPolicies(ScanResultPolicyConnectionCgBuilder selection) {
        return $_field("scanResultPolicies", selection);
    }

    /**
     * Scan Result Policies of the compliance framework. Deprecated in GitLab 19.0: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 19.0.
     */
    @Deprecated
    public ComplianceFrameworkCgBuilder scanResultPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection, Consumer<ScanResultPoliciesArgs> options) {
        return $_field("scanResultPolicies", new ScanResultPolicyConnectionCgBuilder(), selection, new ScanResultPoliciesArgs(), options);
    }

    /**
     * Scan Result Policies of the compliance framework. Deprecated in GitLab 19.0: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 19.0.
     */
    @Deprecated
    public ComplianceFrameworkCgBuilder scanResultPolicies(ScanResultPolicyConnectionCgBuilder selection, Consumer<ScanResultPoliciesArgs> options) {
        return $_field("scanResultPolicies", selection, new ScanResultPoliciesArgs(), options);
    }

    /**
     * All security policies scoped to the compliance framework.
     */
    public ComplianceFrameworkCgBuilder securityPolicies(Consumer<ComplianceFrameworkPolicySummaryConnectionCgBuilder> selection) {
        return $_field("securityPolicies", new ComplianceFrameworkPolicySummaryConnectionCgBuilder(), selection);
    }

    /**
     * All security policies scoped to the compliance framework.
     */
    public ComplianceFrameworkCgBuilder securityPolicies(ComplianceFrameworkPolicySummaryConnectionCgBuilder selection) {
        return $_field("securityPolicies", selection);
    }

    /**
     * All security policies scoped to the compliance framework.
     */
    public ComplianceFrameworkCgBuilder securityPolicies(Consumer<ComplianceFrameworkPolicySummaryConnectionCgBuilder> selection, Consumer<SecurityPoliciesArgs> options) {
        return $_field("securityPolicies", new ComplianceFrameworkPolicySummaryConnectionCgBuilder(), selection, new SecurityPoliciesArgs(), options);
    }

    /**
     * All security policies scoped to the compliance framework.
     */
    public ComplianceFrameworkCgBuilder securityPolicies(ComplianceFrameworkPolicySummaryConnectionCgBuilder selection, Consumer<SecurityPoliciesArgs> options) {
        return $_field("securityPolicies", selection, new SecurityPoliciesArgs(), options);
    }

    /**
     * Timestamp of when the compliance framework was last updated.
     */
    public ComplianceFrameworkCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the compliance framework was last updated.
     */
    public ComplianceFrameworkCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability Management Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder vulnerabilityManagementPolicies(Consumer<VulnerabilityManagementPolicyConnectionCgBuilder> selection) {
        return $_field("vulnerabilityManagementPolicies", new VulnerabilityManagementPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability Management Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder vulnerabilityManagementPolicies(VulnerabilityManagementPolicyConnectionCgBuilder selection) {
        return $_field("vulnerabilityManagementPolicies", selection);
    }

    /**
     * Vulnerability Management Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder vulnerabilityManagementPolicies(Consumer<VulnerabilityManagementPolicyConnectionCgBuilder> selection, Consumer<VulnerabilityManagementPoliciesArgs> options) {
        return $_field("vulnerabilityManagementPolicies", new VulnerabilityManagementPolicyConnectionCgBuilder(), selection, new VulnerabilityManagementPoliciesArgs(), options);
    }

    /**
     * Vulnerability Management Policies of the compliance framework.
     */
    public ComplianceFrameworkCgBuilder vulnerabilityManagementPolicies(VulnerabilityManagementPolicyConnectionCgBuilder selection, Consumer<VulnerabilityManagementPoliciesArgs> options) {
        return $_field("vulnerabilityManagementPolicies", selection, new VulnerabilityManagementPoliciesArgs(), options);
    }

    /**
     * Arguments of <code>approvalPolicies</code>. The required ones are always parameters of the method.
     */
    public static class ApprovalPoliciesArgs extends CgFieldBuilder<ApprovalPoliciesArgs> {

        public ApprovalPoliciesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovalPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovalPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovalPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovalPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovalPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovalPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovalPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovalPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>complianceRequirements</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceRequirementsArgs extends CgFieldBuilder<ComplianceRequirementsArgs> {

        public ComplianceRequirementsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceRequirementsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceRequirementsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceRequirementsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceRequirementsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceRequirementsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceRequirementsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceRequirementsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceRequirementsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipelineExecutionPolicies</code>. The required ones are always parameters of the method.
     */
    public static class PipelineExecutionPoliciesArgs extends CgFieldBuilder<PipelineExecutionPoliciesArgs> {

        public PipelineExecutionPoliciesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineExecutionPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineExecutionPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineExecutionPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineExecutionPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineExecutionPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineExecutionPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineExecutionPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineExecutionPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipelineExecutionSchedulePolicies</code>. The required ones are always parameters of the method.
     */
    public static class PipelineExecutionSchedulePoliciesArgs extends CgFieldBuilder<PipelineExecutionSchedulePoliciesArgs> {

        public PipelineExecutionSchedulePoliciesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineExecutionSchedulePoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineExecutionSchedulePoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineExecutionSchedulePoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineExecutionSchedulePoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineExecutionSchedulePoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineExecutionSchedulePoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineExecutionSchedulePoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineExecutionSchedulePoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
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

    /**
     * Arguments of <code>scanExecutionPolicies</code>. The required ones are always parameters of the method.
     */
    public static class ScanExecutionPoliciesArgs extends CgFieldBuilder<ScanExecutionPoliciesArgs> {

        public ScanExecutionPoliciesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScanExecutionPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScanExecutionPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScanExecutionPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScanExecutionPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScanExecutionPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScanExecutionPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScanExecutionPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScanExecutionPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>scanResultPolicies</code>. The required ones are always parameters of the method.
     */
    public static class ScanResultPoliciesArgs extends CgFieldBuilder<ScanResultPoliciesArgs> {

        public ScanResultPoliciesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScanResultPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScanResultPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScanResultPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScanResultPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScanResultPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScanResultPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScanResultPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScanResultPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityPolicies</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPoliciesArgs extends CgFieldBuilder<SecurityPoliciesArgs> {

        public SecurityPoliciesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityManagementPolicies</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityManagementPoliciesArgs extends CgFieldBuilder<VulnerabilityManagementPoliciesArgs> {

        public VulnerabilityManagementPoliciesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityManagementPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityManagementPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityManagementPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityManagementPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityManagementPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityManagementPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityManagementPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityManagementPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
