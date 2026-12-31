package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A pending write associated with a Duo Workflow checkpoint.
 */
public class DuoWorkflowCheckpointWriteCgBuilder extends CgTypeBuilder<DuoWorkflowCheckpointWriteCgBuilder> {

    public DuoWorkflowCheckpointWriteCgBuilder() {
        super("DuoWorkflowCheckpointWrite");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowCheckpointWriteCgBuilder $_addAllFields() {
        $_field("channel");
        $_field("data");
        $_field("id");
        $_field("idx");
        $_field("task");
        $_field("threadTs");
        $_field("writeType");
        return this;
    }

    /**
     * LangGraph channel the write was made to.
     */
    public DuoWorkflowCheckpointWriteCgBuilder channel() {
        return $_field("channel");
    }

    /**
     * LangGraph channel the write was made to.
     */
    public DuoWorkflowCheckpointWriteCgBuilder channel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("channel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Write data.
     */
    public DuoWorkflowCheckpointWriteCgBuilder data() {
        return $_field("data");
    }

    /**
     * Write data.
     */
    public DuoWorkflowCheckpointWriteCgBuilder data(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("data", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the checkpoint write.
     */
    public DuoWorkflowCheckpointWriteCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the checkpoint write.
     */
    public DuoWorkflowCheckpointWriteCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Index of the write within the task.
     */
    public DuoWorkflowCheckpointWriteCgBuilder idx() {
        return $_field("idx");
    }

    /**
     * Index of the write within the task.
     */
    public DuoWorkflowCheckpointWriteCgBuilder idx(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("idx", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LangGraph task identifier the write was made for.
     */
    public DuoWorkflowCheckpointWriteCgBuilder task() {
        return $_field("task");
    }

    /**
     * LangGraph task identifier the write was made for.
     */
    public DuoWorkflowCheckpointWriteCgBuilder task(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("task", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LangGraph thread timestamp identifier the write belongs to.
     */
    public DuoWorkflowCheckpointWriteCgBuilder threadTs() {
        return $_field("threadTs");
    }

    /**
     * LangGraph thread timestamp identifier the write belongs to.
     */
    public DuoWorkflowCheckpointWriteCgBuilder threadTs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("threadTs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Serialization type of the write data.
     */
    public DuoWorkflowCheckpointWriteCgBuilder writeType() {
        return $_field("writeType");
    }

    /**
     * Serialization type of the write data.
     */
    public DuoWorkflowCheckpointWriteCgBuilder writeType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("writeType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
