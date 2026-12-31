package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiConversationsThread.
 */
public class AiConversationsThreadConnectionCgBuilder extends CgTypeBuilder<AiConversationsThreadConnectionCgBuilder> {

    public AiConversationsThreadConnectionCgBuilder() {
        super("AiConversationsThreadConnection");
    }

    /**
     * A list of edges.
     */
    public AiConversationsThreadConnectionCgBuilder edges(Consumer<AiConversationsThreadEdgeCgBuilder> selection) {
        return $_field("edges", new AiConversationsThreadEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiConversationsThreadConnectionCgBuilder edges(AiConversationsThreadEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiConversationsThreadConnectionCgBuilder edges(Consumer<AiConversationsThreadEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiConversationsThreadEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiConversationsThreadConnectionCgBuilder edges(AiConversationsThreadEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiConversationsThreadConnectionCgBuilder nodes(Consumer<AiConversationsThreadCgBuilder> selection) {
        return $_field("nodes", new AiConversationsThreadCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiConversationsThreadConnectionCgBuilder nodes(AiConversationsThreadCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiConversationsThreadConnectionCgBuilder nodes(Consumer<AiConversationsThreadCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiConversationsThreadCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiConversationsThreadConnectionCgBuilder nodes(AiConversationsThreadCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiConversationsThreadConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiConversationsThreadConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiConversationsThreadConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiConversationsThreadConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
