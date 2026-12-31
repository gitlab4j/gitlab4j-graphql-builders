package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ResolvableInterfaceCgBuilder extends CgTypeBuilder<ResolvableInterfaceCgBuilder> {

    public ResolvableInterfaceCgBuilder() {
        super("ResolvableInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ResolvableInterfaceCgBuilder $_addAllFields() {
        $_field("resolvable");
        $_field("resolved");
        $_field("resolvedAt");
        return this;
    }

    /**
     * Indicates if the object can be resolved.
     */
    public ResolvableInterfaceCgBuilder resolvable() {
        return $_field("resolvable");
    }

    /**
     * Indicates if the object can be resolved.
     */
    public ResolvableInterfaceCgBuilder resolvable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object is resolved.
     */
    public ResolvableInterfaceCgBuilder resolved() {
        return $_field("resolved");
    }

    /**
     * Indicates if the object is resolved.
     */
    public ResolvableInterfaceCgBuilder resolved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public ResolvableInterfaceCgBuilder resolvedAt() {
        return $_field("resolvedAt");
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public ResolvableInterfaceCgBuilder resolvedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public ResolvableInterfaceCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who resolved the object.
     */
    public ResolvableInterfaceCgBuilder resolvedBy(UserCoreCgBuilder selection) {
        return $_field("resolvedBy", selection);
    }

    /**
     * User who resolved the object.
     */
    public ResolvableInterfaceCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public ResolvableInterfaceCgBuilder resolvedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public ResolvableInterfaceCgBuilder $_onDiscussion(Consumer<DiscussionCgBuilder> selection) {
        return $_on(new DiscussionCgBuilder(), selection);
    }

    public ResolvableInterfaceCgBuilder $_onDiscussion(DiscussionCgBuilder selection) {
        return $_on(selection);
    }

    public ResolvableInterfaceCgBuilder $_onNote(Consumer<NoteCgBuilder> selection) {
        return $_on(new NoteCgBuilder(), selection);
    }

    public ResolvableInterfaceCgBuilder $_onNote(NoteCgBuilder selection) {
        return $_on(selection);
    }
}
