package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Orbit access state of a group, or of the instance on GitLab Self-Managed and GitLab Dedicated.
 */
public class OrbitAccessCgBuilder extends CgTypeBuilder<OrbitAccessCgBuilder> {

    public OrbitAccessCgBuilder() {
        super("OrbitAccess");
    }

    /**
     * Cause of the access state when it has more than one cause. Null when the state has a single cause. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder reason() {
        return $_field("reason");
    }

    /**
     * Cause of the access state when it has more than one cause. Null when the state has a single cause. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder reason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Access state of the group or the instance for Orbit. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder state() {
        return $_field("state");
    }

    /**
     * Access state of the group or the instance for Orbit. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit trial of the group or the instance. Null outside the trial flow. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder trial(Consumer<OrbitTrialCgBuilder> selection) {
        return $_field("trial", new OrbitTrialCgBuilder(), selection);
    }

    /**
     * Orbit trial of the group or the instance. Null outside the trial flow. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder trial(OrbitTrialCgBuilder selection) {
        return $_field("trial", selection);
    }

    /**
     * Orbit trial of the group or the instance. Null outside the trial flow. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder trial(Consumer<OrbitTrialCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trial", new OrbitTrialCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit trial of the group or the instance. Null outside the trial flow. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder trial(OrbitTrialCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trial", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the user cannot turn Orbit on. Null when turning on is allowed or Orbit is already on. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder turnOnDenialReason() {
        return $_field("turnOnDenialReason");
    }

    /**
     * Reason the user cannot turn Orbit on. Null when turning on is allowed or Orbit is already on. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitAccessCgBuilder turnOnDenialReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("turnOnDenialReason", new CgFieldBuilder.WithoutArgs(), options);
    }
}
