package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ContainerRepository.
 */
public class ContainerRepositoryConnectionCgBuilder extends CgTypeBuilder<ContainerRepositoryConnectionCgBuilder> {

    public ContainerRepositoryConnectionCgBuilder() {
        super("ContainerRepositoryConnection");
    }

    /**
     * A list of edges.
     */
    public ContainerRepositoryConnectionCgBuilder edges(Consumer<ContainerRepositoryEdgeCgBuilder> selection) {
        return $_field("edges", new ContainerRepositoryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ContainerRepositoryConnectionCgBuilder edges(ContainerRepositoryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ContainerRepositoryConnectionCgBuilder edges(Consumer<ContainerRepositoryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ContainerRepositoryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ContainerRepositoryConnectionCgBuilder edges(ContainerRepositoryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContainerRepositoryConnectionCgBuilder nodes(Consumer<ContainerRepositoryCgBuilder> selection) {
        return $_field("nodes", new ContainerRepositoryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ContainerRepositoryConnectionCgBuilder nodes(ContainerRepositoryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ContainerRepositoryConnectionCgBuilder nodes(Consumer<ContainerRepositoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ContainerRepositoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContainerRepositoryConnectionCgBuilder nodes(ContainerRepositoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerRepositoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerRepositoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerRepositoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerRepositoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
