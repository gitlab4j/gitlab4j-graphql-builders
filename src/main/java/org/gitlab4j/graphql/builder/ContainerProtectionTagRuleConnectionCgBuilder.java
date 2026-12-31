package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ContainerProtectionTagRule.
 */
public class ContainerProtectionTagRuleConnectionCgBuilder extends CgTypeBuilder<ContainerProtectionTagRuleConnectionCgBuilder> {

    public ContainerProtectionTagRuleConnectionCgBuilder() {
        super("ContainerProtectionTagRuleConnection");
    }

    /**
     * A list of edges.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder edges(Consumer<ContainerProtectionTagRuleEdgeCgBuilder> selection) {
        return $_field("edges", new ContainerProtectionTagRuleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder edges(ContainerProtectionTagRuleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder edges(Consumer<ContainerProtectionTagRuleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ContainerProtectionTagRuleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder edges(ContainerProtectionTagRuleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder nodes(Consumer<ContainerProtectionTagRuleCgBuilder> selection) {
        return $_field("nodes", new ContainerProtectionTagRuleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder nodes(ContainerProtectionTagRuleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder nodes(Consumer<ContainerProtectionTagRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ContainerProtectionTagRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder nodes(ContainerProtectionTagRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerProtectionTagRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
