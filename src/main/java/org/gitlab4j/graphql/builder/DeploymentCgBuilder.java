package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The deployment of an environment
 */
public class DeploymentCgBuilder extends CgTypeBuilder<DeploymentCgBuilder> {

    public DeploymentCgBuilder() {
        super("Deployment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("finishedAt");
        $_field("id");
        $_field("iid");
        $_field("pendingApprovalCount");
        $_field("ref");
        $_field("refPath");
        $_field("sha");
        $_field("status");
        $_field("tag");
        $_field("updatedAt");
        $_field("webPath");
        return this;
    }

    /**
     * Approval summary of the deployment.This field can only be resolved for one deployment in any single request.
     */
    public DeploymentCgBuilder approvalSummary(Consumer<DeploymentApprovalSummaryCgBuilder> selection) {
        return $_field("approvalSummary", new DeploymentApprovalSummaryCgBuilder(), selection);
    }

    /**
     * Approval summary of the deployment.This field can only be resolved for one deployment in any single request.
     */
    public DeploymentCgBuilder approvalSummary(DeploymentApprovalSummaryCgBuilder selection) {
        return $_field("approvalSummary", selection);
    }

    /**
     * Approval summary of the deployment.This field can only be resolved for one deployment in any single request.
     */
    public DeploymentCgBuilder approvalSummary(Consumer<DeploymentApprovalSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalSummary", new DeploymentApprovalSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval summary of the deployment.This field can only be resolved for one deployment in any single request.
     */
    public DeploymentCgBuilder approvalSummary(DeploymentApprovalSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalSummary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current approvals of the deployment.
     */
    public DeploymentCgBuilder approvals(Consumer<DeploymentApprovalCgBuilder> selection) {
        return $_field("approvals", new DeploymentApprovalCgBuilder(), selection);
    }

    /**
     * Current approvals of the deployment.
     */
    public DeploymentCgBuilder approvals(DeploymentApprovalCgBuilder selection) {
        return $_field("approvals", selection);
    }

    /**
     * Current approvals of the deployment.
     */
    public DeploymentCgBuilder approvals(Consumer<DeploymentApprovalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvals", new DeploymentApprovalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current approvals of the deployment.
     */
    public DeploymentCgBuilder approvals(DeploymentApprovalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvals", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit details of the deployment.
     */
    public DeploymentCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Commit details of the deployment.
     */
    public DeploymentCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Commit details of the deployment.
     */
    public DeploymentCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit details of the deployment.
     */
    public DeploymentCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the deployment record was created.
     */
    public DeploymentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the deployment record was created.
     */
    public DeploymentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the deployment finished.
     */
    public DeploymentCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * When the deployment finished.
     */
    public DeploymentCgBuilder finishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the deployment.
     */
    public DeploymentCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the deployment.
     */
    public DeploymentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project-level internal ID of the deployment.
     */
    public DeploymentCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Project-level internal ID of the deployment.
     */
    public DeploymentCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline job of the deployment.
     */
    public DeploymentCgBuilder job(Consumer<CiJobCgBuilder> selection) {
        return $_field("job", new CiJobCgBuilder(), selection);
    }

    /**
     * Pipeline job of the deployment.
     */
    public DeploymentCgBuilder job(CiJobCgBuilder selection) {
        return $_field("job", selection);
    }

    /**
     * Pipeline job of the deployment.
     */
    public DeploymentCgBuilder job(Consumer<CiJobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("job", new CiJobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline job of the deployment.
     */
    public DeploymentCgBuilder job(CiJobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("job", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of pending unified approvals on the deployment.
     */
    public DeploymentCgBuilder pendingApprovalCount() {
        return $_field("pendingApprovalCount");
    }

    /**
     * Number of pending unified approvals on the deployment.
     */
    public DeploymentCgBuilder pendingApprovalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pendingApprovalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git-Ref that the deployment ran on.
     */
    public DeploymentCgBuilder ref() {
        return $_field("ref");
    }

    /**
     * Git-Ref that the deployment ran on.
     */
    public DeploymentCgBuilder ref(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the Git-Ref that the deployment ran on.
     */
    public DeploymentCgBuilder refPath() {
        return $_field("refPath");
    }

    /**
     * Path to the Git-Ref that the deployment ran on.
     */
    public DeploymentCgBuilder refPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git-SHA that the deployment ran on.
     */
    public DeploymentCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * Git-SHA that the deployment ran on.
     */
    public DeploymentCgBuilder sha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the deployment.
     */
    public DeploymentCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the deployment.
     */
    public DeploymentCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * True or false if the deployment ran on a Git-tag.
     */
    public DeploymentCgBuilder tag() {
        return $_field("tag");
    }

    /**
     * True or false if the deployment ran on a Git-tag.
     */
    public DeploymentCgBuilder tag(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tag", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git tags that contain this deployment. This field can only be resolved for two deployments in any single request.
     */
    public DeploymentCgBuilder tags(Consumer<DeploymentTagCgBuilder> selection) {
        return $_field("tags", new DeploymentTagCgBuilder(), selection);
    }

    /**
     * Git tags that contain this deployment. This field can only be resolved for two deployments in any single request.
     */
    public DeploymentCgBuilder tags(DeploymentTagCgBuilder selection) {
        return $_field("tags", selection);
    }

    /**
     * Git tags that contain this deployment. This field can only be resolved for two deployments in any single request.
     */
    public DeploymentCgBuilder tags(Consumer<DeploymentTagCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new DeploymentTagCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git tags that contain this deployment. This field can only be resolved for two deployments in any single request.
     */
    public DeploymentCgBuilder tags(DeploymentTagCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who executed the deployment.
     */
    public DeploymentCgBuilder triggerer(Consumer<UserCoreCgBuilder> selection) {
        return $_field("triggerer", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who executed the deployment.
     */
    public DeploymentCgBuilder triggerer(UserCoreCgBuilder selection) {
        return $_field("triggerer", selection);
    }

    /**
     * User who executed the deployment.
     */
    public DeploymentCgBuilder triggerer(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerer", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who executed the deployment.
     */
    public DeploymentCgBuilder triggerer(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the deployment record was updated.
     */
    public DeploymentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the deployment record was updated.
     */
    public DeploymentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DeploymentCgBuilder userPermissions(Consumer<DeploymentPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new DeploymentPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DeploymentCgBuilder userPermissions(DeploymentPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DeploymentCgBuilder userPermissions(Consumer<DeploymentPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new DeploymentPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DeploymentCgBuilder userPermissions(DeploymentPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to the deployment page.
     */
    public DeploymentCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path to the deployment page.
     */
    public DeploymentCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
