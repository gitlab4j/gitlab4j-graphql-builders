package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment deployment transition journal entry.
 */
public class CdDeploymentTransitionCgBuilder extends CgTypeBuilder<CdDeploymentTransitionCgBuilder> {

    public CdDeploymentTransitionCgBuilder() {
        super("CdDeploymentTransition");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdDeploymentTransitionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("event");
        $_field("fromState");
        $_field("id");
        $_field("onBehalfOf");
        $_field("principal");
        $_field("reason");
        $_field("toState");
        $_field("triggeredBy");
        return this;
    }

    /**
     * Timestamp of when the transition was recorded.
     */
    public CdDeploymentTransitionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the transition was recorded.
     */
    public CdDeploymentTransitionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Event that triggered the transition.
     */
    public CdDeploymentTransitionCgBuilder event() {
        return $_field("event");
    }

    /**
     * Event that triggered the transition.
     */
    public CdDeploymentTransitionCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State the deployment transitioned from.
     */
    public CdDeploymentTransitionCgBuilder fromState() {
        return $_field("fromState");
    }

    /**
     * State the deployment transitioned from.
     */
    public CdDeploymentTransitionCgBuilder fromState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fromState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the deployment transition.
     */
    public CdDeploymentTransitionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the deployment transition.
     */
    public CdDeploymentTransitionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Originating principal a composite-identity action was performed on behalf of.
     */
    public CdDeploymentTransitionCgBuilder onBehalfOf() {
        return $_field("onBehalfOf");
    }

    /**
     * Originating principal a composite-identity action was performed on behalf of.
     */
    public CdDeploymentTransitionCgBuilder onBehalfOf(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("onBehalfOf", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identity reference of the principal that triggered the transition, for example `user:1234`.
     */
    public CdDeploymentTransitionCgBuilder principal() {
        return $_field("principal");
    }

    /**
     * Identity reference of the principal that triggered the transition, for example `user:1234`.
     */
    public CdDeploymentTransitionCgBuilder principal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason for the transition.
     */
    public CdDeploymentTransitionCgBuilder reason() {
        return $_field("reason");
    }

    /**
     * Reason for the transition.
     */
    public CdDeploymentTransitionCgBuilder reason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State the deployment transitioned to.
     */
    public CdDeploymentTransitionCgBuilder toState() {
        return $_field("toState");
    }

    /**
     * State the deployment transitioned to.
     */
    public CdDeploymentTransitionCgBuilder toState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of what triggered the transition.
     */
    public CdDeploymentTransitionCgBuilder triggeredBy() {
        return $_field("triggeredBy");
    }

    /**
     * Identifier of what triggered the transition.
     */
    public CdDeploymentTransitionCgBuilder triggeredBy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredBy", new CgFieldBuilder.WithoutArgs(), options);
    }
}
