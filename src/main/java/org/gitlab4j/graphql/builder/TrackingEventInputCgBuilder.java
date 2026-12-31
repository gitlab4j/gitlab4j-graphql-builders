package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for defining a tracking event.
 */
public class TrackingEventInputCgBuilder extends CgInputBuilder<TrackingEventInputCgBuilder> {

    public TrackingEventInputCgBuilder() {
        super("TrackingEventInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public TrackingEventInputCgBuilder $_addAllFields() {
        $_field("action");
        $_field("category");
        $_field("extra");
        $_field("label");
        $_field("property");
        $_field("value");
        return this;
    }

    /**
     * Event action.
     */
    public TrackingEventInputCgBuilder action() {
        return $_field("action");
    }

    /**
     * Event action.
     */
    public TrackingEventInputCgBuilder action(Consumer<CgInputFieldBuilder> options) {
        return $_field("action", options);
    }

    /**
     * Event category.
     */
    public TrackingEventInputCgBuilder category() {
        return $_field("category");
    }

    /**
     * Event category.
     */
    public TrackingEventInputCgBuilder category(Consumer<CgInputFieldBuilder> options) {
        return $_field("category", options);
    }

    /**
     * Extra metadata for the event.
     */
    public TrackingEventInputCgBuilder extra() {
        return $_field("extra");
    }

    /**
     * Extra metadata for the event.
     */
    public TrackingEventInputCgBuilder extra(Consumer<CgInputFieldBuilder> options) {
        return $_field("extra", options);
    }

    /**
     * Event label.
     */
    public TrackingEventInputCgBuilder label() {
        return $_field("label");
    }

    /**
     * Event label.
     */
    public TrackingEventInputCgBuilder label(Consumer<CgInputFieldBuilder> options) {
        return $_field("label", options);
    }

    /**
     * Event property.
     */
    public TrackingEventInputCgBuilder property() {
        return $_field("property");
    }

    /**
     * Event property.
     */
    public TrackingEventInputCgBuilder property(Consumer<CgInputFieldBuilder> options) {
        return $_field("property", options);
    }

    /**
     * Event value.
     */
    public TrackingEventInputCgBuilder value() {
        return $_field("value");
    }

    /**
     * Event value.
     */
    public TrackingEventInputCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }
}
