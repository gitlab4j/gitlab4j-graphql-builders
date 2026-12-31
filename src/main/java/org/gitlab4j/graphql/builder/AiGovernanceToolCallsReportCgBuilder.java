package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Top tools invoked by AI agents, with a flag marking approximate counts.
 */
public class AiGovernanceToolCallsReportCgBuilder extends CgTypeBuilder<AiGovernanceToolCallsReportCgBuilder> {

    public AiGovernanceToolCallsReportCgBuilder() {
        super("AiGovernanceToolCallsReport");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceToolCallsReportCgBuilder $_addAllFields() {
        $_field("approximate");
        return this;
    }

    /**
     * Indicates whether counts were capped and are approximate.
     */
    public AiGovernanceToolCallsReportCgBuilder approximate() {
        return $_field("approximate");
    }

    /**
     * Indicates whether counts were capped and are approximate.
     */
    public AiGovernanceToolCallsReportCgBuilder approximate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approximate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tool calls grouped by risk level. Computed only when selected. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceToolCallsReportCgBuilder byRisk(Consumer<AiGovernanceToolCallsByRiskCgBuilder> selection) {
        return $_field("byRisk", new AiGovernanceToolCallsByRiskCgBuilder(), selection);
    }

    /**
     * Tool calls grouped by risk level. Computed only when selected. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceToolCallsReportCgBuilder byRisk(AiGovernanceToolCallsByRiskCgBuilder selection) {
        return $_field("byRisk", selection);
    }

    /**
     * Tool calls grouped by risk level. Computed only when selected. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceToolCallsReportCgBuilder byRisk(Consumer<AiGovernanceToolCallsByRiskCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("byRisk", new AiGovernanceToolCallsByRiskCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tool calls grouped by risk level. Computed only when selected. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceToolCallsReportCgBuilder byRisk(AiGovernanceToolCallsByRiskCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("byRisk", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tools invoked in the selected timeframe, ordered by invocation count.
     */
    public AiGovernanceToolCallsReportCgBuilder nodes(Consumer<AiGovernanceToolCallCgBuilder> selection) {
        return $_field("nodes", new AiGovernanceToolCallCgBuilder(), selection);
    }

    /**
     * Tools invoked in the selected timeframe, ordered by invocation count.
     */
    public AiGovernanceToolCallsReportCgBuilder nodes(AiGovernanceToolCallCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * Tools invoked in the selected timeframe, ordered by invocation count.
     */
    public AiGovernanceToolCallsReportCgBuilder nodes(Consumer<AiGovernanceToolCallCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiGovernanceToolCallCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tools invoked in the selected timeframe, ordered by invocation count.
     */
    public AiGovernanceToolCallsReportCgBuilder nodes(AiGovernanceToolCallCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
