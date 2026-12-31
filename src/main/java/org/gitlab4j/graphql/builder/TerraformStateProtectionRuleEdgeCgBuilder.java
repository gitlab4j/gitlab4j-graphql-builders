package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class TerraformStateProtectionRuleEdgeCgBuilder extends CgTypeBuilder<TerraformStateProtectionRuleEdgeCgBuilder> {

    public TerraformStateProtectionRuleEdgeCgBuilder() {
        super("TerraformStateProtectionRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformStateProtectionRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public TerraformStateProtectionRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public TerraformStateProtectionRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateProtectionRuleEdgeCgBuilder node(Consumer<TerraformStateProtectionRuleCgBuilder> selection) {
        return $_field("node", new TerraformStateProtectionRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateProtectionRuleEdgeCgBuilder node(TerraformStateProtectionRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateProtectionRuleEdgeCgBuilder node(Consumer<TerraformStateProtectionRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new TerraformStateProtectionRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateProtectionRuleEdgeCgBuilder node(TerraformStateProtectionRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
