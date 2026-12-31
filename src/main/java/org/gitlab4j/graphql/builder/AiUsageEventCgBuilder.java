package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AiUsageEventCgBuilder extends CgTypeBuilder<AiUsageEventCgBuilder> {

    public AiUsageEventCgBuilder() {
        super("AiUsageEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiUsageEventCgBuilder $_addAllFields() {
        $_field("event");
        $_field("timestamp");
        return this;
    }

    /**
     * Type of the event.
     */
    public AiUsageEventCgBuilder event() {
        return $_field("event");
    }

    /**
     * Type of the event.
     */
    public AiUsageEventCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the event happened.
     */
    public AiUsageEventCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * When the event happened.
     */
    public AiUsageEventCgBuilder timestamp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timestamp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the event.
     */
    public AiUsageEventCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User associated with the event.
     */
    public AiUsageEventCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the event.
     */
    public AiUsageEventCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the event.
     */
    public AiUsageEventCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
