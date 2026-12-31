package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ExternalStatusCheck.
 */
public class ExternalStatusCheckConnectionCgBuilder extends CgTypeBuilder<ExternalStatusCheckConnectionCgBuilder> {

    public ExternalStatusCheckConnectionCgBuilder() {
        super("ExternalStatusCheckConnection");
    }

    /**
     * A list of edges.
     */
    public ExternalStatusCheckConnectionCgBuilder edges(Consumer<ExternalStatusCheckEdgeCgBuilder> selection) {
        return $_field("edges", new ExternalStatusCheckEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ExternalStatusCheckConnectionCgBuilder edges(ExternalStatusCheckEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ExternalStatusCheckConnectionCgBuilder edges(Consumer<ExternalStatusCheckEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ExternalStatusCheckEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ExternalStatusCheckConnectionCgBuilder edges(ExternalStatusCheckEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ExternalStatusCheckConnectionCgBuilder nodes(Consumer<ExternalStatusCheckCgBuilder> selection) {
        return $_field("nodes", new ExternalStatusCheckCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ExternalStatusCheckConnectionCgBuilder nodes(ExternalStatusCheckCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ExternalStatusCheckConnectionCgBuilder nodes(Consumer<ExternalStatusCheckCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ExternalStatusCheckCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ExternalStatusCheckConnectionCgBuilder nodes(ExternalStatusCheckCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ExternalStatusCheckConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ExternalStatusCheckConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ExternalStatusCheckConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ExternalStatusCheckConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
