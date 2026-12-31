package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiConversationsThreadEdgeCgBuilder extends CgTypeBuilder<AiConversationsThreadEdgeCgBuilder> {

    public AiConversationsThreadEdgeCgBuilder() {
        super("AiConversationsThreadEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiConversationsThreadEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiConversationsThreadEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiConversationsThreadEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiConversationsThreadEdgeCgBuilder node(Consumer<AiConversationsThreadCgBuilder> selection) {
        return $_field("node", new AiConversationsThreadCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiConversationsThreadEdgeCgBuilder node(AiConversationsThreadCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiConversationsThreadEdgeCgBuilder node(Consumer<AiConversationsThreadCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiConversationsThreadCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiConversationsThreadEdgeCgBuilder node(AiConversationsThreadCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
