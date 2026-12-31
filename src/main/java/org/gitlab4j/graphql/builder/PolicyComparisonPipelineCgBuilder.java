package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the source and target pipelines used for comparison in the policy evaluation.
 */
public class PolicyComparisonPipelineCgBuilder extends CgTypeBuilder<PolicyComparisonPipelineCgBuilder> {

    public PolicyComparisonPipelineCgBuilder() {
        super("PolicyComparisonPipeline");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyComparisonPipelineCgBuilder $_addAllFields() {
        $_field("reportType");
        $_field("source");
        $_field("target");
        return this;
    }

    /**
     * Represents the report_type for which the pipeline IDs were evaluated.
     */
    public PolicyComparisonPipelineCgBuilder reportType() {
        return $_field("reportType");
    }

    /**
     * Represents the report_type for which the pipeline IDs were evaluated.
     */
    public PolicyComparisonPipelineCgBuilder reportType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the list of pipeline GIDs for the source branch.
     */
    public PolicyComparisonPipelineCgBuilder source() {
        return $_field("source");
    }

    /**
     * Represents the list of pipeline GIDs for the source branch.
     */
    public PolicyComparisonPipelineCgBuilder source(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the list of pipeline GIDs for the target branch.
     */
    public PolicyComparisonPipelineCgBuilder target() {
        return $_field("target");
    }

    /**
     * Represents the list of pipeline GIDs for the target branch.
     */
    public PolicyComparisonPipelineCgBuilder target(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", new CgFieldBuilder.WithoutArgs(), options);
    }
}
