package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for RepositoryBlob.
 */
public class RepositoryBlobConnectionCgBuilder extends CgTypeBuilder<RepositoryBlobConnectionCgBuilder> {

    public RepositoryBlobConnectionCgBuilder() {
        super("RepositoryBlobConnection");
    }

    /**
     * A list of edges.
     */
    public RepositoryBlobConnectionCgBuilder edges(Consumer<RepositoryBlobEdgeCgBuilder> selection) {
        return $_field("edges", new RepositoryBlobEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public RepositoryBlobConnectionCgBuilder edges(RepositoryBlobEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public RepositoryBlobConnectionCgBuilder edges(Consumer<RepositoryBlobEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new RepositoryBlobEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public RepositoryBlobConnectionCgBuilder edges(RepositoryBlobEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RepositoryBlobConnectionCgBuilder nodes(Consumer<RepositoryBlobCgBuilder> selection) {
        return $_field("nodes", new RepositoryBlobCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public RepositoryBlobConnectionCgBuilder nodes(RepositoryBlobCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public RepositoryBlobConnectionCgBuilder nodes(Consumer<RepositoryBlobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new RepositoryBlobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RepositoryBlobConnectionCgBuilder nodes(RepositoryBlobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RepositoryBlobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RepositoryBlobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RepositoryBlobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RepositoryBlobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
