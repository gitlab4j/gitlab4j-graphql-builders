package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Audit event.
 */
public class AuditEventCgBuilder extends CgTypeBuilder<AuditEventCgBuilder> {

    public AuditEventCgBuilder() {
        super("AuditEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("details");
        $_field("entityId");
        $_field("entityPath");
        $_field("entityType");
        $_field("eventName");
        $_field("id");
        $_field("ipAddress");
        $_field("targetDetails");
        $_field("targetId");
        $_field("targetType");
        return this;
    }

    /**
     * User who triggered the event.
     */
    public AuditEventCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who triggered the event.
     */
    public AuditEventCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User who triggered the event.
     */
    public AuditEventCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the event.
     */
    public AuditEventCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the audit event was created.
     */
    public AuditEventCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the audit event was created.
     */
    public AuditEventCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional details of the audit event.
     */
    public AuditEventCgBuilder details() {
        return $_field("details");
    }

    /**
     * Additional details of the audit event.
     */
    public AuditEventCgBuilder details(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the entity.
     */
    public AuditEventCgBuilder entityId() {
        return $_field("entityId");
    }

    /**
     * ID of the entity.
     */
    public AuditEventCgBuilder entityId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("entityId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the entity.
     */
    public AuditEventCgBuilder entityPath() {
        return $_field("entityPath");
    }

    /**
     * Path of the entity.
     */
    public AuditEventCgBuilder entityPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("entityPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the entity.
     */
    public AuditEventCgBuilder entityType() {
        return $_field("entityType");
    }

    /**
     * Type of the entity.
     */
    public AuditEventCgBuilder entityType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("entityType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the event.
     */
    public AuditEventCgBuilder eventName() {
        return $_field("eventName");
    }

    /**
     * Name of the event.
     */
    public AuditEventCgBuilder eventName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group associated with the audit event.
     */
    public AuditEventCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group associated with the audit event.
     */
    public AuditEventCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group associated with the audit event.
     */
    public AuditEventCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group associated with the audit event.
     */
    public AuditEventCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Audit Event ID.
     */
    public AuditEventCgBuilder id() {
        return $_field("id");
    }

    /**
     * Audit Event ID.
     */
    public AuditEventCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IP address of the user.
     */
    public AuditEventCgBuilder ipAddress() {
        return $_field("ipAddress");
    }

    /**
     * IP address of the user.
     */
    public AuditEventCgBuilder ipAddress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ipAddress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project associated with the audit event.
     */
    public AuditEventCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project associated with the audit event.
     */
    public AuditEventCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project associated with the audit event.
     */
    public AuditEventCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project associated with the audit event.
     */
    public AuditEventCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional details of the target.
     */
    public AuditEventCgBuilder targetDetails() {
        return $_field("targetDetails");
    }

    /**
     * Additional details of the target.
     */
    public AuditEventCgBuilder targetDetails(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetDetails", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the target of the audit event.
     */
    public AuditEventCgBuilder targetId() {
        return $_field("targetId");
    }

    /**
     * ID of the target of the audit event.
     */
    public AuditEventCgBuilder targetId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the target of the audit event.
     */
    public AuditEventCgBuilder targetType() {
        return $_field("targetType");
    }

    /**
     * Type of the target of the audit event.
     */
    public AuditEventCgBuilder targetType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the audit event.
     */
    public AuditEventCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User associated with the audit event.
     */
    public AuditEventCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the audit event.
     */
    public AuditEventCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the audit event.
     */
    public AuditEventCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
