package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents policy fields related to the pipeline execution policy.
 */
public class PipelineExecutionPolicyAttributesTypeCgBuilder extends CgTypeBuilder<PipelineExecutionPolicyAttributesTypeCgBuilder> {

    public PipelineExecutionPolicyAttributesTypeCgBuilder() {
        super("PipelineExecutionPolicyAttributesType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder $_addAllFields() {
        $_field("policyBlobFilePath");
        $_field("warnings");
        return this;
    }

    /**
     * Path to the policy file in the project.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder policyBlobFilePath() {
        return $_field("policyBlobFilePath");
    }

    /**
     * Path to the policy file in the project.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder policyBlobFilePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyBlobFilePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Warnings associated with the policy.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder warnings() {
        return $_field("warnings");
    }

    /**
     * Warnings associated with the policy.
     */
    public PipelineExecutionPolicyAttributesTypeCgBuilder warnings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new CgFieldBuilder.WithoutArgs(), options);
    }
}
