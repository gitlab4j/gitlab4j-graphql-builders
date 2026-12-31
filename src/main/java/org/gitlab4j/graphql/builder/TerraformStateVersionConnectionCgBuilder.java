package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TerraformStateVersion.
 */
public class TerraformStateVersionConnectionCgBuilder extends CgTypeBuilder<TerraformStateVersionConnectionCgBuilder> {

    public TerraformStateVersionConnectionCgBuilder() {
        super("TerraformStateVersionConnection");
    }

    /**
     * A list of edges.
     */
    public TerraformStateVersionConnectionCgBuilder edges(Consumer<TerraformStateVersionEdgeCgBuilder> selection) {
        return $_field("edges", new TerraformStateVersionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TerraformStateVersionConnectionCgBuilder edges(TerraformStateVersionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TerraformStateVersionConnectionCgBuilder edges(Consumer<TerraformStateVersionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TerraformStateVersionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TerraformStateVersionConnectionCgBuilder edges(TerraformStateVersionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateVersionConnectionCgBuilder nodes(Consumer<TerraformStateVersionCgBuilder> selection) {
        return $_field("nodes", new TerraformStateVersionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateVersionConnectionCgBuilder nodes(TerraformStateVersionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateVersionConnectionCgBuilder nodes(Consumer<TerraformStateVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TerraformStateVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TerraformStateVersionConnectionCgBuilder nodes(TerraformStateVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TerraformStateVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
