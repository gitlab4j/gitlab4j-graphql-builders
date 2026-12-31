package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TerraformState.
 */
public class TerraformStateConnectionCgBuilder extends CgTypeBuilder<TerraformStateConnectionCgBuilder> {

    public TerraformStateConnectionCgBuilder() {
        super("TerraformStateConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformStateConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public TerraformStateConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public TerraformStateConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TerraformStateConnectionCgBuilder edges(Consumer<TerraformStateEdgeCgBuilder> selection) {
        return $_field("edges", new TerraformStateEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TerraformStateConnectionCgBuilder edges(TerraformStateEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TerraformStateConnectionCgBuilder edges(Consumer<TerraformStateEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TerraformStateEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TerraformStateConnectionCgBuilder edges(TerraformStateEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateConnectionCgBuilder nodes(Consumer<TerraformStateCgBuilder> selection) {
        return $_field("nodes", new TerraformStateCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateConnectionCgBuilder nodes(TerraformStateCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateConnectionCgBuilder nodes(Consumer<TerraformStateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TerraformStateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateConnectionCgBuilder nodes(TerraformStateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>count</code>. The required ones are always parameters of the method.
     */
    public static class CountArgs extends CgFieldBuilder<CountArgs> {

        public CountArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}
