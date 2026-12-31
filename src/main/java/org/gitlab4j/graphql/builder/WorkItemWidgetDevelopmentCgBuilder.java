package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a development widget
 */
public class WorkItemWidgetDevelopmentCgBuilder extends CgTypeBuilder<WorkItemWidgetDevelopmentCgBuilder> {

    public WorkItemWidgetDevelopmentCgBuilder() {
        super("WorkItemWidgetDevelopment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDevelopmentCgBuilder $_addAllFields() {
        $_field("closingMergeRequestsCount");
        $_field("type");
        $_field("willAutoCloseByMergeRequest");
        return this;
    }

    /**
     * Merge requests that will close the work item when merged.
     */
    public WorkItemWidgetDevelopmentCgBuilder closingMergeRequests(Consumer<WorkItemClosingMergeRequestConnectionCgBuilder> selection) {
        return $_field("closingMergeRequests", new WorkItemClosingMergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests that will close the work item when merged.
     */
    public WorkItemWidgetDevelopmentCgBuilder closingMergeRequests(WorkItemClosingMergeRequestConnectionCgBuilder selection) {
        return $_field("closingMergeRequests", selection);
    }

    /**
     * Merge requests that will close the work item when merged.
     */
    public WorkItemWidgetDevelopmentCgBuilder closingMergeRequests(Consumer<WorkItemClosingMergeRequestConnectionCgBuilder> selection, Consumer<ClosingMergeRequestsArgs> options) {
        return $_field("closingMergeRequests", new WorkItemClosingMergeRequestConnectionCgBuilder(), selection, new ClosingMergeRequestsArgs(), options);
    }

    /**
     * Merge requests that will close the work item when merged.
     */
    public WorkItemWidgetDevelopmentCgBuilder closingMergeRequests(WorkItemClosingMergeRequestConnectionCgBuilder selection, Consumer<ClosingMergeRequestsArgs> options) {
        return $_field("closingMergeRequests", selection, new ClosingMergeRequestsArgs(), options);
    }

    /**
     * Number of merge requests that will close the work item when merged.
     */
    public WorkItemWidgetDevelopmentCgBuilder closingMergeRequestsCount() {
        return $_field("closingMergeRequestsCount");
    }

    /**
     * Number of merge requests that will close the work item when merged.
     */
    public WorkItemWidgetDevelopmentCgBuilder closingMergeRequestsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closingMergeRequestsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Feature flags associated with the work item.
     */
    public WorkItemWidgetDevelopmentCgBuilder featureFlags(Consumer<FeatureFlagConnectionCgBuilder> selection) {
        return $_field("featureFlags", new FeatureFlagConnectionCgBuilder(), selection);
    }

    /**
     * Feature flags associated with the work item.
     */
    public WorkItemWidgetDevelopmentCgBuilder featureFlags(FeatureFlagConnectionCgBuilder selection) {
        return $_field("featureFlags", selection);
    }

    /**
     * Feature flags associated with the work item.
     */
    public WorkItemWidgetDevelopmentCgBuilder featureFlags(Consumer<FeatureFlagConnectionCgBuilder> selection, Consumer<FeatureFlagsArgs> options) {
        return $_field("featureFlags", new FeatureFlagConnectionCgBuilder(), selection, new FeatureFlagsArgs(), options);
    }

    /**
     * Feature flags associated with the work item.
     */
    public WorkItemWidgetDevelopmentCgBuilder featureFlags(FeatureFlagConnectionCgBuilder selection, Consumer<FeatureFlagsArgs> options) {
        return $_field("featureFlags", selection, new FeatureFlagsArgs(), options);
    }

    /**
     * Branches that have referred to the work item, but do not have an associated merge request.
     */
    public WorkItemWidgetDevelopmentCgBuilder relatedBranches(Consumer<WorkItemRelatedBranchConnectionCgBuilder> selection) {
        return $_field("relatedBranches", new WorkItemRelatedBranchConnectionCgBuilder(), selection);
    }

    /**
     * Branches that have referred to the work item, but do not have an associated merge request.
     */
    public WorkItemWidgetDevelopmentCgBuilder relatedBranches(WorkItemRelatedBranchConnectionCgBuilder selection) {
        return $_field("relatedBranches", selection);
    }

    /**
     * Branches that have referred to the work item, but do not have an associated merge request.
     */
    public WorkItemWidgetDevelopmentCgBuilder relatedBranches(Consumer<WorkItemRelatedBranchConnectionCgBuilder> selection, Consumer<RelatedBranchesArgs> options) {
        return $_field("relatedBranches", new WorkItemRelatedBranchConnectionCgBuilder(), selection, new RelatedBranchesArgs(), options);
    }

    /**
     * Branches that have referred to the work item, but do not have an associated merge request.
     */
    public WorkItemWidgetDevelopmentCgBuilder relatedBranches(WorkItemRelatedBranchConnectionCgBuilder selection, Consumer<RelatedBranchesArgs> options) {
        return $_field("relatedBranches", selection, new RelatedBranchesArgs(), options);
    }

    /**
     * Merge requests where the work item has been mentioned. This field can only be resolved for one work item in any single request. Introduced in GitLab 17.6: Status: Experiment.
     */
    public WorkItemWidgetDevelopmentCgBuilder relatedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("relatedMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests where the work item has been mentioned. This field can only be resolved for one work item in any single request. Introduced in GitLab 17.6: Status: Experiment.
     */
    public WorkItemWidgetDevelopmentCgBuilder relatedMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("relatedMergeRequests", selection);
    }

    /**
     * Merge requests where the work item has been mentioned. This field can only be resolved for one work item in any single request. Introduced in GitLab 17.6: Status: Experiment.
     */
    public WorkItemWidgetDevelopmentCgBuilder relatedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<RelatedMergeRequestsArgs> options) {
        return $_field("relatedMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new RelatedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests where the work item has been mentioned. This field can only be resolved for one work item in any single request. Introduced in GitLab 17.6: Status: Experiment.
     */
    public WorkItemWidgetDevelopmentCgBuilder relatedMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<RelatedMergeRequestsArgs> options) {
        return $_field("relatedMergeRequests", selection, new RelatedMergeRequestsArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDevelopmentCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDevelopmentCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the work item will automatically be closed when a closing merge request is merged.
     */
    public WorkItemWidgetDevelopmentCgBuilder willAutoCloseByMergeRequest() {
        return $_field("willAutoCloseByMergeRequest");
    }

    /**
     * Whether the work item will automatically be closed when a closing merge request is merged.
     */
    public WorkItemWidgetDevelopmentCgBuilder willAutoCloseByMergeRequest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("willAutoCloseByMergeRequest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>closingMergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class ClosingMergeRequestsArgs extends CgFieldBuilder<ClosingMergeRequestsArgs> {

        public ClosingMergeRequestsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ClosingMergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ClosingMergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ClosingMergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ClosingMergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ClosingMergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ClosingMergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ClosingMergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ClosingMergeRequestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>featureFlags</code>. The required ones are always parameters of the method.
     */
    public static class FeatureFlagsArgs extends CgFieldBuilder<FeatureFlagsArgs> {

        public FeatureFlagsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public FeatureFlagsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public FeatureFlagsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public FeatureFlagsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public FeatureFlagsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public FeatureFlagsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public FeatureFlagsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public FeatureFlagsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public FeatureFlagsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>relatedBranches</code>. The required ones are always parameters of the method.
     */
    public static class RelatedBranchesArgs extends CgFieldBuilder<RelatedBranchesArgs> {

        public RelatedBranchesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedBranchesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedBranchesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedBranchesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedBranchesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedBranchesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedBranchesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedBranchesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedBranchesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>relatedMergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class RelatedMergeRequestsArgs extends CgFieldBuilder<RelatedMergeRequestsArgs> {

        public RelatedMergeRequestsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedMergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedMergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedMergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedMergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedMergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedMergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedMergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedMergeRequestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
