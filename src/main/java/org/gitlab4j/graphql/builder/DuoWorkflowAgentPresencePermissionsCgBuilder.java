package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on the session that created the object.
 */
public class DuoWorkflowAgentPresencePermissionsCgBuilder extends CgTypeBuilder<DuoWorkflowAgentPresencePermissionsCgBuilder> {

    public DuoWorkflowAgentPresencePermissionsCgBuilder() {
        super("DuoWorkflowAgentPresencePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowAgentPresencePermissionsCgBuilder $_addAllFields() {
        $_field("readDuoWorkflow");
        return this;
    }

    /**
     * If `true`, the user can perform `read_duo_workflow` on this resource
     */
    public DuoWorkflowAgentPresencePermissionsCgBuilder readDuoWorkflow() {
        return $_field("readDuoWorkflow");
    }

    /**
     * If `true`, the user can perform `read_duo_workflow` on this resource
     */
    public DuoWorkflowAgentPresencePermissionsCgBuilder readDuoWorkflow(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readDuoWorkflow", new CgFieldBuilder.WithoutArgs(), options);
    }
}
