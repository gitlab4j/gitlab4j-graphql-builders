package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GovernPolicy.
 */
public class GovernPolicyConnectionCgBuilder extends CgTypeBuilder<GovernPolicyConnectionCgBuilder> {

    public GovernPolicyConnectionCgBuilder() {
        super("GovernPolicyConnection");
    }

    /**
     * A list of edges.
     */
    public GovernPolicyConnectionCgBuilder edges(Consumer<GovernPolicyEdgeCgBuilder> selection) {
        return $_field("edges", new GovernPolicyEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GovernPolicyConnectionCgBuilder edges(GovernPolicyEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GovernPolicyConnectionCgBuilder edges(Consumer<GovernPolicyEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GovernPolicyEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GovernPolicyConnectionCgBuilder edges(GovernPolicyEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GovernPolicyConnectionCgBuilder nodes(Consumer<GovernPolicyCgBuilder> selection) {
        return $_field("nodes", new GovernPolicyCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GovernPolicyConnectionCgBuilder nodes(GovernPolicyCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GovernPolicyConnectionCgBuilder nodes(Consumer<GovernPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GovernPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GovernPolicyConnectionCgBuilder nodes(GovernPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GovernPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GovernPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GovernPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GovernPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
