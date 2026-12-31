package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Completion status of tasks
 */
public class TaskCompletionStatusCgBuilder extends CgTypeBuilder<TaskCompletionStatusCgBuilder> {

    public TaskCompletionStatusCgBuilder() {
        super("TaskCompletionStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TaskCompletionStatusCgBuilder $_addAllFields() {
        $_field("completedCount");
        $_field("count");
        return this;
    }

    /**
     * Number of completed tasks.
     */
    public TaskCompletionStatusCgBuilder completedCount() {
        return $_field("completedCount");
    }

    /**
     * Number of completed tasks.
     */
    public TaskCompletionStatusCgBuilder completedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of total tasks.
     */
    public TaskCompletionStatusCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of total tasks.
     */
    public TaskCompletionStatusCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }
}
