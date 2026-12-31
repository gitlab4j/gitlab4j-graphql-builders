package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ClusterAgentActivityEventCgBuilder extends CgTypeBuilder<ClusterAgentActivityEventCgBuilder> {

    public ClusterAgentActivityEventCgBuilder() {
        super("ClusterAgentActivityEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentActivityEventCgBuilder $_addAllFields() {
        $_field("kind");
        $_field("level");
        $_field("recordedAt");
        return this;
    }

    /**
     * Agent token associated with the event.
     */
    public ClusterAgentActivityEventCgBuilder agentToken(Consumer<ClusterAgentTokenCgBuilder> selection) {
        return $_field("agentToken", new ClusterAgentTokenCgBuilder(), selection);
    }

    /**
     * Agent token associated with the event.
     */
    public ClusterAgentActivityEventCgBuilder agentToken(ClusterAgentTokenCgBuilder selection) {
        return $_field("agentToken", selection);
    }

    /**
     * Agent token associated with the event.
     */
    public ClusterAgentActivityEventCgBuilder agentToken(Consumer<ClusterAgentTokenCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentToken", new ClusterAgentTokenCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent token associated with the event.
     */
    public ClusterAgentActivityEventCgBuilder agentToken(ClusterAgentTokenCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentToken", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of event.
     */
    public ClusterAgentActivityEventCgBuilder kind() {
        return $_field("kind");
    }

    /**
     * Type of event.
     */
    public ClusterAgentActivityEventCgBuilder kind(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kind", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity of the event.
     */
    public ClusterAgentActivityEventCgBuilder level() {
        return $_field("level");
    }

    /**
     * Severity of the event.
     */
    public ClusterAgentActivityEventCgBuilder level(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("level", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the event was recorded.
     */
    public ClusterAgentActivityEventCgBuilder recordedAt() {
        return $_field("recordedAt");
    }

    /**
     * Timestamp the event was recorded.
     */
    public ClusterAgentActivityEventCgBuilder recordedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recordedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the event.
     */
    public ClusterAgentActivityEventCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User associated with the event.
     */
    public ClusterAgentActivityEventCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the event.
     */
    public ClusterAgentActivityEventCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the event.
     */
    public ClusterAgentActivityEventCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
