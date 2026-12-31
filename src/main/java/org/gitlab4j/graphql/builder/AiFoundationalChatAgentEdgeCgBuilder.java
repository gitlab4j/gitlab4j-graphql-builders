package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiFoundationalChatAgentEdgeCgBuilder extends CgTypeBuilder<AiFoundationalChatAgentEdgeCgBuilder> {

    public AiFoundationalChatAgentEdgeCgBuilder() {
        super("AiFoundationalChatAgentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFoundationalChatAgentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiFoundationalChatAgentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiFoundationalChatAgentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFoundationalChatAgentEdgeCgBuilder node(Consumer<AiFoundationalChatAgentCgBuilder> selection) {
        return $_field("node", new AiFoundationalChatAgentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFoundationalChatAgentEdgeCgBuilder node(AiFoundationalChatAgentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFoundationalChatAgentEdgeCgBuilder node(Consumer<AiFoundationalChatAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiFoundationalChatAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFoundationalChatAgentEdgeCgBuilder node(AiFoundationalChatAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
