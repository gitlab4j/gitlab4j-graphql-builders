package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemConvertTaskInputCgBuilder extends CgInputBuilder<WorkItemConvertTaskInputCgBuilder> {

    public WorkItemConvertTaskInputCgBuilder() {
        super("WorkItemConvertTaskInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemConvertTaskInputCgBuilder $_addAllFields() {
        $_field("lineNumberEnd");
        $_field("lineNumberStart");
        $_field("lockVersion");
        $_field("title");
        $_field("workItemTypeId");
        return this;
    }

    /**
     * Last line in the Markdown source that defines the list item task.
     */
    public WorkItemConvertTaskInputCgBuilder lineNumberEnd() {
        return $_field("lineNumberEnd");
    }

    /**
     * Last line in the Markdown source that defines the list item task.
     */
    public WorkItemConvertTaskInputCgBuilder lineNumberEnd(Consumer<CgInputFieldBuilder> options) {
        return $_field("lineNumberEnd", options);
    }

    /**
     * First line in the Markdown source that defines the list item task.
     */
    public WorkItemConvertTaskInputCgBuilder lineNumberStart() {
        return $_field("lineNumberStart");
    }

    /**
     * First line in the Markdown source that defines the list item task.
     */
    public WorkItemConvertTaskInputCgBuilder lineNumberStart(Consumer<CgInputFieldBuilder> options) {
        return $_field("lineNumberStart", options);
    }

    /**
     * Current lock version of the work item containing the task in the description.
     */
    public WorkItemConvertTaskInputCgBuilder lockVersion() {
        return $_field("lockVersion");
    }

    /**
     * Current lock version of the work item containing the task in the description.
     */
    public WorkItemConvertTaskInputCgBuilder lockVersion(Consumer<CgInputFieldBuilder> options) {
        return $_field("lockVersion", options);
    }

    /**
     * Full string of the task to be replaced. New title for the created work item.
     */
    public WorkItemConvertTaskInputCgBuilder title() {
        return $_field("title");
    }

    /**
     * Full string of the task to be replaced. New title for the created work item.
     */
    public WorkItemConvertTaskInputCgBuilder title(Consumer<CgInputFieldBuilder> options) {
        return $_field("title", options);
    }

    /**
     * Global ID of the work item type used to create the new work item.
     */
    public WorkItemConvertTaskInputCgBuilder workItemTypeId() {
        return $_field("workItemTypeId");
    }

    /**
     * Global ID of the work item type used to create the new work item.
     */
    public WorkItemConvertTaskInputCgBuilder workItemTypeId(Consumer<CgInputFieldBuilder> options) {
        return $_field("workItemTypeId", options);
    }
}
