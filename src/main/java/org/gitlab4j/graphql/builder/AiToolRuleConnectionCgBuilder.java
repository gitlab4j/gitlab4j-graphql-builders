package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiToolRule.
 */
public class AiToolRuleConnectionCgBuilder extends CgTypeBuilder<AiToolRuleConnectionCgBuilder> {

    public AiToolRuleConnectionCgBuilder() {
        super("AiToolRuleConnection");
    }

    /**
     * A list of edges.
     */
    public AiToolRuleConnectionCgBuilder edges(Consumer<AiToolRuleEdgeCgBuilder> selection) {
        return $_field("edges", new AiToolRuleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiToolRuleConnectionCgBuilder edges(AiToolRuleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiToolRuleConnectionCgBuilder edges(Consumer<AiToolRuleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiToolRuleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiToolRuleConnectionCgBuilder edges(AiToolRuleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiToolRuleConnectionCgBuilder nodes(Consumer<AiToolRuleCgBuilder> selection) {
        return $_field("nodes", new AiToolRuleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiToolRuleConnectionCgBuilder nodes(AiToolRuleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiToolRuleConnectionCgBuilder nodes(Consumer<AiToolRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiToolRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiToolRuleConnectionCgBuilder nodes(AiToolRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiToolRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiToolRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiToolRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiToolRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
