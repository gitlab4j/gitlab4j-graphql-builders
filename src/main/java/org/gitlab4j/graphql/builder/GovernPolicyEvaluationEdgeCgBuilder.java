package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GovernPolicyEvaluationEdgeCgBuilder extends CgTypeBuilder<GovernPolicyEvaluationEdgeCgBuilder> {

    public GovernPolicyEvaluationEdgeCgBuilder() {
        super("GovernPolicyEvaluationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GovernPolicyEvaluationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GovernPolicyEvaluationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GovernPolicyEvaluationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GovernPolicyEvaluationEdgeCgBuilder node(Consumer<GovernPolicyEvaluationCgBuilder> selection) {
        return $_field("node", new GovernPolicyEvaluationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GovernPolicyEvaluationEdgeCgBuilder node(GovernPolicyEvaluationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GovernPolicyEvaluationEdgeCgBuilder node(Consumer<GovernPolicyEvaluationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GovernPolicyEvaluationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GovernPolicyEvaluationEdgeCgBuilder node(GovernPolicyEvaluationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
