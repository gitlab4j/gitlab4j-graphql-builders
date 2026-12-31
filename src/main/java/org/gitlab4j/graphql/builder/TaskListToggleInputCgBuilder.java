package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Toggles a single task list item checkbox instead of replacing the full Markdown source.
 */
public class TaskListToggleInputCgBuilder extends CgInputBuilder<TaskListToggleInputCgBuilder> {

    public TaskListToggleInputCgBuilder() {
        super("TaskListToggleInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public TaskListToggleInputCgBuilder $_addAllFields() {
        $_field("checked");
        $_field("lineSource");
        $_field("lineSourcepos");
        return this;
    }

    /**
     * Indicates the state the task list item should be toggled to.
     */
    public TaskListToggleInputCgBuilder checked() {
        return $_field("checked");
    }

    /**
     * Indicates the state the task list item should be toggled to.
     */
    public TaskListToggleInputCgBuilder checked(Consumer<CgInputFieldBuilder> options) {
        return $_field("checked", options);
    }

    /**
     * Full Markdown source of the line containing the task list item; used to detect concurrent edits.
     */
    public TaskListToggleInputCgBuilder lineSource() {
        return $_field("lineSource");
    }

    /**
     * Full Markdown source of the line containing the task list item; used to detect concurrent edits.
     */
    public TaskListToggleInputCgBuilder lineSource(Consumer<CgInputFieldBuilder> options) {
        return $_field("lineSource", options);
    }

    /**
     * Source position of the task list item in the Markdown source; for example, `5:1-5:14`.
     */
    public TaskListToggleInputCgBuilder lineSourcepos() {
        return $_field("lineSourcepos");
    }

    /**
     * Source position of the task list item in the Markdown source; for example, `5:1-5:14`.
     */
    public TaskListToggleInputCgBuilder lineSourcepos(Consumer<CgInputFieldBuilder> options) {
        return $_field("lineSourcepos", options);
    }
}
