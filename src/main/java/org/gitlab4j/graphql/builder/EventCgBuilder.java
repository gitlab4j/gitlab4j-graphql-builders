package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representing an event
 */
public class EventCgBuilder extends CgTypeBuilder<EventCgBuilder> {

    public EventCgBuilder() {
        super("Event");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EventCgBuilder $_addAllFields() {
        $_field("action");
        $_field("createdAt");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * Action of the event.
     */
    public EventCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action of the event.
     */
    public EventCgBuilder action(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the event.
     */
    public EventCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the event.
     */
    public EventCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the event.
     */
    public EventCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the event.
     */
    public EventCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the event was created.
     */
    public EventCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the event was created.
     */
    public EventCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the event.
     */
    public EventCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the event.
     */
    public EventCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the event.
     */
    public EventCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the event.
     */
    public EventCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the event.
     */
    public EventCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the event.
     */
    public EventCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Payload of the push event, when the event represents a push. `null` for non-push events.
     */
    public EventCgBuilder pushEventPayload(Consumer<PushEventPayloadCgBuilder> selection) {
        return $_field("pushEventPayload", new PushEventPayloadCgBuilder(), selection);
    }

    /**
     * Payload of the push event, when the event represents a push. `null` for non-push events.
     */
    public EventCgBuilder pushEventPayload(PushEventPayloadCgBuilder selection) {
        return $_field("pushEventPayload", selection);
    }

    /**
     * Payload of the push event, when the event represents a push. `null` for non-push events.
     */
    public EventCgBuilder pushEventPayload(Consumer<PushEventPayloadCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushEventPayload", new PushEventPayloadCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Payload of the push event, when the event represents a push. `null` for non-push events.
     */
    public EventCgBuilder pushEventPayload(PushEventPayloadCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushEventPayload", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target of the event.
     */
    public EventCgBuilder target(Consumer<EventTargetTypeCgBuilder> selection) {
        return $_field("target", new EventTargetTypeCgBuilder(), selection);
    }

    /**
     * Target of the event.
     */
    public EventCgBuilder target(EventTargetTypeCgBuilder selection) {
        return $_field("target", selection);
    }

    /**
     * Target of the event.
     */
    public EventCgBuilder target(Consumer<EventTargetTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", new EventTargetTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target of the event.
     */
    public EventCgBuilder target(EventTargetTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the event was updated.
     */
    public EventCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the event was updated.
     */
    public EventCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
