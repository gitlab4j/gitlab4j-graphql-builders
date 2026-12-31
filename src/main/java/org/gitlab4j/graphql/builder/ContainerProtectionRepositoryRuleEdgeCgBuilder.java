package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ContainerProtectionRepositoryRuleEdgeCgBuilder extends CgTypeBuilder<ContainerProtectionRepositoryRuleEdgeCgBuilder> {

    public ContainerProtectionRepositoryRuleEdgeCgBuilder() {
        super("ContainerProtectionRepositoryRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerProtectionRepositoryRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerProtectionRepositoryRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerProtectionRepositoryRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerProtectionRepositoryRuleEdgeCgBuilder node(Consumer<ContainerProtectionRepositoryRuleCgBuilder> selection) {
        return $_field("node", new ContainerProtectionRepositoryRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerProtectionRepositoryRuleEdgeCgBuilder node(ContainerProtectionRepositoryRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerProtectionRepositoryRuleEdgeCgBuilder node(Consumer<ContainerProtectionRepositoryRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ContainerProtectionRepositoryRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerProtectionRepositoryRuleEdgeCgBuilder node(ContainerProtectionRepositoryRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
