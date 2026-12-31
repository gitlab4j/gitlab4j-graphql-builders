package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiManualVariable.
 */
public class CiManualVariableConnectionCgBuilder extends CgTypeBuilder<CiManualVariableConnectionCgBuilder> {

    public CiManualVariableConnectionCgBuilder() {
        super("CiManualVariableConnection");
    }

    /**
     * A list of edges.
     */
    public CiManualVariableConnectionCgBuilder edges(Consumer<CiManualVariableEdgeCgBuilder> selection) {
        return $_field("edges", new CiManualVariableEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiManualVariableConnectionCgBuilder edges(CiManualVariableEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiManualVariableConnectionCgBuilder edges(Consumer<CiManualVariableEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiManualVariableEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiManualVariableConnectionCgBuilder edges(CiManualVariableEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiManualVariableConnectionCgBuilder nodes(Consumer<CiManualVariableCgBuilder> selection) {
        return $_field("nodes", new CiManualVariableCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiManualVariableConnectionCgBuilder nodes(CiManualVariableCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiManualVariableConnectionCgBuilder nodes(Consumer<CiManualVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiManualVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiManualVariableConnectionCgBuilder nodes(CiManualVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiManualVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiManualVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiManualVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiManualVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
