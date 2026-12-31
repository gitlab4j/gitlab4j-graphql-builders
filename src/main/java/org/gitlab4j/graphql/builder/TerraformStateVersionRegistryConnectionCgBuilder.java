package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TerraformStateVersionRegistry.
 */
public class TerraformStateVersionRegistryConnectionCgBuilder extends CgTypeBuilder<TerraformStateVersionRegistryConnectionCgBuilder> {

    public TerraformStateVersionRegistryConnectionCgBuilder() {
        super("TerraformStateVersionRegistryConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Returns the number of items in the connection up to a limit. If the number is greater than the limit, returns `limit + 1`.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Returns the number of items in the connection up to a limit. If the number is greater than the limit, returns `limit + 1`.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder edges(Consumer<TerraformStateVersionRegistryEdgeCgBuilder> selection) {
        return $_field("edges", new TerraformStateVersionRegistryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder edges(TerraformStateVersionRegistryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder edges(Consumer<TerraformStateVersionRegistryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TerraformStateVersionRegistryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder edges(TerraformStateVersionRegistryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder nodes(Consumer<TerraformStateVersionRegistryCgBuilder> selection) {
        return $_field("nodes", new TerraformStateVersionRegistryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder nodes(TerraformStateVersionRegistryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder nodes(Consumer<TerraformStateVersionRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TerraformStateVersionRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder nodes(TerraformStateVersionRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateVersionRegistryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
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
         * Limit value to be applied to the count query. Default is 1000.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit value to be applied to the count query. Default is 1000.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}
