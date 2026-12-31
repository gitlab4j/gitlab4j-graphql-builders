package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Events that describe the history and progress of a GitLab Duo Agent Platform session
 */
public class DuoWorkflowEventCgBuilder extends CgTypeBuilder<DuoWorkflowEventCgBuilder> {

    public DuoWorkflowEventCgBuilder() {
        super("DuoWorkflowEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowEventCgBuilder $_addAllFields() {
        $_field("compressedCheckpoint");
        $_field("errors");
        $_field("metadata");
        $_field("parentTs");
        $_field("threadTs");
        $_field("workflowDefinition");
        $_field("workflowGoal");
        $_field("workflowStatus");
        return this;
    }

    /**
     * Checkpoint of the event. Deprecated in GitLab 18.7: Checkpoints are big &amp; contain internal langgraph details.
     *
     * @deprecated Checkpoints are big &amp; contain internal langgraph details. Deprecated in GitLab 18.7.
     */
    @Deprecated
    public DuoWorkflowEventCgBuilder checkpoint() {
        return $_field("checkpoint");
    }

    /**
     * Checkpoint of the event. Deprecated in GitLab 18.7: Checkpoints are big &amp; contain internal langgraph details.
     *
     * @deprecated Checkpoints are big &amp; contain internal langgraph details. Deprecated in GitLab 18.7.
     */
    @Deprecated
    public DuoWorkflowEventCgBuilder checkpoint(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checkpoint", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LangGraph checkpoint namespace this checkpoint belongs to. Blank for the session's own top-level checkpoint lineage; this field only ever surfaces that lineage (via first_checkpoint/latest_checkpoint), never a nested subgraph invocation's own. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder checkpointNs() {
        return $_field("checkpointNs");
    }

    /**
     * LangGraph checkpoint namespace this checkpoint belongs to. Blank for the session's own top-level checkpoint lineage; this field only ever surfaces that lineage (via first_checkpoint/latest_checkpoint), never a nested subgraph invocation's own. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder checkpointNs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checkpointNs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pending writes associated with the checkpoint, e.g. interrupts awaiting resumption. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder checkpointWrites(Consumer<DuoWorkflowCheckpointWriteCgBuilder> selection) {
        return $_field("checkpointWrites", new DuoWorkflowCheckpointWriteCgBuilder(), selection);
    }

    /**
     * Pending writes associated with the checkpoint, e.g. interrupts awaiting resumption. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder checkpointWrites(DuoWorkflowCheckpointWriteCgBuilder selection) {
        return $_field("checkpointWrites", selection);
    }

    /**
     * Pending writes associated with the checkpoint, e.g. interrupts awaiting resumption. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder checkpointWrites(Consumer<DuoWorkflowCheckpointWriteCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checkpointWrites", new DuoWorkflowCheckpointWriteCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pending writes associated with the checkpoint, e.g. interrupts awaiting resumption. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder checkpointWrites(DuoWorkflowCheckpointWriteCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checkpointWrites", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Checkpoint of the event, zlib-compressed and Base64-encoded.
     */
    public DuoWorkflowEventCgBuilder compressedCheckpoint() {
        return $_field("compressedCheckpoint");
    }

    /**
     * Checkpoint of the event, zlib-compressed and Base64-encoded.
     */
    public DuoWorkflowEventCgBuilder compressedCheckpoint(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("compressedCheckpoint", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compaction group this checkpoint belongs to. The writer bumps it on every compaction and resets it when its process restarts, so a client that resumes a session must read it back from here to keep numbering the groups correctly. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder currentThread() {
        return $_field("currentThread");
    }

    /**
     * Compaction group this checkpoint belongs to. The writer bumps it on every compaction and resets it when its process restarts, so a client that resumes a session must read it back from here to keep numbering the groups correctly. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder currentThread(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentThread", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Messages from the ui_chat_log for the checkpoint.
     */
    public DuoWorkflowEventCgBuilder duoMessages(Consumer<DuoMessageCgBuilder> selection) {
        return $_field("duoMessages", new DuoMessageCgBuilder(), selection);
    }

    /**
     * Messages from the ui_chat_log for the checkpoint.
     */
    public DuoWorkflowEventCgBuilder duoMessages(DuoMessageCgBuilder selection) {
        return $_field("duoMessages", selection);
    }

    /**
     * Messages from the ui_chat_log for the checkpoint.
     */
    public DuoWorkflowEventCgBuilder duoMessages(Consumer<DuoMessageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoMessages", new DuoMessageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Messages from the ui_chat_log for the checkpoint.
     */
    public DuoWorkflowEventCgBuilder duoMessages(DuoMessageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoMessages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Message errors.
     */
    public DuoWorkflowEventCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Message errors.
     */
    public DuoWorkflowEventCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Granular status of the session's execution. Introduced in GitLab 17.10: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder executionStatus() {
        return $_field("executionStatus");
    }

    /**
     * Granular status of the session's execution. Introduced in GitLab 17.10: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder executionStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("executionStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most recent message from the ui_chat_log for the checkpoint. Cheaper than duoMessages for list previews: it reads only the latest message instead of the full chat log. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder lastDuoMessage(Consumer<DuoMessageCgBuilder> selection) {
        return $_field("lastDuoMessage", new DuoMessageCgBuilder(), selection);
    }

    /**
     * Most recent message from the ui_chat_log for the checkpoint. Cheaper than duoMessages for list previews: it reads only the latest message instead of the full chat log. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder lastDuoMessage(DuoMessageCgBuilder selection) {
        return $_field("lastDuoMessage", selection);
    }

    /**
     * Most recent message from the ui_chat_log for the checkpoint. Cheaper than duoMessages for list previews: it reads only the latest message instead of the full chat log. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder lastDuoMessage(Consumer<DuoMessageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoMessage", new DuoMessageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most recent message from the ui_chat_log for the checkpoint. Cheaper than duoMessages for list previews: it reads only the latest message instead of the full chat log. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowEventCgBuilder lastDuoMessage(DuoMessageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoMessage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata associated with the event.
     */
    public DuoWorkflowEventCgBuilder metadata() {
        return $_field("metadata");
    }

    /**
     * Metadata associated with the event.
     */
    public DuoWorkflowEventCgBuilder metadata(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UUID v7 timestamp identifier of the parent message for branched conversations or responses.
     */
    public DuoWorkflowEventCgBuilder parentTs() {
        return $_field("parentTs");
    }

    /**
     * UUID v7 timestamp identifier of the parent message for branched conversations or responses.
     */
    public DuoWorkflowEventCgBuilder parentTs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentTs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UUID v7 timestamp identifier for the conversation thread/session in LangGraph state management.
     */
    public DuoWorkflowEventCgBuilder threadTs() {
        return $_field("threadTs");
    }

    /**
     * UUID v7 timestamp identifier for the conversation thread/session in LangGraph state management.
     */
    public DuoWorkflowEventCgBuilder threadTs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("threadTs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform flow type based on its capabilities.
     */
    public DuoWorkflowEventCgBuilder workflowDefinition() {
        return $_field("workflowDefinition");
    }

    /**
     * GitLab Duo Agent Platform flow type based on its capabilities.
     */
    public DuoWorkflowEventCgBuilder workflowDefinition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowDefinition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Goal of the session.
     */
    public DuoWorkflowEventCgBuilder workflowGoal() {
        return $_field("workflowGoal");
    }

    /**
     * Goal of the session.
     */
    public DuoWorkflowEventCgBuilder workflowGoal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowGoal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the session.
     */
    public DuoWorkflowEventCgBuilder workflowStatus() {
        return $_field("workflowStatus");
    }

    /**
     * Status of the session.
     */
    public DuoWorkflowEventCgBuilder workflowStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowStatus", new CgFieldBuilder.WithoutArgs(), options);
    }
}
