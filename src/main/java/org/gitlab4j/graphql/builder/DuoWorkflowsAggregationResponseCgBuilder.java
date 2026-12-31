package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response for `DuoWorkflows` aggregation engine
 */
public class DuoWorkflowsAggregationResponseCgBuilder extends CgTypeBuilder<DuoWorkflowsAggregationResponseCgBuilder> {

    public DuoWorkflowsAggregationResponseCgBuilder() {
        super("DuoWorkflowsAggregationResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowsAggregationResponseCgBuilder $_addAllFields() {
        $_field("churnedUsersCount");
        $_field("creditsPerMergedMrRatio");
        $_field("flowTypesCount");
        $_field("joinedUsersCount");
        $_field("previousPeriodUsersCount");
        $_field("projectsCount");
        $_field("returningUsersCount");
        $_field("totalCount");
        $_field("usersCount");
        return this;
    }

    /**
     * Number of unique users who ran a flow in the previous period but not in this one
     */
    public DuoWorkflowsAggregationResponseCgBuilder churnedUsersCount() {
        return $_field("churnedUsersCount");
    }

    /**
     * Number of unique users who ran a flow in the previous period but not in this one
     */
    public DuoWorkflowsAggregationResponseCgBuilder churnedUsersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("churnedUsersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `closed_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder closedMrCount(Consumer<DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder> selection) {
        return $_field("closedMrCount", new DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `closed_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder closedMrCount(DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder selection) {
        return $_field("closedMrCount", selection);
    }

    /**
     * Aggregated `closed_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder closedMrCount(Consumer<DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedMrCount", new DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `closed_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder closedMrCount(DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedMrCount", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `created_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder createdMrCount(Consumer<DuoWorkflowsAggregationResponseCreatedMrCountMetricsCgBuilder> selection) {
        return $_field("createdMrCount", new DuoWorkflowsAggregationResponseCreatedMrCountMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `created_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder createdMrCount(DuoWorkflowsAggregationResponseCreatedMrCountMetricsCgBuilder selection) {
        return $_field("createdMrCount", selection);
    }

    /**
     * Aggregated `created_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder createdMrCount(Consumer<DuoWorkflowsAggregationResponseCreatedMrCountMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdMrCount", new DuoWorkflowsAggregationResponseCreatedMrCountMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `created_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder createdMrCount(DuoWorkflowsAggregationResponseCreatedMrCountMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdMrCount", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Credits used per Duo-created merge request that was later merged
     */
    public DuoWorkflowsAggregationResponseCgBuilder creditsPerMergedMrRatio() {
        return $_field("creditsPerMergedMrRatio");
    }

    /**
     * Credits used per Duo-created merge request that was later merged
     */
    public DuoWorkflowsAggregationResponseCgBuilder creditsPerMergedMrRatio(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsPerMergedMrRatio", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `credits_used` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder creditsUsed(Consumer<DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder> selection) {
        return $_field("creditsUsed", new DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `credits_used` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder creditsUsed(DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder selection) {
        return $_field("creditsUsed", selection);
    }

    /**
     * Aggregated `credits_used` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder creditsUsed(Consumer<DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `credits_used` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder creditsUsed(DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoWorkflowsAggregationResponseCgBuilder dimensions(Consumer<DuoWorkflowsAggregationResponseDimensionsCgBuilder> selection) {
        return $_field("dimensions", new DuoWorkflowsAggregationResponseDimensionsCgBuilder(), selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoWorkflowsAggregationResponseCgBuilder dimensions(DuoWorkflowsAggregationResponseDimensionsCgBuilder selection) {
        return $_field("dimensions", selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoWorkflowsAggregationResponseCgBuilder dimensions(Consumer<DuoWorkflowsAggregationResponseDimensionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", new DuoWorkflowsAggregationResponseDimensionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoWorkflowsAggregationResponseCgBuilder dimensions(DuoWorkflowsAggregationResponseDimensionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique flow types
     */
    public DuoWorkflowsAggregationResponseCgBuilder flowTypesCount() {
        return $_field("flowTypesCount");
    }

    /**
     * Number of unique flow types
     */
    public DuoWorkflowsAggregationResponseCgBuilder flowTypesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTypesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique users who ran a flow in this period but not in the previous one
     */
    public DuoWorkflowsAggregationResponseCgBuilder joinedUsersCount() {
        return $_field("joinedUsersCount");
    }

    /**
     * Number of unique users who ran a flow in this period but not in the previous one
     */
    public DuoWorkflowsAggregationResponseCgBuilder joinedUsersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("joinedUsersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `merged_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder mergedMrCount(Consumer<DuoWorkflowsAggregationResponseMergedMrCountMetricsCgBuilder> selection) {
        return $_field("mergedMrCount", new DuoWorkflowsAggregationResponseMergedMrCountMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `merged_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder mergedMrCount(DuoWorkflowsAggregationResponseMergedMrCountMetricsCgBuilder selection) {
        return $_field("mergedMrCount", selection);
    }

    /**
     * Aggregated `merged_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder mergedMrCount(Consumer<DuoWorkflowsAggregationResponseMergedMrCountMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergedMrCount", new DuoWorkflowsAggregationResponseMergedMrCountMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `merged_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder mergedMrCount(DuoWorkflowsAggregationResponseMergedMrCountMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergedMrCount", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `open_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder openMrCount(Consumer<DuoWorkflowsAggregationResponseOpenMrCountMetricsCgBuilder> selection) {
        return $_field("openMrCount", new DuoWorkflowsAggregationResponseOpenMrCountMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `open_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder openMrCount(DuoWorkflowsAggregationResponseOpenMrCountMetricsCgBuilder selection) {
        return $_field("openMrCount", selection);
    }

    /**
     * Aggregated `open_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder openMrCount(Consumer<DuoWorkflowsAggregationResponseOpenMrCountMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openMrCount", new DuoWorkflowsAggregationResponseOpenMrCountMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `open_mr_count` metrics.
     */
    public DuoWorkflowsAggregationResponseCgBuilder openMrCount(DuoWorkflowsAggregationResponseOpenMrCountMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openMrCount", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique users in the previous period
     */
    public DuoWorkflowsAggregationResponseCgBuilder previousPeriodUsersCount() {
        return $_field("previousPeriodUsersCount");
    }

    /**
     * Number of unique users in the previous period
     */
    public DuoWorkflowsAggregationResponseCgBuilder previousPeriodUsersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("previousPeriodUsersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique projects
     */
    public DuoWorkflowsAggregationResponseCgBuilder projectsCount() {
        return $_field("projectsCount");
    }

    /**
     * Number of unique projects
     */
    public DuoWorkflowsAggregationResponseCgBuilder projectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique users who also ran a flow in the previous period
     */
    public DuoWorkflowsAggregationResponseCgBuilder returningUsersCount() {
        return $_field("returningUsersCount");
    }

    /**
     * Number of unique users who also ran a flow in the previous period
     */
    public DuoWorkflowsAggregationResponseCgBuilder returningUsersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("returningUsersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of flows, optionally filtered by status
     */
    public DuoWorkflowsAggregationResponseCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of flows, optionally filtered by status
     */
    public DuoWorkflowsAggregationResponseCgBuilder totalCount(Consumer<TotalCountArgs> options) {
        return $_field("totalCount", new TotalCountArgs(), options);
    }

    /**
     * Number of unique users
     */
    public DuoWorkflowsAggregationResponseCgBuilder usersCount() {
        return $_field("usersCount");
    }

    /**
     * Number of unique users
     */
    public DuoWorkflowsAggregationResponseCgBuilder usersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>totalCount</code>. The required ones are always parameters of the method.
     */
    public static class TotalCountArgs extends CgFieldBuilder<TotalCountArgs> {

        public TotalCountArgs $_addAllArgs() {
            $_arg("status");
            return this;
        }

        /**
         * Only count flows with the given statuses (created, running, finished, failed, ...)
         */
        public TotalCountArgs status() {
            return $_arg("status");
        }

        /**
         * Only count flows with the given statuses (created, running, finished, failed, ...)
         */
        public TotalCountArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }
    }
}
