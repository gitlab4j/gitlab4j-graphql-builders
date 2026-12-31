package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment rollout transition journal entry.
 */
public class CdRolloutTransitionCgBuilder extends CgTypeBuilder<CdRolloutTransitionCgBuilder> {

    public CdRolloutTransitionCgBuilder() {
        super("CdRolloutTransition");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdRolloutTransitionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("event");
        $_field("fromState");
        $_field("id");
        $_field("onBehalfOf");
        $_field("principal");
        $_field("reason");
        $_field("resolutionReason");
        $_field("toState");
        $_field("triggeredBy");
        return this;
    }

    /**
     * Timestamp of when the transition was recorded.
     */
    public CdRolloutTransitionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the transition was recorded.
     */
    public CdRolloutTransitionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Event that triggered the transition.
     */
    public CdRolloutTransitionCgBuilder event() {
        return $_field("event");
    }

    /**
     * Event that triggered the transition.
     */
    public CdRolloutTransitionCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State the rollout transitioned from.
     */
    public CdRolloutTransitionCgBuilder fromState() {
        return $_field("fromState");
    }

    /**
     * State the rollout transitioned from.
     */
    public CdRolloutTransitionCgBuilder fromState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fromState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the rollout transition.
     */
    public CdRolloutTransitionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the rollout transition.
     */
    public CdRolloutTransitionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Originating principal a composite-identity action was performed on behalf of.
     */
    public CdRolloutTransitionCgBuilder onBehalfOf() {
        return $_field("onBehalfOf");
    }

    /**
     * Originating principal a composite-identity action was performed on behalf of.
     */
    public CdRolloutTransitionCgBuilder onBehalfOf(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("onBehalfOf", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identity reference of the principal that triggered the transition, for example `user:1234`.
     */
    public CdRolloutTransitionCgBuilder principal() {
        return $_field("principal");
    }

    /**
     * Identity reference of the principal that triggered the transition, for example `user:1234`.
     */
    public CdRolloutTransitionCgBuilder principal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that triggered the transition, when the principal identifies a user that still exists; null for other principal kinds or a deleted user. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutTransitionCgBuilder principalUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("principalUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that triggered the transition, when the principal identifies a user that still exists; null for other principal kinds or a deleted user. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutTransitionCgBuilder principalUser(UserCoreCgBuilder selection) {
        return $_field("principalUser", selection);
    }

    /**
     * User that triggered the transition, when the principal identifies a user that still exists; null for other principal kinds or a deleted user. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutTransitionCgBuilder principalUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principalUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that triggered the transition, when the principal identifies a user that still exists; null for other principal kinds or a deleted user. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutTransitionCgBuilder principalUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principalUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason for the transition.
     */
    public CdRolloutTransitionCgBuilder reason() {
        return $_field("reason");
    }

    /**
     * Reason for the transition.
     */
    public CdRolloutTransitionCgBuilder reason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason given when resolving an approval gate, for an approve/reject transition.
     */
    public CdRolloutTransitionCgBuilder resolutionReason() {
        return $_field("resolutionReason");
    }

    /**
     * Reason given when resolving an approval gate, for an approve/reject transition.
     */
    public CdRolloutTransitionCgBuilder resolutionReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolutionReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State the rollout transitioned to.
     */
    public CdRolloutTransitionCgBuilder toState() {
        return $_field("toState");
    }

    /**
     * State the rollout transitioned to.
     */
    public CdRolloutTransitionCgBuilder toState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of what triggered the transition.
     */
    public CdRolloutTransitionCgBuilder triggeredBy() {
        return $_field("triggeredBy");
    }

    /**
     * Identifier of what triggered the transition.
     */
    public CdRolloutTransitionCgBuilder triggeredBy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredBy", new CgFieldBuilder.WithoutArgs(), options);
    }
}
