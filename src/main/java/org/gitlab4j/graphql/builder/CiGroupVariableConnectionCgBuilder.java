package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiGroupVariable.
 */
public class CiGroupVariableConnectionCgBuilder extends CgTypeBuilder<CiGroupVariableConnectionCgBuilder> {

    public CiGroupVariableConnectionCgBuilder() {
        super("CiGroupVariableConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiGroupVariableConnectionCgBuilder $_addAllFields() {
        $_field("limit");
        return this;
    }

    /**
     * A list of edges.
     */
    public CiGroupVariableConnectionCgBuilder edges(Consumer<CiGroupVariableEdgeCgBuilder> selection) {
        return $_field("edges", new CiGroupVariableEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiGroupVariableConnectionCgBuilder edges(CiGroupVariableEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiGroupVariableConnectionCgBuilder edges(Consumer<CiGroupVariableEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiGroupVariableEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiGroupVariableConnectionCgBuilder edges(CiGroupVariableEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum amount of group CI/CD variables.
     */
    public CiGroupVariableConnectionCgBuilder limit() {
        return $_field("limit");
    }

    /**
     * Maximum amount of group CI/CD variables.
     */
    public CiGroupVariableConnectionCgBuilder limit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("limit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiGroupVariableConnectionCgBuilder nodes(Consumer<CiGroupVariableCgBuilder> selection) {
        return $_field("nodes", new CiGroupVariableCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiGroupVariableConnectionCgBuilder nodes(CiGroupVariableCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiGroupVariableConnectionCgBuilder nodes(Consumer<CiGroupVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiGroupVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiGroupVariableConnectionCgBuilder nodes(CiGroupVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
