package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the linked items widget
 */
public class WorkItemWidgetLinkedItemsCgBuilder extends CgTypeBuilder<WorkItemWidgetLinkedItemsCgBuilder> {

    public WorkItemWidgetLinkedItemsCgBuilder() {
        super("WorkItemWidgetLinkedItems");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetLinkedItemsCgBuilder $_addAllFields() {
        $_field("blocked");
        $_field("blockedByCount");
        $_field("blockingCount");
        $_field("type");
        return this;
    }

    /**
     * Indicates the work item is blocked.
     */
    public WorkItemWidgetLinkedItemsCgBuilder blocked() {
        return $_field("blocked");
    }

    /**
     * Indicates the work item is blocked.
     */
    public WorkItemWidgetLinkedItemsCgBuilder blocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of items blocking the work item.
     */
    public WorkItemWidgetLinkedItemsCgBuilder blockedByCount() {
        return $_field("blockedByCount");
    }

    /**
     * Count of items blocking the work item.
     */
    public WorkItemWidgetLinkedItemsCgBuilder blockedByCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedByCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of items the work item is blocking.
     */
    public WorkItemWidgetLinkedItemsCgBuilder blockingCount() {
        return $_field("blockingCount");
    }

    /**
     * Count of items the work item is blocking.
     */
    public WorkItemWidgetLinkedItemsCgBuilder blockingCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockingCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked items for the work item. Introduced in GitLab 16.3: Status: Experiment.
     */
    public WorkItemWidgetLinkedItemsCgBuilder linkedItems(Consumer<LinkedWorkItemTypeConnectionCgBuilder> selection) {
        return $_field("linkedItems", new LinkedWorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Linked items for the work item. Introduced in GitLab 16.3: Status: Experiment.
     */
    public WorkItemWidgetLinkedItemsCgBuilder linkedItems(LinkedWorkItemTypeConnectionCgBuilder selection) {
        return $_field("linkedItems", selection);
    }

    /**
     * Linked items for the work item. Introduced in GitLab 16.3: Status: Experiment.
     */
    public WorkItemWidgetLinkedItemsCgBuilder linkedItems(Consumer<LinkedWorkItemTypeConnectionCgBuilder> selection, Consumer<LinkedItemsArgs> options) {
        return $_field("linkedItems", new LinkedWorkItemTypeConnectionCgBuilder(), selection, new LinkedItemsArgs(), options);
    }

    /**
     * Linked items for the work item. Introduced in GitLab 16.3: Status: Experiment.
     */
    public WorkItemWidgetLinkedItemsCgBuilder linkedItems(LinkedWorkItemTypeConnectionCgBuilder selection, Consumer<LinkedItemsArgs> options) {
        return $_field("linkedItems", selection, new LinkedItemsArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetLinkedItemsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetLinkedItemsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>linkedItems</code>. The required ones are always parameters of the method.
     */
    public static class LinkedItemsArgs extends CgFieldBuilder<LinkedItemsArgs> {

        public LinkedItemsArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by link type. Supported values: RELATED, BLOCKED_BY, and BLOCKS. Returns all types if omitted.
         */
        public LinkedItemsArgs filter() {
            return $_arg("filter");
        }

        /**
         * Filter by link type. Supported values: RELATED, BLOCKED_BY, and BLOCKS. Returns all types if omitted.
         */
        public LinkedItemsArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinkedItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinkedItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinkedItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinkedItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinkedItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinkedItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinkedItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinkedItemsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
