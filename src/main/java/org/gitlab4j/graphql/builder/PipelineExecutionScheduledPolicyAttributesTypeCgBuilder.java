package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents policy fields related to the pipeline execution scheduled policy.
 */
public class PipelineExecutionScheduledPolicyAttributesTypeCgBuilder extends CgTypeBuilder<PipelineExecutionScheduledPolicyAttributesTypeCgBuilder> {

    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder() {
        super("PipelineExecutionScheduledPolicyAttributesType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder $_addAllFields() {
        $_field("policyBlobFilePath");
        $_field("warnings");
        return this;
    }

    /**
     * Path to the policy file in the project.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder policyBlobFilePath() {
        return $_field("policyBlobFilePath");
    }

    /**
     * Path to the policy file in the project.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder policyBlobFilePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyBlobFilePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time window in seconds from the first schedule of the policy. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder scheduleTimeWindowSeconds() {
        return $_field("scheduleTimeWindowSeconds");
    }

    /**
     * Time window in seconds from the first schedule of the policy. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder scheduleTimeWindowSeconds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scheduleTimeWindowSeconds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Warnings associated with the policy.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder warnings() {
        return $_field("warnings");
    }

    /**
     * Warnings associated with the policy.
     */
    public PipelineExecutionScheduledPolicyAttributesTypeCgBuilder warnings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new CgFieldBuilder.WithoutArgs(), options);
    }
}
