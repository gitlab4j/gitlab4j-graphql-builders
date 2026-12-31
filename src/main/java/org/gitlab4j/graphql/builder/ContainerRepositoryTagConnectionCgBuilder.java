package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ContainerRepositoryTag.
 */
public class ContainerRepositoryTagConnectionCgBuilder extends CgTypeBuilder<ContainerRepositoryTagConnectionCgBuilder> {

    public ContainerRepositoryTagConnectionCgBuilder() {
        super("ContainerRepositoryTagConnection");
    }

    /**
     * A list of edges.
     */
    public ContainerRepositoryTagConnectionCgBuilder edges(Consumer<ContainerRepositoryTagEdgeCgBuilder> selection) {
        return $_field("edges", new ContainerRepositoryTagEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ContainerRepositoryTagConnectionCgBuilder edges(ContainerRepositoryTagEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ContainerRepositoryTagConnectionCgBuilder edges(Consumer<ContainerRepositoryTagEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ContainerRepositoryTagEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ContainerRepositoryTagConnectionCgBuilder edges(ContainerRepositoryTagEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContainerRepositoryTagConnectionCgBuilder nodes(Consumer<ContainerRepositoryTagCgBuilder> selection) {
        return $_field("nodes", new ContainerRepositoryTagCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ContainerRepositoryTagConnectionCgBuilder nodes(ContainerRepositoryTagCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ContainerRepositoryTagConnectionCgBuilder nodes(Consumer<ContainerRepositoryTagCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ContainerRepositoryTagCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContainerRepositoryTagConnectionCgBuilder nodes(ContainerRepositoryTagCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerRepositoryTagConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerRepositoryTagConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerRepositoryTagConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContainerRepositoryTagConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
