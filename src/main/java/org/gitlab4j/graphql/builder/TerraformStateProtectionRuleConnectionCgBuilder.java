package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TerraformStateProtectionRule.
 */
public class TerraformStateProtectionRuleConnectionCgBuilder extends CgTypeBuilder<TerraformStateProtectionRuleConnectionCgBuilder> {

    public TerraformStateProtectionRuleConnectionCgBuilder() {
        super("TerraformStateProtectionRuleConnection");
    }

    /**
     * A list of edges.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder edges(Consumer<TerraformStateProtectionRuleEdgeCgBuilder> selection) {
        return $_field("edges", new TerraformStateProtectionRuleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder edges(TerraformStateProtectionRuleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder edges(Consumer<TerraformStateProtectionRuleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TerraformStateProtectionRuleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder edges(TerraformStateProtectionRuleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder nodes(Consumer<TerraformStateProtectionRuleCgBuilder> selection) {
        return $_field("nodes", new TerraformStateProtectionRuleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder nodes(TerraformStateProtectionRuleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder nodes(Consumer<TerraformStateProtectionRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TerraformStateProtectionRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder nodes(TerraformStateProtectionRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateProtectionRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
