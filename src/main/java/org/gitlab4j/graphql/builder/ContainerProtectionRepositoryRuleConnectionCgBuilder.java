package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ContainerProtectionRepositoryRule.
 */
public class ContainerProtectionRepositoryRuleConnectionCgBuilder extends CgTypeBuilder<ContainerProtectionRepositoryRuleConnectionCgBuilder> {

    public ContainerProtectionRepositoryRuleConnectionCgBuilder() {
        super("ContainerProtectionRepositoryRuleConnection");
    }

    /**
     * A list of edges.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder edges(Consumer<ContainerProtectionRepositoryRuleEdgeCgBuilder> selection) {
        return $_field("edges", new ContainerProtectionRepositoryRuleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder edges(ContainerProtectionRepositoryRuleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder edges(Consumer<ContainerProtectionRepositoryRuleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ContainerProtectionRepositoryRuleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder edges(ContainerProtectionRepositoryRuleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder nodes(Consumer<ContainerProtectionRepositoryRuleCgBuilder> selection) {
        return $_field("nodes", new ContainerProtectionRepositoryRuleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder nodes(ContainerProtectionRepositoryRuleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder nodes(Consumer<ContainerProtectionRepositoryRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ContainerProtectionRepositoryRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder nodes(ContainerProtectionRepositoryRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerProtectionRepositoryRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
