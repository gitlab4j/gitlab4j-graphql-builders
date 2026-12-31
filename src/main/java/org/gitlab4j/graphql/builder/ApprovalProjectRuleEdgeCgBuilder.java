package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ApprovalProjectRuleEdgeCgBuilder extends CgTypeBuilder<ApprovalProjectRuleEdgeCgBuilder> {

    public ApprovalProjectRuleEdgeCgBuilder() {
        super("ApprovalProjectRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApprovalProjectRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ApprovalProjectRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ApprovalProjectRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ApprovalProjectRuleEdgeCgBuilder node(Consumer<ApprovalProjectRuleCgBuilder> selection) {
        return $_field("node", new ApprovalProjectRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ApprovalProjectRuleEdgeCgBuilder node(ApprovalProjectRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ApprovalProjectRuleEdgeCgBuilder node(Consumer<ApprovalProjectRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ApprovalProjectRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ApprovalProjectRuleEdgeCgBuilder node(ApprovalProjectRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
