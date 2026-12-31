package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a Duo workflow.
 */
public class DuoWorkflowPermissionsCgBuilder extends CgTypeBuilder<DuoWorkflowPermissionsCgBuilder> {

    public DuoWorkflowPermissionsCgBuilder() {
        super("DuoWorkflowPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowPermissionsCgBuilder $_addAllFields() {
        $_field("deleteDuoWorkflow");
        $_field("readDuoWorkflow");
        $_field("restartDuoWorkflow");
        $_field("resumeDuoWorkflow");
        $_field("updateDuoWorkflow");
        return this;
    }

    /**
     * If `true`, the user can perform `delete_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder deleteDuoWorkflow() {
        return $_field("deleteDuoWorkflow");
    }

    /**
     * If `true`, the user can perform `delete_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder deleteDuoWorkflow(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteDuoWorkflow", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder readDuoWorkflow() {
        return $_field("readDuoWorkflow");
    }

    /**
     * If `true`, the user can perform `read_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder readDuoWorkflow(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readDuoWorkflow", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `restart_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder restartDuoWorkflow() {
        return $_field("restartDuoWorkflow");
    }

    /**
     * If `true`, the user can perform `restart_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder restartDuoWorkflow(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("restartDuoWorkflow", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `resume_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder resumeDuoWorkflow() {
        return $_field("resumeDuoWorkflow");
    }

    /**
     * If `true`, the user can perform `resume_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder resumeDuoWorkflow(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resumeDuoWorkflow", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder updateDuoWorkflow() {
        return $_field("updateDuoWorkflow");
    }

    /**
     * If `true`, the user can perform `update_duo_workflow` on this resource
     */
    public DuoWorkflowPermissionsCgBuilder updateDuoWorkflow(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateDuoWorkflow", new CgFieldBuilder.WithoutArgs(), options);
    }
}
