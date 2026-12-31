package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TimelogCgBuilder extends CgTypeBuilder<TimelogCgBuilder> {

    public TimelogCgBuilder() {
        super("Timelog");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimelogCgBuilder $_addAllFields() {
        $_field("id");
        $_field("spentAt");
        $_field("summary");
        $_field("timeSpent");
        return this;
    }

    /**
     * Internal ID of the timelog.
     */
    public TimelogCgBuilder id() {
        return $_field("id");
    }

    /**
     * Internal ID of the timelog.
     */
    public TimelogCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue that logged time was added to.
     */
    public TimelogCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issue that logged time was added to.
     */
    public TimelogCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issue that logged time was added to.
     */
    public TimelogCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue that logged time was added to.
     */
    public TimelogCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request that logged time was added to.
     */
    public TimelogCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Merge request that logged time was added to.
     */
    public TimelogCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * Merge request that logged time was added to.
     */
    public TimelogCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request that logged time was added to.
     */
    public TimelogCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Note where the quick action was executed to add the logged time.
     */
    public TimelogCgBuilder note(Consumer<NoteCgBuilder> selection) {
        return $_field("note", new NoteCgBuilder(), selection);
    }

    /**
     * Note where the quick action was executed to add the logged time.
     */
    public TimelogCgBuilder note(NoteCgBuilder selection) {
        return $_field("note", selection);
    }

    /**
     * Note where the quick action was executed to add the logged time.
     */
    public TimelogCgBuilder note(Consumer<NoteCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", new NoteCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Note where the quick action was executed to add the logged time.
     */
    public TimelogCgBuilder note(NoteCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target project of the timelog merge request or issue.
     */
    public TimelogCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Target project of the timelog merge request or issue.
     */
    public TimelogCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Target project of the timelog merge request or issue.
     */
    public TimelogCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target project of the timelog merge request or issue.
     */
    public TimelogCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the time tracked was spent at.
     */
    public TimelogCgBuilder spentAt() {
        return $_field("spentAt");
    }

    /**
     * Timestamp of when the time tracked was spent at.
     */
    public TimelogCgBuilder spentAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("spentAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of how the time was spent.
     */
    public TimelogCgBuilder summary() {
        return $_field("summary");
    }

    /**
     * Summary of how the time was spent.
     */
    public TimelogCgBuilder summary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time spent displayed in seconds.
     */
    public TimelogCgBuilder timeSpent() {
        return $_field("timeSpent");
    }

    /**
     * Time spent displayed in seconds.
     */
    public TimelogCgBuilder timeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that logged the time.
     */
    public TimelogCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that logged the time.
     */
    public TimelogCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that logged the time.
     */
    public TimelogCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that logged the time.
     */
    public TimelogCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public TimelogCgBuilder userPermissions(Consumer<TimelogPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new TimelogPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public TimelogCgBuilder userPermissions(TimelogPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public TimelogCgBuilder userPermissions(Consumer<TimelogPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new TimelogPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public TimelogCgBuilder userPermissions(TimelogPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
