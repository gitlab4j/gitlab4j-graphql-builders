package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a work item
 */
public class WorkItemPermissionsCgBuilder extends CgTypeBuilder<WorkItemPermissionsCgBuilder> {

    public WorkItemPermissionsCgBuilder() {
        super("WorkItemPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemPermissionsCgBuilder $_addAllFields() {
        $_field("adminParentLink");
        $_field("adminWorkItem");
        $_field("adminWorkItemLink");
        $_field("blockedWorkItems");
        $_field("cloneWorkItem");
        $_field("createNote");
        $_field("deleteWorkItem");
        $_field("markNoteAsInternal");
        $_field("moveWorkItem");
        $_field("readWorkItem");
        $_field("reportSpam");
        $_field("setWorkItemMetadata");
        $_field("summarizeComments");
        $_field("updateWorkItem");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_parent_link` on this resource
     */
    public WorkItemPermissionsCgBuilder adminParentLink() {
        return $_field("adminParentLink");
    }

    /**
     * If `true`, the user can perform `admin_parent_link` on this resource
     */
    public WorkItemPermissionsCgBuilder adminParentLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminParentLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder adminWorkItem() {
        return $_field("adminWorkItem");
    }

    /**
     * If `true`, the user can perform `admin_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder adminWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_work_item_link` on this resource
     */
    public WorkItemPermissionsCgBuilder adminWorkItemLink() {
        return $_field("adminWorkItemLink");
    }

    /**
     * If `true`, the user can perform `admin_work_item_link` on this resource
     */
    public WorkItemPermissionsCgBuilder adminWorkItemLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminWorkItemLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `blocked_work_items` on the work item.
     */
    public WorkItemPermissionsCgBuilder blockedWorkItems() {
        return $_field("blockedWorkItems");
    }

    /**
     * If `true`, the user can perform `blocked_work_items` on the work item.
     */
    public WorkItemPermissionsCgBuilder blockedWorkItems(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedWorkItems", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `clone_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder cloneWorkItem() {
        return $_field("cloneWorkItem");
    }

    /**
     * If `true`, the user can perform `clone_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder cloneWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cloneWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public WorkItemPermissionsCgBuilder createNote() {
        return $_field("createNote");
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public WorkItemPermissionsCgBuilder createNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `delete_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder deleteWorkItem() {
        return $_field("deleteWorkItem");
    }

    /**
     * If `true`, the user can perform `delete_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder deleteWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `mark_note_as_internal` on this resource
     */
    public WorkItemPermissionsCgBuilder markNoteAsInternal() {
        return $_field("markNoteAsInternal");
    }

    /**
     * If `true`, the user can perform `mark_note_as_internal` on this resource
     */
    public WorkItemPermissionsCgBuilder markNoteAsInternal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markNoteAsInternal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `move_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder moveWorkItem() {
        return $_field("moveWorkItem");
    }

    /**
     * If `true`, the user can perform `move_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder moveWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("moveWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder readWorkItem() {
        return $_field("readWorkItem");
    }

    /**
     * If `true`, the user can perform `read_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder readWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `report_spam` on this resource
     */
    public WorkItemPermissionsCgBuilder reportSpam() {
        return $_field("reportSpam");
    }

    /**
     * If `true`, the user can perform `report_spam` on this resource
     */
    public WorkItemPermissionsCgBuilder reportSpam(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportSpam", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `set_work_item_metadata` on this resource
     */
    public WorkItemPermissionsCgBuilder setWorkItemMetadata() {
        return $_field("setWorkItemMetadata");
    }

    /**
     * If `true`, the user can perform `set_work_item_metadata` on this resource
     */
    public WorkItemPermissionsCgBuilder setWorkItemMetadata(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("setWorkItemMetadata", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `summarize_comments` on this resource
     */
    public WorkItemPermissionsCgBuilder summarizeComments() {
        return $_field("summarizeComments");
    }

    /**
     * If `true`, the user can perform `summarize_comments` on this resource
     */
    public WorkItemPermissionsCgBuilder summarizeComments(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summarizeComments", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder updateWorkItem() {
        return $_field("updateWorkItem");
    }

    /**
     * If `true`, the user can perform `update_work_item` on this resource
     */
    public WorkItemPermissionsCgBuilder updateWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }
}
