package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiInstanceVariable.
 */
public class CiInstanceVariableConnectionCgBuilder extends CgTypeBuilder<CiInstanceVariableConnectionCgBuilder> {

    public CiInstanceVariableConnectionCgBuilder() {
        super("CiInstanceVariableConnection");
    }

    /**
     * A list of edges.
     */
    public CiInstanceVariableConnectionCgBuilder edges(Consumer<CiInstanceVariableEdgeCgBuilder> selection) {
        return $_field("edges", new CiInstanceVariableEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiInstanceVariableConnectionCgBuilder edges(CiInstanceVariableEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiInstanceVariableConnectionCgBuilder edges(Consumer<CiInstanceVariableEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiInstanceVariableEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiInstanceVariableConnectionCgBuilder edges(CiInstanceVariableEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiInstanceVariableConnectionCgBuilder nodes(Consumer<CiInstanceVariableCgBuilder> selection) {
        return $_field("nodes", new CiInstanceVariableCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiInstanceVariableConnectionCgBuilder nodes(CiInstanceVariableCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiInstanceVariableConnectionCgBuilder nodes(Consumer<CiInstanceVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiInstanceVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiInstanceVariableConnectionCgBuilder nodes(CiInstanceVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiInstanceVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiInstanceVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiInstanceVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiInstanceVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
