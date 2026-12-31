package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProtectedEnvironmentApprovalRuleEdgeCgBuilder extends CgTypeBuilder<ProtectedEnvironmentApprovalRuleEdgeCgBuilder> {

    public ProtectedEnvironmentApprovalRuleEdgeCgBuilder() {
        super("ProtectedEnvironmentApprovalRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProtectedEnvironmentApprovalRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProtectedEnvironmentApprovalRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProtectedEnvironmentApprovalRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentApprovalRuleEdgeCgBuilder node(Consumer<ProtectedEnvironmentApprovalRuleCgBuilder> selection) {
        return $_field("node", new ProtectedEnvironmentApprovalRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentApprovalRuleEdgeCgBuilder node(ProtectedEnvironmentApprovalRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentApprovalRuleEdgeCgBuilder node(Consumer<ProtectedEnvironmentApprovalRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProtectedEnvironmentApprovalRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentApprovalRuleEdgeCgBuilder node(ProtectedEnvironmentApprovalRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
