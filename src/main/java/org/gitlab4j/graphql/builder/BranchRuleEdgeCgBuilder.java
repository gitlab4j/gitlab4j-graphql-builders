package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class BranchRuleEdgeCgBuilder extends CgTypeBuilder<BranchRuleEdgeCgBuilder> {

    public BranchRuleEdgeCgBuilder() {
        super("BranchRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BranchRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public BranchRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public BranchRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public BranchRuleEdgeCgBuilder node(Consumer<BranchRuleCgBuilder> selection) {
        return $_field("node", new BranchRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public BranchRuleEdgeCgBuilder node(BranchRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public BranchRuleEdgeCgBuilder node(Consumer<BranchRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new BranchRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public BranchRuleEdgeCgBuilder node(BranchRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
