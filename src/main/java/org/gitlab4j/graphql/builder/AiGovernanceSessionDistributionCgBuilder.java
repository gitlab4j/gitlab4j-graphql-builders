package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI sessions and developers in the timeframe, split by agent or flow type.
 */
public class AiGovernanceSessionDistributionCgBuilder extends CgTypeBuilder<AiGovernanceSessionDistributionCgBuilder> {

    public AiGovernanceSessionDistributionCgBuilder() {
        super("AiGovernanceSessionDistribution");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceSessionDistributionCgBuilder $_addAllFields() {
        $_field("totalDevelopers");
        $_field("totalSessions");
        return this;
    }

    /**
     * Slices ordered by developers, then sessions, then name. Returns the top 10. Missing names are reported as `unknown`.
     */
    public AiGovernanceSessionDistributionCgBuilder slices(Consumer<AiGovernanceSessionDistributionSliceCgBuilder> selection) {
        return $_field("slices", new AiGovernanceSessionDistributionSliceCgBuilder(), selection);
    }

    /**
     * Slices ordered by developers, then sessions, then name. Returns the top 10. Missing names are reported as `unknown`.
     */
    public AiGovernanceSessionDistributionCgBuilder slices(AiGovernanceSessionDistributionSliceCgBuilder selection) {
        return $_field("slices", selection);
    }

    /**
     * Slices ordered by developers, then sessions, then name. Returns the top 10. Missing names are reported as `unknown`.
     */
    public AiGovernanceSessionDistributionCgBuilder slices(Consumer<AiGovernanceSessionDistributionSliceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slices", new AiGovernanceSessionDistributionSliceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Slices ordered by developers, then sessions, then name. Returns the top 10. Missing names are reported as `unknown`.
     */
    public AiGovernanceSessionDistributionCgBuilder slices(AiGovernanceSessionDistributionSliceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slices", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of distinct developers with sessions in the timeframe, across all slices.
     */
    public AiGovernanceSessionDistributionCgBuilder totalDevelopers() {
        return $_field("totalDevelopers");
    }

    /**
     * Number of distinct developers with sessions in the timeframe, across all slices.
     */
    public AiGovernanceSessionDistributionCgBuilder totalDevelopers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalDevelopers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of sessions in the timeframe, across all slices.
     */
    public AiGovernanceSessionDistributionCgBuilder totalSessions() {
        return $_field("totalSessions");
    }

    /**
     * Number of sessions in the timeframe, across all slices.
     */
    public AiGovernanceSessionDistributionCgBuilder totalSessions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalSessions", new CgFieldBuilder.WithoutArgs(), options);
    }
}
