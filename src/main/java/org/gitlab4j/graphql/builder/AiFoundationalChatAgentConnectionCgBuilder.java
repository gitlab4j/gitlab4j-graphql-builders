package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiFoundationalChatAgent.
 */
public class AiFoundationalChatAgentConnectionCgBuilder extends CgTypeBuilder<AiFoundationalChatAgentConnectionCgBuilder> {

    public AiFoundationalChatAgentConnectionCgBuilder() {
        super("AiFoundationalChatAgentConnection");
    }

    /**
     * A list of edges.
     */
    public AiFoundationalChatAgentConnectionCgBuilder edges(Consumer<AiFoundationalChatAgentEdgeCgBuilder> selection) {
        return $_field("edges", new AiFoundationalChatAgentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiFoundationalChatAgentConnectionCgBuilder edges(AiFoundationalChatAgentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiFoundationalChatAgentConnectionCgBuilder edges(Consumer<AiFoundationalChatAgentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiFoundationalChatAgentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiFoundationalChatAgentConnectionCgBuilder edges(AiFoundationalChatAgentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiFoundationalChatAgentConnectionCgBuilder nodes(Consumer<AiFoundationalChatAgentCgBuilder> selection) {
        return $_field("nodes", new AiFoundationalChatAgentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiFoundationalChatAgentConnectionCgBuilder nodes(AiFoundationalChatAgentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiFoundationalChatAgentConnectionCgBuilder nodes(Consumer<AiFoundationalChatAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiFoundationalChatAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiFoundationalChatAgentConnectionCgBuilder nodes(AiFoundationalChatAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFoundationalChatAgentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFoundationalChatAgentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFoundationalChatAgentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFoundationalChatAgentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
