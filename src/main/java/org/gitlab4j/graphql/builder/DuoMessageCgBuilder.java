package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A message in a Duo Workflow chat log
 */
public class DuoMessageCgBuilder extends CgTypeBuilder<DuoMessageCgBuilder> {

    public DuoMessageCgBuilder() {
        super("DuoMessage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoMessageCgBuilder $_addAllFields() {
        $_field("content");
        $_field("correlationId");
        $_field("messageId");
        $_field("messageType");
        $_field("role");
        $_field("status");
        $_field("timestamp");
        $_field("toolInfo");
        return this;
    }

    /**
     * Additional context items attached to the message.
     */
    public DuoMessageCgBuilder additionalContext(Consumer<AiAdditionalContextCgBuilder> selection) {
        return $_field("additionalContext", new AiAdditionalContextCgBuilder(), selection);
    }

    /**
     * Additional context items attached to the message.
     */
    public DuoMessageCgBuilder additionalContext(AiAdditionalContextCgBuilder selection) {
        return $_field("additionalContext", selection);
    }

    /**
     * Additional context items attached to the message.
     */
    public DuoMessageCgBuilder additionalContext(Consumer<AiAdditionalContextCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additionalContext", new AiAdditionalContextCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional context items attached to the message.
     */
    public DuoMessageCgBuilder additionalContext(AiAdditionalContextCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additionalContext", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The count of alternative branches for a user message -1 (the currently displayed branch). A thread can have multiple branches when a message is retried, and a new branch is created with the same parent_ts as the message being retried.Returns `null` on every message, if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoMessageCgBuilder alternativeCount() {
        return $_field("alternativeCount");
    }

    /**
     * The count of alternative branches for a user message -1 (the currently displayed branch). A thread can have multiple branches when a message is retried, and a new branch is created with the same parent_ts as the message being retried.Returns `null` on every message, if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoMessageCgBuilder alternativeCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("alternativeCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Component name associated with the message. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoMessageCgBuilder componentName() {
        return $_field("componentName");
    }

    /**
     * Component name associated with the message. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoMessageCgBuilder componentName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("componentName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content of the message.
     */
    public DuoMessageCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the message.
     */
    public DuoMessageCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional client-supplied identifier echoed back to correlate this message with the request that initiated it.
     */
    public DuoMessageCgBuilder correlationId() {
        return $_field("correlationId");
    }

    /**
     * Optional client-supplied identifier echoed back to correlate this message with the request that initiated it.
     */
    public DuoMessageCgBuilder correlationId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("correlationId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Opaque identifier for the message, assigned by the workflow executor.
     */
    public DuoMessageCgBuilder messageId() {
        return $_field("messageId");
    }

    /**
     * Opaque identifier for the message, assigned by the workflow executor.
     */
    public DuoMessageCgBuilder messageId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("messageId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sub-type of the message, used to discriminate among messages of the same type. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoMessageCgBuilder messageSubType() {
        return $_field("messageSubType");
    }

    /**
     * Sub-type of the message, used to discriminate among messages of the same type. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoMessageCgBuilder messageSubType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("messageSubType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the message.
     */
    public DuoMessageCgBuilder messageType() {
        return $_field("messageType");
    }

    /**
     * Type of the message.
     */
    public DuoMessageCgBuilder messageType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("messageType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the checkpoint preceding the one that introduced the message, which is the point a client resumes the session from to regenerate it. Returns `null` if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoMessageCgBuilder parentTs() {
        return $_field("parentTs");
    }

    /**
     * Identifier of the checkpoint preceding the one that introduced the message, which is the point a client resumes the session from to regenerate it. Returns `null` if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoMessageCgBuilder parentTs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentTs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role of the message.
     */
    public DuoMessageCgBuilder role() {
        return $_field("role");
    }

    /**
     * Role of the message.
     */
    public DuoMessageCgBuilder role(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("role", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the message.
     */
    public DuoMessageCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the message.
     */
    public DuoMessageCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subsession ID associated with the message. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoMessageCgBuilder subsessionId() {
        return $_field("subsessionId");
    }

    /**
     * Subsession ID associated with the message. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoMessageCgBuilder subsessionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subsessionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the checkpoint that introduced the message. Returns `null` if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoMessageCgBuilder threadTs() {
        return $_field("threadTs");
    }

    /**
     * Identifier of the checkpoint that introduced the message. Returns `null` if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoMessageCgBuilder threadTs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("threadTs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the message.
     */
    public DuoMessageCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * Timestamp of the message.
     */
    public DuoMessageCgBuilder timestamp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timestamp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tool information for the message.
     */
    public DuoMessageCgBuilder toolInfo() {
        return $_field("toolInfo");
    }

    /**
     * Tool information for the message.
     */
    public DuoMessageCgBuilder toolInfo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolInfo", new CgFieldBuilder.WithoutArgs(), options);
    }
}
