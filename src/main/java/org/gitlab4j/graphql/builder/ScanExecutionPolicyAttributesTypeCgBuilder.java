package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents policy fields related to the scan execution policy.
 */
public class ScanExecutionPolicyAttributesTypeCgBuilder extends CgTypeBuilder<ScanExecutionPolicyAttributesTypeCgBuilder> {

    public ScanExecutionPolicyAttributesTypeCgBuilder() {
        super("ScanExecutionPolicyAttributesType");
    }

    /**
     * All deprecated properties in the policy. Introduced in GitLab 17.3: Status: Experiment.
     */
    public ScanExecutionPolicyAttributesTypeCgBuilder deprecatedProperties() {
        return $_field("deprecatedProperties");
    }

    /**
     * All deprecated properties in the policy. Introduced in GitLab 17.3: Status: Experiment.
     */
    public ScanExecutionPolicyAttributesTypeCgBuilder deprecatedProperties(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deprecatedProperties", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ScanExecutionPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ScanExecutionPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ScanExecutionPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ScanExecutionPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
