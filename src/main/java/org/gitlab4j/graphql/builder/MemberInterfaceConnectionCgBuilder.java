package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for MemberInterface.
 */
public class MemberInterfaceConnectionCgBuilder extends CgTypeBuilder<MemberInterfaceConnectionCgBuilder> {

    public MemberInterfaceConnectionCgBuilder() {
        super("MemberInterfaceConnection");
    }

    /**
     * A list of edges.
     */
    public MemberInterfaceConnectionCgBuilder edges(Consumer<MemberInterfaceEdgeCgBuilder> selection) {
        return $_field("edges", new MemberInterfaceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public MemberInterfaceConnectionCgBuilder edges(MemberInterfaceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public MemberInterfaceConnectionCgBuilder edges(Consumer<MemberInterfaceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new MemberInterfaceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public MemberInterfaceConnectionCgBuilder edges(MemberInterfaceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MemberInterfaceConnectionCgBuilder nodes(Consumer<MemberInterfaceCgBuilder> selection) {
        return $_field("nodes", new MemberInterfaceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public MemberInterfaceConnectionCgBuilder nodes(MemberInterfaceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public MemberInterfaceConnectionCgBuilder nodes(Consumer<MemberInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new MemberInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MemberInterfaceConnectionCgBuilder nodes(MemberInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MemberInterfaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MemberInterfaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MemberInterfaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MemberInterfaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
