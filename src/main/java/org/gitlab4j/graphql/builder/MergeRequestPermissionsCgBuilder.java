package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a merge request
 */
public class MergeRequestPermissionsCgBuilder extends CgTypeBuilder<MergeRequestPermissionsCgBuilder> {

    public MergeRequestPermissionsCgBuilder() {
        super("MergeRequestPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestPermissionsCgBuilder $_addAllFields() {
        $_field("adminMergeRequest");
        $_field("canApprove");
        $_field("canMerge");
        $_field("cherryPickOnCurrentMergeRequest");
        $_field("createNote");
        $_field("pushToSourceBranch");
        $_field("readMergeRequest");
        $_field("removeSourceBranch");
        $_field("revertOnCurrentMergeRequest");
        $_field("updateMergeRequest");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder adminMergeRequest() {
        return $_field("adminMergeRequest");
    }

    /**
     * If `true`, the user can perform `admin_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder adminMergeRequest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminMergeRequest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `can_approve` on this resource
     */
    public MergeRequestPermissionsCgBuilder canApprove() {
        return $_field("canApprove");
    }

    /**
     * If `true`, the user can perform `can_approve` on this resource
     */
    public MergeRequestPermissionsCgBuilder canApprove(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canApprove", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `can_merge` on this resource
     */
    public MergeRequestPermissionsCgBuilder canMerge() {
        return $_field("canMerge");
    }

    /**
     * If `true`, the user can perform `can_merge` on this resource
     */
    public MergeRequestPermissionsCgBuilder canMerge(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canMerge", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `cherry_pick_on_current_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder cherryPickOnCurrentMergeRequest() {
        return $_field("cherryPickOnCurrentMergeRequest");
    }

    /**
     * If `true`, the user can perform `cherry_pick_on_current_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder cherryPickOnCurrentMergeRequest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cherryPickOnCurrentMergeRequest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public MergeRequestPermissionsCgBuilder createNote() {
        return $_field("createNote");
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public MergeRequestPermissionsCgBuilder createNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `push_to_source_branch` on this resource
     */
    public MergeRequestPermissionsCgBuilder pushToSourceBranch() {
        return $_field("pushToSourceBranch");
    }

    /**
     * If `true`, the user can perform `push_to_source_branch` on this resource
     */
    public MergeRequestPermissionsCgBuilder pushToSourceBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushToSourceBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder readMergeRequest() {
        return $_field("readMergeRequest");
    }

    /**
     * If `true`, the user can perform `read_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder readMergeRequest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readMergeRequest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `remove_source_branch` on this resource
     */
    public MergeRequestPermissionsCgBuilder removeSourceBranch() {
        return $_field("removeSourceBranch");
    }

    /**
     * If `true`, the user can perform `remove_source_branch` on this resource
     */
    public MergeRequestPermissionsCgBuilder removeSourceBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("removeSourceBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `revert_on_current_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder revertOnCurrentMergeRequest() {
        return $_field("revertOnCurrentMergeRequest");
    }

    /**
     * If `true`, the user can perform `revert_on_current_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder revertOnCurrentMergeRequest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revertOnCurrentMergeRequest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder updateMergeRequest() {
        return $_field("updateMergeRequest");
    }

    /**
     * If `true`, the user can perform `update_merge_request` on this resource
     */
    public MergeRequestPermissionsCgBuilder updateMergeRequest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateMergeRequest", new CgFieldBuilder.WithoutArgs(), options);
    }
}
