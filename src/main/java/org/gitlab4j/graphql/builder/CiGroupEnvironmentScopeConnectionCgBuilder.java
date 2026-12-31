package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiGroupEnvironmentScope.
 */
public class CiGroupEnvironmentScopeConnectionCgBuilder extends CgTypeBuilder<CiGroupEnvironmentScopeConnectionCgBuilder> {

    public CiGroupEnvironmentScopeConnectionCgBuilder() {
        super("CiGroupEnvironmentScopeConnection");
    }

    /**
     * A list of edges.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder edges(Consumer<CiGroupEnvironmentScopeEdgeCgBuilder> selection) {
        return $_field("edges", new CiGroupEnvironmentScopeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder edges(CiGroupEnvironmentScopeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder edges(Consumer<CiGroupEnvironmentScopeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiGroupEnvironmentScopeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder edges(CiGroupEnvironmentScopeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder nodes(Consumer<CiGroupEnvironmentScopeCgBuilder> selection) {
        return $_field("nodes", new CiGroupEnvironmentScopeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder nodes(CiGroupEnvironmentScopeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder nodes(Consumer<CiGroupEnvironmentScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiGroupEnvironmentScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder nodes(CiGroupEnvironmentScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupEnvironmentScopeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
