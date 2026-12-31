package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a description widget
 */
public class WorkItemWidgetDescriptionCgBuilder extends CgTypeBuilder<WorkItemWidgetDescriptionCgBuilder> {

    public WorkItemWidgetDescriptionCgBuilder() {
        super("WorkItemWidgetDescription");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDescriptionCgBuilder $_addAllFields() {
        $_field("description");
        $_field("descriptionHtml");
        $_field("edited");
        $_field("lastEditedAt");
        $_field("type");
        return this;
    }

    /**
     * Description of the work item.
     */
    public WorkItemWidgetDescriptionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the work item.
     */
    public WorkItemWidgetDescriptionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public WorkItemWidgetDescriptionCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public WorkItemWidgetDescriptionCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the description has been edited since the work item was created.
     */
    public WorkItemWidgetDescriptionCgBuilder edited() {
        return $_field("edited");
    }

    /**
     * Whether the description has been edited since the work item was created.
     */
    public WorkItemWidgetDescriptionCgBuilder edited(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edited", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the work item's description was last edited.
     */
    public WorkItemWidgetDescriptionCgBuilder lastEditedAt() {
        return $_field("lastEditedAt");
    }

    /**
     * Timestamp of when the work item's description was last edited.
     */
    public WorkItemWidgetDescriptionCgBuilder lastEditedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that made the last edit to the work item's description.
     */
    public WorkItemWidgetDescriptionCgBuilder lastEditedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("lastEditedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that made the last edit to the work item's description.
     */
    public WorkItemWidgetDescriptionCgBuilder lastEditedBy(UserCoreCgBuilder selection) {
        return $_field("lastEditedBy", selection);
    }

    /**
     * User that made the last edit to the work item's description.
     */
    public WorkItemWidgetDescriptionCgBuilder lastEditedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that made the last edit to the work item's description.
     */
    public WorkItemWidgetDescriptionCgBuilder lastEditedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Task completion status of the work item.
     */
    public WorkItemWidgetDescriptionCgBuilder taskCompletionStatus(Consumer<TaskCompletionStatusCgBuilder> selection) {
        return $_field("taskCompletionStatus", new TaskCompletionStatusCgBuilder(), selection);
    }

    /**
     * Task completion status of the work item.
     */
    public WorkItemWidgetDescriptionCgBuilder taskCompletionStatus(TaskCompletionStatusCgBuilder selection) {
        return $_field("taskCompletionStatus", selection);
    }

    /**
     * Task completion status of the work item.
     */
    public WorkItemWidgetDescriptionCgBuilder taskCompletionStatus(Consumer<TaskCompletionStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("taskCompletionStatus", new TaskCompletionStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Task completion status of the work item.
     */
    public WorkItemWidgetDescriptionCgBuilder taskCompletionStatus(TaskCompletionStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("taskCompletionStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDescriptionCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDescriptionCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
