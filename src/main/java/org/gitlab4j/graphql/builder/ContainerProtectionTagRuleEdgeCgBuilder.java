package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ContainerProtectionTagRuleEdgeCgBuilder extends CgTypeBuilder<ContainerProtectionTagRuleEdgeCgBuilder> {

    public ContainerProtectionTagRuleEdgeCgBuilder() {
        super("ContainerProtectionTagRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerProtectionTagRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerProtectionTagRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerProtectionTagRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerProtectionTagRuleEdgeCgBuilder node(Consumer<ContainerProtectionTagRuleCgBuilder> selection) {
        return $_field("node", new ContainerProtectionTagRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerProtectionTagRuleEdgeCgBuilder node(ContainerProtectionTagRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerProtectionTagRuleEdgeCgBuilder node(Consumer<ContainerProtectionTagRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ContainerProtectionTagRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerProtectionTagRuleEdgeCgBuilder node(ContainerProtectionTagRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
