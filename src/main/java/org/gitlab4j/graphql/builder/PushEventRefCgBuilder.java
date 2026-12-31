package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Ref (branch or tag) involved in a push event.
 */
public class PushEventRefCgBuilder extends CgTypeBuilder<PushEventRefCgBuilder> {

    public PushEventRefCgBuilder() {
        super("PushEventRef");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PushEventRefCgBuilder $_addAllFields() {
        $_field("count");
        $_field("name");
        $_field("type");
        return this;
    }

    /**
     * Number of refs pushed when more than one ref was pushed at once.
     */
    public PushEventRefCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of refs pushed when more than one ref was pushed at once.
     */
    public PushEventRefCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the ref (branch or tag) that was pushed.
     */
    public PushEventRefCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the ref (branch or tag) that was pushed.
     */
    public PushEventRefCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the ref. One of `branch` or `tag`.
     */
    public PushEventRefCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the ref. One of `branch` or `tag`.
     */
    public PushEventRefCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
