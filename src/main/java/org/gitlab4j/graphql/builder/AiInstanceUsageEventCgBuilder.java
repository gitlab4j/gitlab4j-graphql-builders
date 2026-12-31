package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AiInstanceUsageEventCgBuilder extends CgTypeBuilder<AiInstanceUsageEventCgBuilder> {

    public AiInstanceUsageEventCgBuilder() {
        super("AiInstanceUsageEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiInstanceUsageEventCgBuilder $_addAllFields() {
        $_field("event");
        $_field("extras");
        $_field("namespacePath");
        $_field("timestamp");
        return this;
    }

    /**
     * Type of the event.
     */
    public AiInstanceUsageEventCgBuilder event() {
        return $_field("event");
    }

    /**
     * Type of the event.
     */
    public AiInstanceUsageEventCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated event context data.
     */
    public AiInstanceUsageEventCgBuilder extras() {
        return $_field("extras");
    }

    /**
     * Associated event context data.
     */
    public AiInstanceUsageEventCgBuilder extras(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("extras", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace hierarchy for Namespace or ProjectNamespace associated with the event.
     */
    public AiInstanceUsageEventCgBuilder namespacePath() {
        return $_field("namespacePath");
    }

    /**
     * Namespace hierarchy for Namespace or ProjectNamespace associated with the event.
     */
    public AiInstanceUsageEventCgBuilder namespacePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespacePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the event happened.
     */
    public AiInstanceUsageEventCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * When the event happened.
     */
    public AiInstanceUsageEventCgBuilder timestamp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timestamp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the event.
     */
    public AiInstanceUsageEventCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User associated with the event.
     */
    public AiInstanceUsageEventCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the event.
     */
    public AiInstanceUsageEventCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the event.
     */
    public AiInstanceUsageEventCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
