package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated KPI for the AI governance dashboard.
 */
public class AiGovernanceKpiCgBuilder extends CgTypeBuilder<AiGovernanceKpiCgBuilder> {

    public AiGovernanceKpiCgBuilder() {
        super("AiGovernanceKpi");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceKpiCgBuilder $_addAllFields() {
        $_field("count");
        $_field("previousCount");
        return this;
    }

    /**
     * Count in the selected timeframe.
     */
    public AiGovernanceKpiCgBuilder count() {
        return $_field("count");
    }

    /**
     * Count in the selected timeframe.
     */
    public AiGovernanceKpiCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Running totals across the selected timeframe: each bucket is the total as of the end of that bucket, seeded with the 30 days before the timeframe. Agents count from the bucket of their first session in that period onward, so the series is monotonic and its last point can exceed `count`. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiGovernanceKpiCgBuilder cumulativeTrend(Consumer<AiGovernanceKpiTrendPointCgBuilder> selection) {
        return $_field("cumulativeTrend", new AiGovernanceKpiTrendPointCgBuilder(), selection);
    }

    /**
     * Running totals across the selected timeframe: each bucket is the total as of the end of that bucket, seeded with the 30 days before the timeframe. Agents count from the bucket of their first session in that period onward, so the series is monotonic and its last point can exceed `count`. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiGovernanceKpiCgBuilder cumulativeTrend(AiGovernanceKpiTrendPointCgBuilder selection) {
        return $_field("cumulativeTrend", selection);
    }

    /**
     * Running totals across the selected timeframe: each bucket is the total as of the end of that bucket, seeded with the 30 days before the timeframe. Agents count from the bucket of their first session in that period onward, so the series is monotonic and its last point can exceed `count`. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiGovernanceKpiCgBuilder cumulativeTrend(Consumer<AiGovernanceKpiTrendPointCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cumulativeTrend", new AiGovernanceKpiTrendPointCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Running totals across the selected timeframe: each bucket is the total as of the end of that bucket, seeded with the 30 days before the timeframe. Agents count from the bucket of their first session in that period onward, so the series is monotonic and its last point can exceed `count`. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiGovernanceKpiCgBuilder cumulativeTrend(AiGovernanceKpiTrendPointCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cumulativeTrend", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count in the preceding timeframe of equal length.
     */
    public AiGovernanceKpiCgBuilder previousCount() {
        return $_field("previousCount");
    }

    /**
     * Count in the preceding timeframe of equal length.
     */
    public AiGovernanceKpiCgBuilder previousCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("previousCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Bucketed counts across the selected timeframe. Each bucket is computed independently, so for distinct-count KPIs such as agents the buckets do not sum to `count`: an agent active on several days is counted once per day here and once in the total.
     */
    public AiGovernanceKpiCgBuilder trend(Consumer<AiGovernanceKpiTrendPointCgBuilder> selection) {
        return $_field("trend", new AiGovernanceKpiTrendPointCgBuilder(), selection);
    }

    /**
     * Bucketed counts across the selected timeframe. Each bucket is computed independently, so for distinct-count KPIs such as agents the buckets do not sum to `count`: an agent active on several days is counted once per day here and once in the total.
     */
    public AiGovernanceKpiCgBuilder trend(AiGovernanceKpiTrendPointCgBuilder selection) {
        return $_field("trend", selection);
    }

    /**
     * Bucketed counts across the selected timeframe. Each bucket is computed independently, so for distinct-count KPIs such as agents the buckets do not sum to `count`: an agent active on several days is counted once per day here and once in the total.
     */
    public AiGovernanceKpiCgBuilder trend(Consumer<AiGovernanceKpiTrendPointCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trend", new AiGovernanceKpiTrendPointCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Bucketed counts across the selected timeframe. Each bucket is computed independently, so for distinct-count KPIs such as agents the buckets do not sum to `count`: an agent active on several days is counted once per day here and once in the total.
     */
    public AiGovernanceKpiCgBuilder trend(AiGovernanceKpiTrendPointCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trend", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
