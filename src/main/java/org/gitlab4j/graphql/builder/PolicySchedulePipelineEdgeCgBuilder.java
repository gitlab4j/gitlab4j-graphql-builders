package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PolicySchedulePipelineEdgeCgBuilder extends CgTypeBuilder<PolicySchedulePipelineEdgeCgBuilder> {

    public PolicySchedulePipelineEdgeCgBuilder() {
        super("PolicySchedulePipelineEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicySchedulePipelineEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PolicySchedulePipelineEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PolicySchedulePipelineEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PolicySchedulePipelineEdgeCgBuilder node(Consumer<PolicySchedulePipelineCgBuilder> selection) {
        return $_field("node", new PolicySchedulePipelineCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PolicySchedulePipelineEdgeCgBuilder node(PolicySchedulePipelineCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PolicySchedulePipelineEdgeCgBuilder node(Consumer<PolicySchedulePipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PolicySchedulePipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PolicySchedulePipelineEdgeCgBuilder node(PolicySchedulePipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
