package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiToolRuleEdgeCgBuilder extends CgTypeBuilder<AiToolRuleEdgeCgBuilder> {

    public AiToolRuleEdgeCgBuilder() {
        super("AiToolRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiToolRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiToolRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiToolRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiToolRuleEdgeCgBuilder node(Consumer<AiToolRuleCgBuilder> selection) {
        return $_field("node", new AiToolRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiToolRuleEdgeCgBuilder node(AiToolRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiToolRuleEdgeCgBuilder node(Consumer<AiToolRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiToolRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiToolRuleEdgeCgBuilder node(AiToolRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
