package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment rollout approval gate, derived from its transition journal.
 */
public class CdRolloutGateCgBuilder extends CgTypeBuilder<CdRolloutGateCgBuilder> {

    public CdRolloutGateCgBuilder() {
        super("CdRolloutGate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdRolloutGateCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("reason");
        $_field("resolutionReason");
        $_field("resolvedAt");
        $_field("state");
        return this;
    }

    /**
     * Global ID of the transition that opened the gate.
     */
    public CdRolloutGateCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the transition that opened the gate.
     */
    public CdRolloutGateCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label of the gate, derived from the step it was opened for.
     */
    public CdRolloutGateCgBuilder name() {
        return $_field("name");
    }

    /**
     * Label of the gate, derived from the step it was opened for.
     */
    public CdRolloutGateCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the approval was requested for.
     */
    public CdRolloutGateCgBuilder reason() {
        return $_field("reason");
    }

    /**
     * Reason the approval was requested for.
     */
    public CdRolloutGateCgBuilder reason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason given when the gate was resolved, if any.
     */
    public CdRolloutGateCgBuilder resolutionReason() {
        return $_field("resolutionReason");
    }

    /**
     * Reason given when the gate was resolved, if any.
     */
    public CdRolloutGateCgBuilder resolutionReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolutionReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the gate was resolved, null while still pending.
     */
    public CdRolloutGateCgBuilder resolvedAt() {
        return $_field("resolvedAt");
    }

    /**
     * Timestamp of when the gate was resolved, null while still pending.
     */
    public CdRolloutGateCgBuilder resolvedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that resolved the gate, when the resolving principal identifies a user that still exists; null while pending or for other principal kinds.
     */
    public CdRolloutGateCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that resolved the gate, when the resolving principal identifies a user that still exists; null while pending or for other principal kinds.
     */
    public CdRolloutGateCgBuilder resolvedBy(UserCoreCgBuilder selection) {
        return $_field("resolvedBy", selection);
    }

    /**
     * User that resolved the gate, when the resolving principal identifies a user that still exists; null while pending or for other principal kinds.
     */
    public CdRolloutGateCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that resolved the gate, when the resolving principal identifies a user that still exists; null while pending or for other principal kinds.
     */
    public CdRolloutGateCgBuilder resolvedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the gate.
     */
    public CdRolloutGateCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the gate.
     */
    public CdRolloutGateCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout step the gate was opened for, null for a gate opened for a non-step reason.
     */
    public CdRolloutGateCgBuilder step(Consumer<CdRolloutStepCgBuilder> selection) {
        return $_field("step", new CdRolloutStepCgBuilder(), selection);
    }

    /**
     * Rollout step the gate was opened for, null for a gate opened for a non-step reason.
     */
    public CdRolloutGateCgBuilder step(CdRolloutStepCgBuilder selection) {
        return $_field("step", selection);
    }

    /**
     * Rollout step the gate was opened for, null for a gate opened for a non-step reason.
     */
    public CdRolloutGateCgBuilder step(Consumer<CdRolloutStepCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("step", new CdRolloutStepCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout step the gate was opened for, null for a gate opened for a non-step reason.
     */
    public CdRolloutGateCgBuilder step(CdRolloutStepCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("step", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
