package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the payload of a push event.
 */
public class PushEventPayloadCgBuilder extends CgTypeBuilder<PushEventPayloadCgBuilder> {

    public PushEventPayloadCgBuilder() {
        super("PushEventPayload");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PushEventPayloadCgBuilder $_addAllFields() {
        $_field("action");
        return this;
    }

    /**
     * Action performed on the ref. One of `created`, `removed`, or `pushed`.
     */
    public PushEventPayloadCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action performed on the ref. One of `created`, `removed`, or `pushed`.
     */
    public PushEventPayloadCgBuilder action(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit details for the push.
     */
    public PushEventPayloadCgBuilder commit(Consumer<PushEventCommitCgBuilder> selection) {
        return $_field("commit", new PushEventCommitCgBuilder(), selection);
    }

    /**
     * Commit details for the push.
     */
    public PushEventPayloadCgBuilder commit(PushEventCommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Commit details for the push.
     */
    public PushEventPayloadCgBuilder commit(Consumer<PushEventCommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new PushEventCommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit details for the push.
     */
    public PushEventPayloadCgBuilder commit(PushEventCommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ref (branch or tag) involved in the push.
     */
    public PushEventPayloadCgBuilder ref(Consumer<PushEventRefCgBuilder> selection) {
        return $_field("ref", new PushEventRefCgBuilder(), selection);
    }

    /**
     * Ref (branch or tag) involved in the push.
     */
    public PushEventPayloadCgBuilder ref(PushEventRefCgBuilder selection) {
        return $_field("ref", selection);
    }

    /**
     * Ref (branch or tag) involved in the push.
     */
    public PushEventPayloadCgBuilder ref(Consumer<PushEventRefCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", new PushEventRefCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ref (branch or tag) involved in the push.
     */
    public PushEventPayloadCgBuilder ref(PushEventRefCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
