package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Approval of the deployment.
 */
public class DeploymentApprovalCgBuilder extends CgTypeBuilder<DeploymentApprovalCgBuilder> {

    public DeploymentApprovalCgBuilder() {
        super("DeploymentApproval");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentApprovalCgBuilder $_addAllFields() {
        $_field("comment");
        $_field("createdAt");
        $_field("status");
        $_field("updatedAt");
        return this;
    }

    /**
     * Additional comment.
     */
    public DeploymentApprovalCgBuilder comment() {
        return $_field("comment");
    }

    /**
     * Additional comment.
     */
    public DeploymentApprovalCgBuilder comment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("comment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the user approved/rejected first time.
     */
    public DeploymentApprovalCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the user approved/rejected first time.
     */
    public DeploymentApprovalCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the deployment was approved/rejected.
     */
    public DeploymentApprovalCgBuilder status() {
        return $_field("status");
    }

    /**
     * Whether the deployment was approved/rejected.
     */
    public DeploymentApprovalCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the user updated the approval.
     */
    public DeploymentApprovalCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the user updated the approval.
     */
    public DeploymentApprovalCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who approved or rejected the deployment.
     */
    public DeploymentApprovalCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who approved or rejected the deployment.
     */
    public DeploymentApprovalCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who approved or rejected the deployment.
     */
    public DeploymentApprovalCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who approved or rejected the deployment.
     */
    public DeploymentApprovalCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
