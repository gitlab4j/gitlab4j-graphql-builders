package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representing a to-do entry
 */
public class TodoCgBuilder extends CgTypeBuilder<TodoCgBuilder> {

    public TodoCgBuilder() {
        super("Todo");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TodoCgBuilder $_addAllFields() {
        $_field("action");
        $_field("body");
        $_field("createdAt");
        $_field("id", "TodoID");
        $_field("memberAccessType");
        $_field("snoozedUntil");
        $_field("state");
        $_field("targetType");
        $_field("targetUrl");
        $_field("transferFailedRetryUrl");
        $_field("transferFailureReason");
        return this;
    }

    /**
     * Action of the to-do item.
     */
    public TodoCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action of the to-do item.
     */
    public TodoCgBuilder action(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the to-do item.
     */
    public TodoCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the to-do item.
     */
    public TodoCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the to-do item.
     */
    public TodoCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the to-do item.
     */
    public TodoCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Body of the to-do item.
     */
    public TodoCgBuilder body() {
        return $_field("body");
    }

    /**
     * Body of the to-do item.
     */
    public TodoCgBuilder body(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("body", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the to-do item was created.
     */
    public TodoCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the to-do item was created.
     */
    public TodoCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the to-do item is associated with.
     */
    public TodoCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group the to-do item is associated with.
     */
    public TodoCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group the to-do item is associated with.
     */
    public TodoCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the to-do item is associated with.
     */
    public TodoCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the to-do item.
     */
    public TodoCgBuilder id() {
        return $_field("id", "TodoID");
    }

    /**
     * ID of the to-do item.
     */
    public TodoCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", "TodoID", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Access type of access request to-do items.
     */
    public TodoCgBuilder memberAccessType() {
        return $_field("memberAccessType");
    }

    /**
     * Access type of access request to-do items.
     */
    public TodoCgBuilder memberAccessType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberAccessType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Note which created the to-do item.
     */
    public TodoCgBuilder note(Consumer<NoteCgBuilder> selection) {
        return $_field("note", new NoteCgBuilder(), selection);
    }

    /**
     * Note which created the to-do item.
     */
    public TodoCgBuilder note(NoteCgBuilder selection) {
        return $_field("note", selection);
    }

    /**
     * Note which created the to-do item.
     */
    public TodoCgBuilder note(Consumer<NoteCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", new NoteCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Note which created the to-do item.
     */
    public TodoCgBuilder note(NoteCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the to-do item is associated with.
     */
    public TodoCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the to-do item is associated with.
     */
    public TodoCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the to-do item is associated with.
     */
    public TodoCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the to-do item is associated with.
     */
    public TodoCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time until when the todo is snoozed.
     */
    public TodoCgBuilder snoozedUntil() {
        return $_field("snoozedUntil");
    }

    /**
     * Time until when the todo is snoozed.
     */
    public TodoCgBuilder snoozedUntil(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snoozedUntil", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the to-do item.
     */
    public TodoCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the to-do item.
     */
    public TodoCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target of the to-do item. Deprecated in GitLab 17.4: Under certain circumstances, the `target` field on a to-do item can be `null`. The GraphQL schema currently declares `target` field as non-nullable. Use the new `target_entity` field instead.
     *
     * @deprecated Under certain circumstances, the `target` field on a to-do item can be `null`. The GraphQL schema currently declares `target` field as non-nullable. Use the new `target_entity` field instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public TodoCgBuilder target(Consumer<TodoableCgBuilder> selection) {
        return $_field("target", new TodoableCgBuilder(), selection);
    }

    /**
     * Target of the to-do item. Deprecated in GitLab 17.4: Under certain circumstances, the `target` field on a to-do item can be `null`. The GraphQL schema currently declares `target` field as non-nullable. Use the new `target_entity` field instead.
     *
     * @deprecated Under certain circumstances, the `target` field on a to-do item can be `null`. The GraphQL schema currently declares `target` field as non-nullable. Use the new `target_entity` field instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public TodoCgBuilder target(TodoableCgBuilder selection) {
        return $_field("target", selection);
    }

    /**
     * Target of the to-do item. Deprecated in GitLab 17.4: Under certain circumstances, the `target` field on a to-do item can be `null`. The GraphQL schema currently declares `target` field as non-nullable. Use the new `target_entity` field instead.
     *
     * @deprecated Under certain circumstances, the `target` field on a to-do item can be `null`. The GraphQL schema currently declares `target` field as non-nullable. Use the new `target_entity` field instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public TodoCgBuilder target(Consumer<TodoableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", new TodoableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target of the to-do item. Deprecated in GitLab 17.4: Under certain circumstances, the `target` field on a to-do item can be `null`. The GraphQL schema currently declares `target` field as non-nullable. Use the new `target_entity` field instead.
     *
     * @deprecated Under certain circumstances, the `target` field on a to-do item can be `null`. The GraphQL schema currently declares `target` field as non-nullable. Use the new `target_entity` field instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public TodoCgBuilder target(TodoableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target of the to-do item.
     */
    public TodoCgBuilder targetEntity(Consumer<TodoableCgBuilder> selection) {
        return $_field("targetEntity", new TodoableCgBuilder(), selection);
    }

    /**
     * Target of the to-do item.
     */
    public TodoCgBuilder targetEntity(TodoableCgBuilder selection) {
        return $_field("targetEntity", selection);
    }

    /**
     * Target of the to-do item.
     */
    public TodoCgBuilder targetEntity(Consumer<TodoableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetEntity", new TodoableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target of the to-do item.
     */
    public TodoCgBuilder targetEntity(TodoableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetEntity", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target type of the to-do item.
     */
    public TodoCgBuilder targetType() {
        return $_field("targetType");
    }

    /**
     * Target type of the to-do item.
     */
    public TodoCgBuilder targetType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the to-do item target.
     */
    public TodoCgBuilder targetUrl() {
        return $_field("targetUrl");
    }

    /**
     * URL of the to-do item target.
     */
    public TodoCgBuilder targetUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL that retries a transfer-failed to-do item.
     */
    public TodoCgBuilder transferFailedRetryUrl() {
        return $_field("transferFailedRetryUrl");
    }

    /**
     * URL that retries a transfer-failed to-do item.
     */
    public TodoCgBuilder transferFailedRetryUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("transferFailedRetryUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the transfer failed, for a transfer-failed to-do item.
     */
    public TodoCgBuilder transferFailureReason() {
        return $_field("transferFailureReason");
    }

    /**
     * Reason the transfer failed, for a transfer-failed to-do item.
     */
    public TodoCgBuilder transferFailureReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("transferFailureReason", new CgFieldBuilder.WithoutArgs(), options);
    }
}
