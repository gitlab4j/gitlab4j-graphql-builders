package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GovernPolicyEdgeCgBuilder extends CgTypeBuilder<GovernPolicyEdgeCgBuilder> {

    public GovernPolicyEdgeCgBuilder() {
        super("GovernPolicyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GovernPolicyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GovernPolicyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GovernPolicyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GovernPolicyEdgeCgBuilder node(Consumer<GovernPolicyCgBuilder> selection) {
        return $_field("node", new GovernPolicyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GovernPolicyEdgeCgBuilder node(GovernPolicyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GovernPolicyEdgeCgBuilder node(Consumer<GovernPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GovernPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GovernPolicyEdgeCgBuilder node(GovernPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
