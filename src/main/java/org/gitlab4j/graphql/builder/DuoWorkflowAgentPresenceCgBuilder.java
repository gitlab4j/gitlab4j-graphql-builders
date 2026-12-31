package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Agent attribution for an object, such as a note, created by a GitLab Duo Agent Platform session.
 */
public class DuoWorkflowAgentPresenceCgBuilder extends CgTypeBuilder<DuoWorkflowAgentPresenceCgBuilder> {

    public DuoWorkflowAgentPresenceCgBuilder() {
        super("DuoWorkflowAgentPresence");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowAgentPresenceCgBuilder $_addAllFields() {
        $_field("agentCatalogWebPath");
        $_field("agentName");
        $_field("sessionId");
        $_field("sourceLink");
        $_field("sourceType");
        $_field("triggerSource");
        return this;
    }

    /**
     * Web path of the agent in the AI Catalog. Null when the agent has no catalog profile.
     */
    public DuoWorkflowAgentPresenceCgBuilder agentCatalogWebPath() {
        return $_field("agentCatalogWebPath");
    }

    /**
     * Web path of the agent in the AI Catalog. Null when the agent has no catalog profile.
     */
    public DuoWorkflowAgentPresenceCgBuilder agentCatalogWebPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentCatalogWebPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the agent that ran the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder agentName() {
        return $_field("agentName");
    }

    /**
     * Name of the agent that ran the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder agentName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the session that created the object.
     */
    public DuoWorkflowAgentPresenceCgBuilder sessionId() {
        return $_field("sessionId");
    }

    /**
     * Global ID of the session that created the object.
     */
    public DuoWorkflowAgentPresenceCgBuilder sessionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL or deep link to the location where the session was triggered from. Null unless the current user can read the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder sourceLink() {
        return $_field("sourceLink");
    }

    /**
     * URL or deep link to the location where the session was triggered from. Null unless the current user can read the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder sourceLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of source that initiated the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder sourceType() {
        return $_field("sourceType");
    }

    /**
     * Type of source that initiated the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder sourceType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kind of initiator that started the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder triggerSource() {
        return $_field("triggerSource");
    }

    /**
     * Kind of initiator that started the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder triggerSource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerSource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User the session ran as. For triggered sessions, the account the trigger runs with.
     */
    public DuoWorkflowAgentPresenceCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User the session ran as. For triggered sessions, the account the trigger runs with.
     */
    public DuoWorkflowAgentPresenceCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User the session ran as. For triggered sessions, the account the trigger runs with.
     */
    public DuoWorkflowAgentPresenceCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User the session ran as. For triggered sessions, the account the trigger runs with.
     */
    public DuoWorkflowAgentPresenceCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder userPermissions(Consumer<DuoWorkflowAgentPresencePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new DuoWorkflowAgentPresencePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder userPermissions(DuoWorkflowAgentPresencePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder userPermissions(Consumer<DuoWorkflowAgentPresencePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new DuoWorkflowAgentPresencePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the session.
     */
    public DuoWorkflowAgentPresenceCgBuilder userPermissions(DuoWorkflowAgentPresencePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
