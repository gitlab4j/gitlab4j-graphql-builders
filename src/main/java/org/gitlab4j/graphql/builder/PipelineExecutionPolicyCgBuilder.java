package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the pipeline execution policy
 */
public class PipelineExecutionPolicyCgBuilder extends CgTypeBuilder<PipelineExecutionPolicyCgBuilder> {

    public PipelineExecutionPolicyCgBuilder() {
        super("PipelineExecutionPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineExecutionPolicyCgBuilder $_addAllFields() {
        $_field("description");
        $_field("editPath");
        $_field("enabled");
        $_field("name");
        $_field("policyBlobFilePath");
        $_field("updatedAt");
        $_field("warnings");
        $_field("yaml");
        return this;
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public PipelineExecutionPolicyCgBuilder csp() {
        return $_field("csp");
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public PipelineExecutionPolicyCgBuilder csp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("csp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the policy.
     */
    public PipelineExecutionPolicyCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the policy.
     */
    public PipelineExecutionPolicyCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of policy edit page.
     */
    public PipelineExecutionPolicyCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * URL of policy edit page.
     */
    public PipelineExecutionPolicyCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public PipelineExecutionPolicyCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public PipelineExecutionPolicyCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PipelineExecutionPolicyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PipelineExecutionPolicyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the policy.
     */
    public PipelineExecutionPolicyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the policy.
     */
    public PipelineExecutionPolicyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the policy file in the project.
     */
    public PipelineExecutionPolicyCgBuilder policyBlobFilePath() {
        return $_field("policyBlobFilePath");
    }

    /**
     * Path to the policy file in the project.
     */
    public PipelineExecutionPolicyCgBuilder policyBlobFilePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyBlobFilePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PipelineExecutionPolicyCgBuilder policyConfigurationId() {
        return $_field("policyConfigurationId");
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PipelineExecutionPolicyCgBuilder policyConfigurationId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyConfigurationId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public PipelineExecutionPolicyCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection);
    }

    /**
     * Scope of the policy.
     */
    public PipelineExecutionPolicyCgBuilder policyScope(PolicyScopeCgBuilder selection) {
        return $_field("policyScope", selection);
    }

    /**
     * Scope of the policy.
     */
    public PipelineExecutionPolicyCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public PipelineExecutionPolicyCgBuilder policyScope(PolicyScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionPolicyCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionPolicyCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionPolicyCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionPolicyCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public PipelineExecutionPolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public PipelineExecutionPolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Warnings associated with the policy.
     */
    public PipelineExecutionPolicyCgBuilder warnings() {
        return $_field("warnings");
    }

    /**
     * Warnings associated with the policy.
     */
    public PipelineExecutionPolicyCgBuilder warnings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * YAML definition of the policy.
     */
    public PipelineExecutionPolicyCgBuilder yaml() {
        return $_field("yaml");
    }

    /**
     * YAML definition of the policy.
     */
    public PipelineExecutionPolicyCgBuilder yaml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yaml", new CgFieldBuilder.WithoutArgs(), options);
    }
}
