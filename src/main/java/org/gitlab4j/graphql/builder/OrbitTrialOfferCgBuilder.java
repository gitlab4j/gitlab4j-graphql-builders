package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terms of a new Orbit trial, as offered by CustomersDot.
 */
public class OrbitTrialOfferCgBuilder extends CgTypeBuilder<OrbitTrialOfferCgBuilder> {

    public OrbitTrialOfferCgBuilder() {
        super("OrbitTrialOffer");
    }

    /**
     * Number of days a new trial lasts. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitTrialOfferCgBuilder durationDays() {
        return $_field("durationDays");
    }

    /**
     * Number of days a new trial lasts. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitTrialOfferCgBuilder durationDays(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationDays", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of free credits a new trial starts with. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitTrialOfferCgBuilder initialCredits() {
        return $_field("initialCredits");
    }

    /**
     * Number of free credits a new trial starts with. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitTrialOfferCgBuilder initialCredits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("initialCredits", new CgFieldBuilder.WithoutArgs(), options);
    }
}
