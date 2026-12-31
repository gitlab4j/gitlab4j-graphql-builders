package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PendingMemberInterface.
 */
public class PendingMemberInterfaceConnectionCgBuilder extends CgTypeBuilder<PendingMemberInterfaceConnectionCgBuilder> {

    public PendingMemberInterfaceConnectionCgBuilder() {
        super("PendingMemberInterfaceConnection");
    }

    /**
     * A list of edges.
     */
    public PendingMemberInterfaceConnectionCgBuilder edges(Consumer<PendingMemberInterfaceEdgeCgBuilder> selection) {
        return $_field("edges", new PendingMemberInterfaceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PendingMemberInterfaceConnectionCgBuilder edges(PendingMemberInterfaceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PendingMemberInterfaceConnectionCgBuilder edges(Consumer<PendingMemberInterfaceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PendingMemberInterfaceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PendingMemberInterfaceConnectionCgBuilder edges(PendingMemberInterfaceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PendingMemberInterfaceConnectionCgBuilder nodes(Consumer<PendingMemberInterfaceCgBuilder> selection) {
        return $_field("nodes", new PendingMemberInterfaceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PendingMemberInterfaceConnectionCgBuilder nodes(PendingMemberInterfaceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PendingMemberInterfaceConnectionCgBuilder nodes(Consumer<PendingMemberInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PendingMemberInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PendingMemberInterfaceConnectionCgBuilder nodes(PendingMemberInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PendingMemberInterfaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PendingMemberInterfaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PendingMemberInterfaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PendingMemberInterfaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
