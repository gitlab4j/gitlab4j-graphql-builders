package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Orbit trial of a top-level group or of the instance, as reported by CustomersDot.
 */
public class OrbitTrialCgBuilder extends CgTypeBuilder<OrbitTrialCgBuilder> {

    public OrbitTrialCgBuilder() {
        super("OrbitTrial");
    }

    /**
     * Credits of the trial. On GitLab Self-Managed and GitLab Dedicated, null unless the current user is an administrator. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCgBuilder credits(Consumer<OrbitTrialCreditsCgBuilder> selection) {
        return $_field("credits", new OrbitTrialCreditsCgBuilder(), selection);
    }

    /**
     * Credits of the trial. On GitLab Self-Managed and GitLab Dedicated, null unless the current user is an administrator. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCgBuilder credits(OrbitTrialCreditsCgBuilder selection) {
        return $_field("credits", selection);
    }

    /**
     * Credits of the trial. On GitLab Self-Managed and GitLab Dedicated, null unless the current user is an administrator. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCgBuilder credits(Consumer<OrbitTrialCreditsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("credits", new OrbitTrialCreditsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Credits of the trial. On GitLab Self-Managed and GitLab Dedicated, null unless the current user is an administrator. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCgBuilder credits(OrbitTrialCreditsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("credits", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last day of the trial, in UTC. Null before a trial starts. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCgBuilder expiresOn() {
        return $_field("expiresOn");
    }

    /**
     * Last day of the trial, in UTC. Null before a trial starts. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCgBuilder expiresOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Terms of a new trial. Null unless the current user can start the trial and CustomersDot sends valid terms. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitTrialCgBuilder offer(Consumer<OrbitTrialOfferCgBuilder> selection) {
        return $_field("offer", new OrbitTrialOfferCgBuilder(), selection);
    }

    /**
     * Terms of a new trial. Null unless the current user can start the trial and CustomersDot sends valid terms. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitTrialCgBuilder offer(OrbitTrialOfferCgBuilder selection) {
        return $_field("offer", selection);
    }

    /**
     * Terms of a new trial. Null unless the current user can start the trial and CustomersDot sends valid terms. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitTrialCgBuilder offer(Consumer<OrbitTrialOfferCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("offer", new OrbitTrialOfferCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Terms of a new trial. Null unless the current user can start the trial and CustomersDot sends valid terms. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitTrialCgBuilder offer(OrbitTrialOfferCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("offer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the trial. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the trial. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }
}
