package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PackagesProtectionRule.
 */
public class PackagesProtectionRuleConnectionCgBuilder extends CgTypeBuilder<PackagesProtectionRuleConnectionCgBuilder> {

    public PackagesProtectionRuleConnectionCgBuilder() {
        super("PackagesProtectionRuleConnection");
    }

    /**
     * A list of edges.
     */
    public PackagesProtectionRuleConnectionCgBuilder edges(Consumer<PackagesProtectionRuleEdgeCgBuilder> selection) {
        return $_field("edges", new PackagesProtectionRuleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PackagesProtectionRuleConnectionCgBuilder edges(PackagesProtectionRuleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PackagesProtectionRuleConnectionCgBuilder edges(Consumer<PackagesProtectionRuleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PackagesProtectionRuleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PackagesProtectionRuleConnectionCgBuilder edges(PackagesProtectionRuleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackagesProtectionRuleConnectionCgBuilder nodes(Consumer<PackagesProtectionRuleCgBuilder> selection) {
        return $_field("nodes", new PackagesProtectionRuleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PackagesProtectionRuleConnectionCgBuilder nodes(PackagesProtectionRuleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PackagesProtectionRuleConnectionCgBuilder nodes(Consumer<PackagesProtectionRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PackagesProtectionRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackagesProtectionRuleConnectionCgBuilder nodes(PackagesProtectionRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackagesProtectionRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackagesProtectionRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackagesProtectionRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackagesProtectionRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
