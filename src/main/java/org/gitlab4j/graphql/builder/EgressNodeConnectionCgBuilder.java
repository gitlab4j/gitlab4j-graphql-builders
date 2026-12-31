package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for EgressNode.
 */
public class EgressNodeConnectionCgBuilder extends CgTypeBuilder<EgressNodeConnectionCgBuilder> {

    public EgressNodeConnectionCgBuilder() {
        super("EgressNodeConnection");
    }

    /**
     * A list of edges.
     */
    public EgressNodeConnectionCgBuilder edges(Consumer<EgressNodeEdgeCgBuilder> selection) {
        return $_field("edges", new EgressNodeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public EgressNodeConnectionCgBuilder edges(EgressNodeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public EgressNodeConnectionCgBuilder edges(Consumer<EgressNodeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new EgressNodeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public EgressNodeConnectionCgBuilder edges(EgressNodeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EgressNodeConnectionCgBuilder nodes(Consumer<EgressNodeCgBuilder> selection) {
        return $_field("nodes", new EgressNodeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public EgressNodeConnectionCgBuilder nodes(EgressNodeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public EgressNodeConnectionCgBuilder nodes(Consumer<EgressNodeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new EgressNodeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EgressNodeConnectionCgBuilder nodes(EgressNodeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EgressNodeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EgressNodeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EgressNodeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EgressNodeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
