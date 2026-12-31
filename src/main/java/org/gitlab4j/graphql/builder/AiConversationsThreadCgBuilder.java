package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Conversation thread of the AI feature
 */
public class AiConversationsThreadCgBuilder extends CgTypeBuilder<AiConversationsThreadCgBuilder> {

    public AiConversationsThreadCgBuilder() {
        super("AiConversationsThread");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiConversationsThreadCgBuilder $_addAllFields() {
        $_field("conversationType");
        $_field("createdAt");
        $_field("id");
        $_field("lastUpdatedAt");
        $_field("title");
        return this;
    }

    /**
     * Conversation type of the thread.
     */
    public AiConversationsThreadCgBuilder conversationType() {
        return $_field("conversationType");
    }

    /**
     * Conversation type of the thread.
     */
    public AiConversationsThreadCgBuilder conversationType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conversationType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Created date of the thread.
     */
    public AiConversationsThreadCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Created date of the thread.
     */
    public AiConversationsThreadCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the thread.
     */
    public AiConversationsThreadCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the thread.
     */
    public AiConversationsThreadCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last updated date of the thread.
     */
    public AiConversationsThreadCgBuilder lastUpdatedAt() {
        return $_field("lastUpdatedAt");
    }

    /**
     * Last updated date of the thread.
     */
    public AiConversationsThreadCgBuilder lastUpdatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the thread.
     */
    public AiConversationsThreadCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the thread.
     */
    public AiConversationsThreadCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
