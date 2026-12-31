package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AccessLevelDeployKey.
 */
public class AccessLevelDeployKeyConnectionCgBuilder extends CgTypeBuilder<AccessLevelDeployKeyConnectionCgBuilder> {

    public AccessLevelDeployKeyConnectionCgBuilder() {
        super("AccessLevelDeployKeyConnection");
    }

    /**
     * A list of edges.
     */
    public AccessLevelDeployKeyConnectionCgBuilder edges(Consumer<AccessLevelDeployKeyEdgeCgBuilder> selection) {
        return $_field("edges", new AccessLevelDeployKeyEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AccessLevelDeployKeyConnectionCgBuilder edges(AccessLevelDeployKeyEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AccessLevelDeployKeyConnectionCgBuilder edges(Consumer<AccessLevelDeployKeyEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AccessLevelDeployKeyEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AccessLevelDeployKeyConnectionCgBuilder edges(AccessLevelDeployKeyEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AccessLevelDeployKeyConnectionCgBuilder nodes(Consumer<AccessLevelDeployKeyCgBuilder> selection) {
        return $_field("nodes", new AccessLevelDeployKeyCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AccessLevelDeployKeyConnectionCgBuilder nodes(AccessLevelDeployKeyCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AccessLevelDeployKeyConnectionCgBuilder nodes(Consumer<AccessLevelDeployKeyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AccessLevelDeployKeyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AccessLevelDeployKeyConnectionCgBuilder nodes(AccessLevelDeployKeyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AccessLevelDeployKeyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AccessLevelDeployKeyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AccessLevelDeployKeyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AccessLevelDeployKeyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
