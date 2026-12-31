package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a hierarchy widget
 */
public class WorkItemWidgetHierarchyCgBuilder extends CgTypeBuilder<WorkItemWidgetHierarchyCgBuilder> {

    public WorkItemWidgetHierarchyCgBuilder() {
        super("WorkItemWidgetHierarchy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetHierarchyCgBuilder $_addAllFields() {
        $_field("hasChildren");
        $_field("hasParent");
        $_field("type");
        return this;
    }

    /**
     * Ancestors (parents) of the work item.
     */
    public WorkItemWidgetHierarchyCgBuilder ancestors(Consumer<WorkItemConnectionCgBuilder> selection) {
        return $_field("ancestors", new WorkItemConnectionCgBuilder(), selection);
    }

    /**
     * Ancestors (parents) of the work item.
     */
    public WorkItemWidgetHierarchyCgBuilder ancestors(WorkItemConnectionCgBuilder selection) {
        return $_field("ancestors", selection);
    }

    /**
     * Ancestors (parents) of the work item.
     */
    public WorkItemWidgetHierarchyCgBuilder ancestors(Consumer<WorkItemConnectionCgBuilder> selection, Consumer<AncestorsArgs> options) {
        return $_field("ancestors", new WorkItemConnectionCgBuilder(), selection, new AncestorsArgs(), options);
    }

    /**
     * Ancestors (parents) of the work item.
     */
    public WorkItemWidgetHierarchyCgBuilder ancestors(WorkItemConnectionCgBuilder selection, Consumer<AncestorsArgs> options) {
        return $_field("ancestors", selection, new AncestorsArgs(), options);
    }

    /**
     * Child work items.
     */
    public WorkItemWidgetHierarchyCgBuilder children(Consumer<WorkItemConnectionCgBuilder> selection) {
        return $_field("children", new WorkItemConnectionCgBuilder(), selection);
    }

    /**
     * Child work items.
     */
    public WorkItemWidgetHierarchyCgBuilder children(WorkItemConnectionCgBuilder selection) {
        return $_field("children", selection);
    }

    /**
     * Child work items.
     */
    public WorkItemWidgetHierarchyCgBuilder children(Consumer<WorkItemConnectionCgBuilder> selection, Consumer<ChildrenArgs> options) {
        return $_field("children", new WorkItemConnectionCgBuilder(), selection, new ChildrenArgs(), options);
    }

    /**
     * Child work items.
     */
    public WorkItemWidgetHierarchyCgBuilder children(WorkItemConnectionCgBuilder selection, Consumer<ChildrenArgs> options) {
        return $_field("children", selection, new ChildrenArgs(), options);
    }

    /**
     * Depth limit reached by allowed work item type. Introduced in GitLab 17.4: Status: Experiment.
     */
    public WorkItemWidgetHierarchyCgBuilder depthLimitReachedByType(Consumer<WorkItemTypeDepthLimitReachedByTypeCgBuilder> selection) {
        return $_field("depthLimitReachedByType", new WorkItemTypeDepthLimitReachedByTypeCgBuilder(), selection);
    }

    /**
     * Depth limit reached by allowed work item type. Introduced in GitLab 17.4: Status: Experiment.
     */
    public WorkItemWidgetHierarchyCgBuilder depthLimitReachedByType(WorkItemTypeDepthLimitReachedByTypeCgBuilder selection) {
        return $_field("depthLimitReachedByType", selection);
    }

    /**
     * Depth limit reached by allowed work item type. Introduced in GitLab 17.4: Status: Experiment.
     */
    public WorkItemWidgetHierarchyCgBuilder depthLimitReachedByType(Consumer<WorkItemTypeDepthLimitReachedByTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("depthLimitReachedByType", new WorkItemTypeDepthLimitReachedByTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Depth limit reached by allowed work item type. Introduced in GitLab 17.4: Status: Experiment.
     */
    public WorkItemWidgetHierarchyCgBuilder depthLimitReachedByType(WorkItemTypeDepthLimitReachedByTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("depthLimitReachedByType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the work item has children.
     */
    public WorkItemWidgetHierarchyCgBuilder hasChildren() {
        return $_field("hasChildren");
    }

    /**
     * Indicates if the work item has children.
     */
    public WorkItemWidgetHierarchyCgBuilder hasChildren(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasChildren", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the work item has a parent.
     */
    public WorkItemWidgetHierarchyCgBuilder hasParent() {
        return $_field("hasParent");
    }

    /**
     * Indicates if the work item has a parent.
     */
    public WorkItemWidgetHierarchyCgBuilder hasParent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasParent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parent work item.
     */
    public WorkItemWidgetHierarchyCgBuilder parent(Consumer<WorkItemCgBuilder> selection) {
        return $_field("parent", new WorkItemCgBuilder(), selection);
    }

    /**
     * Parent work item.
     */
    public WorkItemWidgetHierarchyCgBuilder parent(WorkItemCgBuilder selection) {
        return $_field("parent", selection);
    }

    /**
     * Parent work item.
     */
    public WorkItemWidgetHierarchyCgBuilder parent(Consumer<WorkItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parent", new WorkItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parent work item.
     */
    public WorkItemWidgetHierarchyCgBuilder parent(WorkItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Counts of descendant work items by work item type and state. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetHierarchyCgBuilder rolledUpCountsByType(Consumer<WorkItemTypeCountsByStateCgBuilder> selection) {
        return $_field("rolledUpCountsByType", new WorkItemTypeCountsByStateCgBuilder(), selection);
    }

    /**
     * Counts of descendant work items by work item type and state. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetHierarchyCgBuilder rolledUpCountsByType(WorkItemTypeCountsByStateCgBuilder selection) {
        return $_field("rolledUpCountsByType", selection);
    }

    /**
     * Counts of descendant work items by work item type and state. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetHierarchyCgBuilder rolledUpCountsByType(Consumer<WorkItemTypeCountsByStateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolledUpCountsByType", new WorkItemTypeCountsByStateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Counts of descendant work items by work item type and state. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetHierarchyCgBuilder rolledUpCountsByType(WorkItemTypeCountsByStateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolledUpCountsByType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetHierarchyCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetHierarchyCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>ancestors</code>. The required ones are always parameters of the method.
     */
    public static class AncestorsArgs extends CgFieldBuilder<AncestorsArgs> {

        public AncestorsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AncestorsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AncestorsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AncestorsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AncestorsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AncestorsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AncestorsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AncestorsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AncestorsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>children</code>. The required ones are always parameters of the method.
     */
    public static class ChildrenArgs extends CgFieldBuilder<ChildrenArgs> {

        public ChildrenArgs $_addAllArgs() {
            $_arg("state");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Current state of the child work items. Returns all states when omitted.
         */
        public ChildrenArgs state() {
            return $_arg("state");
        }

        /**
         * Current state of the child work items. Returns all states when omitted.
         */
        public ChildrenArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ChildrenArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ChildrenArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ChildrenArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ChildrenArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ChildrenArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ChildrenArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ChildrenArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ChildrenArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
