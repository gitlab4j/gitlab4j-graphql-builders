package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for BranchRule.
 */
public class BranchRuleConnectionCgBuilder extends CgTypeBuilder<BranchRuleConnectionCgBuilder> {

    public BranchRuleConnectionCgBuilder() {
        super("BranchRuleConnection");
    }

    /**
     * A list of edges.
     */
    public BranchRuleConnectionCgBuilder edges(Consumer<BranchRuleEdgeCgBuilder> selection) {
        return $_field("edges", new BranchRuleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public BranchRuleConnectionCgBuilder edges(BranchRuleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public BranchRuleConnectionCgBuilder edges(Consumer<BranchRuleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new BranchRuleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public BranchRuleConnectionCgBuilder edges(BranchRuleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public BranchRuleConnectionCgBuilder nodes(Consumer<BranchRuleCgBuilder> selection) {
        return $_field("nodes", new BranchRuleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public BranchRuleConnectionCgBuilder nodes(BranchRuleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public BranchRuleConnectionCgBuilder nodes(Consumer<BranchRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new BranchRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public BranchRuleConnectionCgBuilder nodes(BranchRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public BranchRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public BranchRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public BranchRuleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public BranchRuleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
