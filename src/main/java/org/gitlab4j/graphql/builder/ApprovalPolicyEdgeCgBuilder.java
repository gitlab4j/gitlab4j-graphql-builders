package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ApprovalPolicyEdgeCgBuilder extends CgTypeBuilder<ApprovalPolicyEdgeCgBuilder> {

    public ApprovalPolicyEdgeCgBuilder() {
        super("ApprovalPolicyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApprovalPolicyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ApprovalPolicyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ApprovalPolicyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ApprovalPolicyEdgeCgBuilder node(Consumer<ApprovalPolicyCgBuilder> selection) {
        return $_field("node", new ApprovalPolicyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ApprovalPolicyEdgeCgBuilder node(ApprovalPolicyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ApprovalPolicyEdgeCgBuilder node(Consumer<ApprovalPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ApprovalPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ApprovalPolicyEdgeCgBuilder node(ApprovalPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
