package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemTimelogCgBuilder extends CgTypeBuilder<WorkItemTimelogCgBuilder> {

    public WorkItemTimelogCgBuilder() {
        super("WorkItemTimelog");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemTimelogCgBuilder $_addAllFields() {
        $_field("id");
        $_field("spentAt");
        $_field("summary");
        $_field("timeSpent");
        return this;
    }

    /**
     * Internal ID of the timelog.
     */
    public WorkItemTimelogCgBuilder id() {
        return $_field("id");
    }

    /**
     * Internal ID of the timelog.
     */
    public WorkItemTimelogCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Note where the quick action was executed to add the logged time.
     */
    public WorkItemTimelogCgBuilder note(Consumer<NoteCgBuilder> selection) {
        return $_field("note", new NoteCgBuilder(), selection);
    }

    /**
     * Note where the quick action was executed to add the logged time.
     */
    public WorkItemTimelogCgBuilder note(NoteCgBuilder selection) {
        return $_field("note", selection);
    }

    /**
     * Note where the quick action was executed to add the logged time.
     */
    public WorkItemTimelogCgBuilder note(Consumer<NoteCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", new NoteCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Note where the quick action was executed to add the logged time.
     */
    public WorkItemTimelogCgBuilder note(NoteCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the time tracked was spent at.
     */
    public WorkItemTimelogCgBuilder spentAt() {
        return $_field("spentAt");
    }

    /**
     * Timestamp of when the time tracked was spent at.
     */
    public WorkItemTimelogCgBuilder spentAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("spentAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of how the time was spent.
     */
    public WorkItemTimelogCgBuilder summary() {
        return $_field("summary");
    }

    /**
     * Summary of how the time was spent.
     */
    public WorkItemTimelogCgBuilder summary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time spent displayed in seconds.
     */
    public WorkItemTimelogCgBuilder timeSpent() {
        return $_field("timeSpent");
    }

    /**
     * Time spent displayed in seconds.
     */
    public WorkItemTimelogCgBuilder timeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that logged the time.
     */
    public WorkItemTimelogCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that logged the time.
     */
    public WorkItemTimelogCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that logged the time.
     */
    public WorkItemTimelogCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that logged the time.
     */
    public WorkItemTimelogCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemTimelogCgBuilder userPermissions(Consumer<TimelogPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new TimelogPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemTimelogCgBuilder userPermissions(TimelogPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemTimelogCgBuilder userPermissions(Consumer<TimelogPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new TimelogPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemTimelogCgBuilder userPermissions(TimelogPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
