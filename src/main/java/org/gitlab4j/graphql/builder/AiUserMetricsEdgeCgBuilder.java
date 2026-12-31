package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiUserMetricsEdgeCgBuilder extends CgTypeBuilder<AiUserMetricsEdgeCgBuilder> {

    public AiUserMetricsEdgeCgBuilder() {
        super("AiUserMetricsEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiUserMetricsEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiUserMetricsEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiUserMetricsEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiUserMetricsEdgeCgBuilder node(Consumer<AiUserMetricsCgBuilder> selection) {
        return $_field("node", new AiUserMetricsCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiUserMetricsEdgeCgBuilder node(AiUserMetricsCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiUserMetricsEdgeCgBuilder node(Consumer<AiUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiUserMetricsEdgeCgBuilder node(AiUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
