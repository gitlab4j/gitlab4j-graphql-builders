package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Risk factors contributing to the total risk score
 */
public class RiskFactorsCgBuilder extends CgTypeBuilder<RiskFactorsCgBuilder> {

    public RiskFactorsCgBuilder() {
        super("RiskFactors");
    }

    /**
     * Factor based on average vulnerability score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskFactorsCgBuilder vulnerabilitiesAverageScore(Consumer<VulnerabilityAverageScoreFactorCgBuilder> selection) {
        return $_field("vulnerabilitiesAverageScore", new VulnerabilityAverageScoreFactorCgBuilder(), selection);
    }

    /**
     * Factor based on average vulnerability score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskFactorsCgBuilder vulnerabilitiesAverageScore(VulnerabilityAverageScoreFactorCgBuilder selection) {
        return $_field("vulnerabilitiesAverageScore", selection);
    }

    /**
     * Factor based on average vulnerability score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskFactorsCgBuilder vulnerabilitiesAverageScore(Consumer<VulnerabilityAverageScoreFactorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilitiesAverageScore", new VulnerabilityAverageScoreFactorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Factor based on average vulnerability score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskFactorsCgBuilder vulnerabilitiesAverageScore(VulnerabilityAverageScoreFactorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilitiesAverageScore", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
