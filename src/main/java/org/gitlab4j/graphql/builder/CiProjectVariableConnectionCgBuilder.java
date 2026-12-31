package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiProjectVariable.
 */
public class CiProjectVariableConnectionCgBuilder extends CgTypeBuilder<CiProjectVariableConnectionCgBuilder> {

    public CiProjectVariableConnectionCgBuilder() {
        super("CiProjectVariableConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiProjectVariableConnectionCgBuilder $_addAllFields() {
        $_field("limit");
        return this;
    }

    /**
     * A list of edges.
     */
    public CiProjectVariableConnectionCgBuilder edges(Consumer<CiProjectVariableEdgeCgBuilder> selection) {
        return $_field("edges", new CiProjectVariableEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiProjectVariableConnectionCgBuilder edges(CiProjectVariableEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiProjectVariableConnectionCgBuilder edges(Consumer<CiProjectVariableEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiProjectVariableEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiProjectVariableConnectionCgBuilder edges(CiProjectVariableEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum amount of project CI/CD variables.
     */
    public CiProjectVariableConnectionCgBuilder limit() {
        return $_field("limit");
    }

    /**
     * Maximum amount of project CI/CD variables.
     */
    public CiProjectVariableConnectionCgBuilder limit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("limit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiProjectVariableConnectionCgBuilder nodes(Consumer<CiProjectVariableCgBuilder> selection) {
        return $_field("nodes", new CiProjectVariableCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiProjectVariableConnectionCgBuilder nodes(CiProjectVariableCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiProjectVariableConnectionCgBuilder nodes(Consumer<CiProjectVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiProjectVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiProjectVariableConnectionCgBuilder nodes(CiProjectVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiProjectVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiProjectVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiProjectVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiProjectVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
