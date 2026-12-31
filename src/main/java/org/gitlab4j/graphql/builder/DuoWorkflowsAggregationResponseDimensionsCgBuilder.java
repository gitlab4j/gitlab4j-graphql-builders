package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response dimensions for `DuoWorkflows` aggregation engine
 */
public class DuoWorkflowsAggregationResponseDimensionsCgBuilder extends CgTypeBuilder<DuoWorkflowsAggregationResponseDimensionsCgBuilder> {

    public DuoWorkflowsAggregationResponseDimensionsCgBuilder() {
        super("DuoWorkflowsAggregationResponseDimensions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("modelUsed");
        $_field("status");
        $_field("userTier");
        $_field("workflowDefinition");
        return this;
    }

    /**
     * Flow creation date
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Flow creation date
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder createdAt(Consumer<CreatedAtArgs> options) {
        return $_field("createdAt", new CreatedAtArgs(), options);
    }

    /**
     * Group at the requested depth of the hierarchy. NULL for flows tracked above that depth. Flows tracked in a project at that depth bucket by project namespace ID, which also resolves to NULL.
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group at the requested depth of the hierarchy. NULL for flows tracked above that depth. Flows tracked in a project at that depth bucket by project namespace ID, which also resolves to NULL.
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group at the requested depth of the hierarchy. NULL for flows tracked above that depth. Flows tracked in a project at that depth bucket by project namespace ID, which also resolves to NULL.
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<GroupArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new GroupArgs(), options);
    }

    /**
     * Group at the requested depth of the hierarchy. NULL for flows tracked above that depth. Flows tracked in a project at that depth bucket by project namespace ID, which also resolves to NULL.
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder group(GroupCgBuilder selection, Consumer<GroupArgs> options) {
        return $_field("group", selection, new GroupArgs(), options);
    }

    /**
     * Model used by the flow, resolved to catalog metadata
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder model(Consumer<DuoWorkflowsModelMetadataCgBuilder> selection) {
        return $_field("model", new DuoWorkflowsModelMetadataCgBuilder(), selection);
    }

    /**
     * Model used by the flow, resolved to catalog metadata
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder model(DuoWorkflowsModelMetadataCgBuilder selection) {
        return $_field("model", selection);
    }

    /**
     * Model used by the flow, resolved to catalog metadata
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder model(Consumer<DuoWorkflowsModelMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("model", new DuoWorkflowsModelMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model used by the flow, resolved to catalog metadata
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder model(DuoWorkflowsModelMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("model", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model used by the flow
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder modelUsed() {
        return $_field("modelUsed");
    }

    /**
     * Model used by the flow
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder modelUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the flow ran in. Returns `null` for flows not scoped to a project
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the flow ran in. Returns `null` for flows not scoped to a project
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the flow ran in. Returns `null` for flows not scoped to a project
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the flow ran in. Returns `null` for flows not scoped to a project
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow status
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder status() {
        return $_field("status");
    }

    /**
     * Flow status
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow owner
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Flow owner
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Flow owner
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow owner
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User activity tier, bucketing users by their number of flows in the selected period using the `thresholds` argument
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder userTier() {
        return $_field("userTier");
    }

    /**
     * User activity tier, bucketing users by their number of flows in the selected period using the `thresholds` argument
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder userTier(Consumer<UserTierArgs> options) {
        return $_field("userTier", new UserTierArgs(), options);
    }

    /**
     * Type of flow
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder workflowDefinition() {
        return $_field("workflowDefinition");
    }

    /**
     * Type of flow
     */
    public DuoWorkflowsAggregationResponseDimensionsCgBuilder workflowDefinition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowDefinition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>createdAt</code>. The required ones are always parameters of the method.
     */
    public static class CreatedAtArgs extends CgFieldBuilder<CreatedAtArgs> {

        public CreatedAtArgs $_addAllArgs() {
            $_arg("granularity");
            $_arg("origin");
            return this;
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public CreatedAtArgs granularity() {
            return $_arg("granularity");
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public CreatedAtArgs granularity(Consumer<CgArgBuilder> options) {
            return $_arg("granularity", options);
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public CreatedAtArgs origin() {
            return $_arg("origin");
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public CreatedAtArgs origin(Consumer<CgArgBuilder> options) {
            return $_arg("origin", options);
        }
    }

    /**
     * Arguments of <code>group</code>. The required ones are always parameters of the method.
     */
    public static class GroupArgs extends CgFieldBuilder<GroupArgs> {

        public GroupArgs $_addAllArgs() {
            $_arg("depth");
            return this;
        }

        /**
         * Depth in the group hierarchy, counted from the top-level group. Defaults to 1.
         */
        public GroupArgs depth() {
            return $_arg("depth");
        }

        /**
         * Depth in the group hierarchy, counted from the top-level group. Defaults to 1.
         */
        public GroupArgs depth(Consumer<CgArgBuilder> options) {
            return $_arg("depth", options);
        }
    }

    /**
     * Arguments of <code>userTier</code>. The required ones are always parameters of the method.
     */
    public static class UserTierArgs extends CgFieldBuilder<UserTierArgs> {

        public UserTierArgs $_addAllArgs() {
            $_arg("thresholds");
            return this;
        }

        /**
         * Ascending tier boundaries. Values below the first threshold map to `tier_0`, values at or above the last threshold map to the highest tier.
         */
        public UserTierArgs thresholds() {
            return $_arg("thresholds");
        }

        /**
         * Ascending tier boundaries. Values below the first threshold map to `tier_0`, values at or above the last threshold map to the highest tier.
         */
        public UserTierArgs thresholds(Consumer<CgArgBuilder> options) {
            return $_arg("thresholds", options);
        }
    }
}
