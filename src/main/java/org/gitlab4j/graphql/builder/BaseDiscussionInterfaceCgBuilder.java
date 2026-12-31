package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class BaseDiscussionInterfaceCgBuilder extends CgTypeBuilder<BaseDiscussionInterfaceCgBuilder> {

    public BaseDiscussionInterfaceCgBuilder() {
        super("BaseDiscussionInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BaseDiscussionInterfaceCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("replyId");
        $_field("resolvable");
        $_field("resolved");
        $_field("resolvedAt");
        return this;
    }

    /**
     * Timestamp of the discussion's creation.
     */
    public BaseDiscussionInterfaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the discussion's creation.
     */
    public BaseDiscussionInterfaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the discussion.
     */
    public BaseDiscussionInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the discussion.
     */
    public BaseDiscussionInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID used to reply to the discussion.
     */
    public BaseDiscussionInterfaceCgBuilder replyId() {
        return $_field("replyId");
    }

    /**
     * ID used to reply to the discussion.
     */
    public BaseDiscussionInterfaceCgBuilder replyId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("replyId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object can be resolved.
     */
    public BaseDiscussionInterfaceCgBuilder resolvable() {
        return $_field("resolvable");
    }

    /**
     * Indicates if the object can be resolved.
     */
    public BaseDiscussionInterfaceCgBuilder resolvable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object is resolved.
     */
    public BaseDiscussionInterfaceCgBuilder resolved() {
        return $_field("resolved");
    }

    /**
     * Indicates if the object is resolved.
     */
    public BaseDiscussionInterfaceCgBuilder resolved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public BaseDiscussionInterfaceCgBuilder resolvedAt() {
        return $_field("resolvedAt");
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public BaseDiscussionInterfaceCgBuilder resolvedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public BaseDiscussionInterfaceCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who resolved the object.
     */
    public BaseDiscussionInterfaceCgBuilder resolvedBy(UserCoreCgBuilder selection) {
        return $_field("resolvedBy", selection);
    }

    /**
     * User who resolved the object.
     */
    public BaseDiscussionInterfaceCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public BaseDiscussionInterfaceCgBuilder resolvedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public BaseDiscussionInterfaceCgBuilder $_onDiscussion(Consumer<DiscussionCgBuilder> selection) {
        return $_on(new DiscussionCgBuilder(), selection);
    }

    public BaseDiscussionInterfaceCgBuilder $_onDiscussion(DiscussionCgBuilder selection) {
        return $_on(selection);
    }
}
