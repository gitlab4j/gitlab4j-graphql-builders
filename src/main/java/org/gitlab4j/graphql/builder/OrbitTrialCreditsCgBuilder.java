package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Credits of an Orbit trial.
 */
public class OrbitTrialCreditsCgBuilder extends CgTypeBuilder<OrbitTrialCreditsCgBuilder> {

    public OrbitTrialCreditsCgBuilder() {
        super("OrbitTrialCredits");
    }

    /**
     * Number of trial credits remaining. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCreditsCgBuilder remaining() {
        return $_field("remaining");
    }

    /**
     * Number of trial credits remaining. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCreditsCgBuilder remaining(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("remaining", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of credits granted to the trial. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCreditsCgBuilder total() {
        return $_field("total");
    }

    /**
     * Total number of credits granted to the trial. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitTrialCreditsCgBuilder total(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new CgFieldBuilder.WithoutArgs(), options);
    }
}
