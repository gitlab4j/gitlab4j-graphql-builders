package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupSavedReplyCgBuilder extends CgTypeBuilder<GroupSavedReplyCgBuilder> {

    public GroupSavedReplyCgBuilder() {
        super("GroupSavedReply");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupSavedReplyCgBuilder $_addAllFields() {
        $_field("content");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Content of the saved reply.
     */
    public GroupSavedReplyCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the saved reply.
     */
    public GroupSavedReplyCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the group-level saved reply.
     */
    public GroupSavedReplyCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the group-level saved reply.
     */
    public GroupSavedReplyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the saved reply.
     */
    public GroupSavedReplyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the saved reply.
     */
    public GroupSavedReplyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
