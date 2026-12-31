package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Audit event recorded for a GitLab Duo Agent Platform session.
 */
public class AiAuditEventCgBuilder extends CgTypeBuilder<AiAuditEventCgBuilder> {

    public AiAuditEventCgBuilder() {
        super("AiAuditEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiAuditEventCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("details");
        $_field("eventName");
        $_field("id");
        $_field("ipAddress");
        $_field("sessionId");
        $_field("workflowId");
        return this;
    }

    /**
     * User who triggered the audit event.
     */
    public AiAuditEventCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who triggered the audit event.
     */
    public AiAuditEventCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User who triggered the audit event.
     */
    public AiAuditEventCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the audit event.
     */
    public AiAuditEventCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the audit event was created.
     */
    public AiAuditEventCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the audit event was created.
     */
    public AiAuditEventCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Event-specific details payload.
     */
    public AiAuditEventCgBuilder details() {
        return $_field("details");
    }

    /**
     * Event-specific details payload.
     */
    public AiAuditEventCgBuilder details(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the audit event.
     */
    public AiAuditEventCgBuilder eventName() {
        return $_field("eventName");
    }

    /**
     * Name of the audit event.
     */
    public AiAuditEventCgBuilder eventName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human user on whose behalf the audit event was triggered, present only for composite-identity sessions where a service account acts on behalf of a human.
     */
    public AiAuditEventCgBuilder humanAuthor(Consumer<UserCoreCgBuilder> selection) {
        return $_field("humanAuthor", new UserCoreCgBuilder(), selection);
    }

    /**
     * Human user on whose behalf the audit event was triggered, present only for composite-identity sessions where a service account acts on behalf of a human.
     */
    public AiAuditEventCgBuilder humanAuthor(UserCoreCgBuilder selection) {
        return $_field("humanAuthor", selection);
    }

    /**
     * Human user on whose behalf the audit event was triggered, present only for composite-identity sessions where a service account acts on behalf of a human.
     */
    public AiAuditEventCgBuilder humanAuthor(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanAuthor", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human user on whose behalf the audit event was triggered, present only for composite-identity sessions where a service account acts on behalf of a human.
     */
    public AiAuditEventCgBuilder humanAuthor(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanAuthor", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the audit event.
     */
    public AiAuditEventCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the audit event.
     */
    public AiAuditEventCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IP address recorded for the audit event.
     */
    public AiAuditEventCgBuilder ipAddress() {
        return $_field("ipAddress");
    }

    /**
     * IP address recorded for the audit event.
     */
    public AiAuditEventCgBuilder ipAddress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ipAddress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the AI governance session the event belongs to.
     */
    public AiAuditEventCgBuilder sessionId() {
        return $_field("sessionId");
    }

    /**
     * Global ID of the AI governance session the event belongs to.
     */
    public AiAuditEventCgBuilder sessionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Duo Agent Platform session the event belongs to. Null for events from external agents.
     */
    public AiAuditEventCgBuilder workflowId() {
        return $_field("workflowId");
    }

    /**
     * ID of the Duo Agent Platform session the event belongs to. Null for events from external agents.
     */
    public AiAuditEventCgBuilder workflowId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowId", new CgFieldBuilder.WithoutArgs(), options);
    }
}
