package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a issue
 */
public class IssuePermissionsCgBuilder extends CgTypeBuilder<IssuePermissionsCgBuilder> {

    public IssuePermissionsCgBuilder() {
        super("IssuePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IssuePermissionsCgBuilder $_addAllFields() {
        $_field("adminIssue");
        $_field("adminIssueRelation");
        $_field("cloneIssue");
        $_field("createDesign");
        $_field("createNote");
        $_field("destroyDesign");
        $_field("moveDesign");
        $_field("moveIssue");
        $_field("readDesign");
        $_field("readIssue");
        $_field("reopenIssue");
        $_field("updateDesign");
        $_field("updateIssue");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_issue` on this resource
     */
    public IssuePermissionsCgBuilder adminIssue() {
        return $_field("adminIssue");
    }

    /**
     * If `true`, the user can perform `admin_issue` on this resource
     */
    public IssuePermissionsCgBuilder adminIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_issue_relation` on this resource
     */
    public IssuePermissionsCgBuilder adminIssueRelation() {
        return $_field("adminIssueRelation");
    }

    /**
     * If `true`, the user can perform `admin_issue_relation` on this resource
     */
    public IssuePermissionsCgBuilder adminIssueRelation(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminIssueRelation", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `clone_issue` on this resource
     */
    public IssuePermissionsCgBuilder cloneIssue() {
        return $_field("cloneIssue");
    }

    /**
     * If `true`, the user can perform `clone_issue` on this resource
     */
    public IssuePermissionsCgBuilder cloneIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cloneIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_design` on this resource
     */
    public IssuePermissionsCgBuilder createDesign() {
        return $_field("createDesign");
    }

    /**
     * If `true`, the user can perform `create_design` on this resource
     */
    public IssuePermissionsCgBuilder createDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public IssuePermissionsCgBuilder createNote() {
        return $_field("createNote");
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public IssuePermissionsCgBuilder createNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `destroy_design` on this resource
     */
    public IssuePermissionsCgBuilder destroyDesign() {
        return $_field("destroyDesign");
    }

    /**
     * If `true`, the user can perform `destroy_design` on this resource
     */
    public IssuePermissionsCgBuilder destroyDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `move_design` on this resource
     */
    public IssuePermissionsCgBuilder moveDesign() {
        return $_field("moveDesign");
    }

    /**
     * If `true`, the user can perform `move_design` on this resource
     */
    public IssuePermissionsCgBuilder moveDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("moveDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `move_issue` on this resource
     */
    public IssuePermissionsCgBuilder moveIssue() {
        return $_field("moveIssue");
    }

    /**
     * If `true`, the user can perform `move_issue` on this resource
     */
    public IssuePermissionsCgBuilder moveIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("moveIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_design` on this resource
     */
    public IssuePermissionsCgBuilder readDesign() {
        return $_field("readDesign");
    }

    /**
     * If `true`, the user can perform `read_design` on this resource
     */
    public IssuePermissionsCgBuilder readDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_issue` on this resource
     */
    public IssuePermissionsCgBuilder readIssue() {
        return $_field("readIssue");
    }

    /**
     * If `true`, the user can perform `read_issue` on this resource
     */
    public IssuePermissionsCgBuilder readIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `reopen_issue` on this resource
     */
    public IssuePermissionsCgBuilder reopenIssue() {
        return $_field("reopenIssue");
    }

    /**
     * If `true`, the user can perform `reopen_issue` on this resource
     */
    public IssuePermissionsCgBuilder reopenIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reopenIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_design` on this resource
     */
    public IssuePermissionsCgBuilder updateDesign() {
        return $_field("updateDesign");
    }

    /**
     * If `true`, the user can perform `update_design` on this resource
     */
    public IssuePermissionsCgBuilder updateDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_issue` on this resource
     */
    public IssuePermissionsCgBuilder updateIssue() {
        return $_field("updateIssue");
    }

    /**
     * If `true`, the user can perform `update_issue` on this resource
     */
    public IssuePermissionsCgBuilder updateIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateIssue", new CgFieldBuilder.WithoutArgs(), options);
    }
}
