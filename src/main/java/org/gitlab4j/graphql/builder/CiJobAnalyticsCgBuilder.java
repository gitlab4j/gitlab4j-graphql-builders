package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI/CD job analytics data
 */
public class CiJobAnalyticsCgBuilder extends CgTypeBuilder<CiJobAnalyticsCgBuilder> {

    public CiJobAnalyticsCgBuilder() {
        super("CiJobAnalytics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobAnalyticsCgBuilder $_addAllFields() {
        $_field("name");
        $_field("stageName");
        return this;
    }

    /**
     * Job name.
     */
    public CiJobAnalyticsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Job name.
     */
    public CiJobAnalyticsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stage name.
     */
    public CiJobAnalyticsCgBuilder stageName() {
        return $_field("stageName");
    }

    /**
     * Stage name.
     */
    public CiJobAnalyticsCgBuilder stageName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stageName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statistics for the jobs.
     */
    public CiJobAnalyticsCgBuilder statistics(Consumer<CiJobAnalyticsStatisticsCgBuilder> selection) {
        return $_field("statistics", new CiJobAnalyticsStatisticsCgBuilder(), selection);
    }

    /**
     * Statistics for the jobs.
     */
    public CiJobAnalyticsCgBuilder statistics(CiJobAnalyticsStatisticsCgBuilder selection) {
        return $_field("statistics", selection);
    }

    /**
     * Statistics for the jobs.
     */
    public CiJobAnalyticsCgBuilder statistics(Consumer<CiJobAnalyticsStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", new CiJobAnalyticsStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statistics for the jobs.
     */
    public CiJobAnalyticsCgBuilder statistics(CiJobAnalyticsStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
