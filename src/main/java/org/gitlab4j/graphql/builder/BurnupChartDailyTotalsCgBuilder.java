package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the total number of issues and their weights for a particular day
 */
public class BurnupChartDailyTotalsCgBuilder extends CgTypeBuilder<BurnupChartDailyTotalsCgBuilder> {

    public BurnupChartDailyTotalsCgBuilder() {
        super("BurnupChartDailyTotals");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BurnupChartDailyTotalsCgBuilder $_addAllFields() {
        $_field("completedCount");
        $_field("completedWeight");
        $_field("date");
        $_field("scopeCount");
        $_field("scopeWeight");
        return this;
    }

    /**
     * Number of closed issues as of the day.
     */
    public BurnupChartDailyTotalsCgBuilder completedCount() {
        return $_field("completedCount");
    }

    /**
     * Number of closed issues as of the day.
     */
    public BurnupChartDailyTotalsCgBuilder completedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of closed issues as of the day.
     */
    public BurnupChartDailyTotalsCgBuilder completedWeight() {
        return $_field("completedWeight");
    }

    /**
     * Total weight of closed issues as of the day.
     */
    public BurnupChartDailyTotalsCgBuilder completedWeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completedWeight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date for burnup totals.
     */
    public BurnupChartDailyTotalsCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date for burnup totals.
     */
    public BurnupChartDailyTotalsCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of issues as of the day.
     */
    public BurnupChartDailyTotalsCgBuilder scopeCount() {
        return $_field("scopeCount");
    }

    /**
     * Number of issues as of the day.
     */
    public BurnupChartDailyTotalsCgBuilder scopeCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scopeCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of issues as of the day.
     */
    public BurnupChartDailyTotalsCgBuilder scopeWeight() {
        return $_field("scopeWeight");
    }

    /**
     * Total weight of issues as of the day.
     */
    public BurnupChartDailyTotalsCgBuilder scopeWeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scopeWeight", new CgFieldBuilder.WithoutArgs(), options);
    }
}
