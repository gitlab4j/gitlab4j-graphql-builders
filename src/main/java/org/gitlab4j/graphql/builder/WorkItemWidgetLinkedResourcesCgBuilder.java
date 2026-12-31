package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the linked resources widget
 */
public class WorkItemWidgetLinkedResourcesCgBuilder extends CgTypeBuilder<WorkItemWidgetLinkedResourcesCgBuilder> {

    public WorkItemWidgetLinkedResourcesCgBuilder() {
        super("WorkItemWidgetLinkedResources");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetLinkedResourcesCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Resources for the work item.
     */
    public WorkItemWidgetLinkedResourcesCgBuilder linkedResources(Consumer<WorkItemLinkedResourceConnectionCgBuilder> selection) {
        return $_field("linkedResources", new WorkItemLinkedResourceConnectionCgBuilder(), selection);
    }

    /**
     * Resources for the work item.
     */
    public WorkItemWidgetLinkedResourcesCgBuilder linkedResources(WorkItemLinkedResourceConnectionCgBuilder selection) {
        return $_field("linkedResources", selection);
    }

    /**
     * Resources for the work item.
     */
    public WorkItemWidgetLinkedResourcesCgBuilder linkedResources(Consumer<WorkItemLinkedResourceConnectionCgBuilder> selection, Consumer<LinkedResourcesArgs> options) {
        return $_field("linkedResources", new WorkItemLinkedResourceConnectionCgBuilder(), selection, new LinkedResourcesArgs(), options);
    }

    /**
     * Resources for the work item.
     */
    public WorkItemWidgetLinkedResourcesCgBuilder linkedResources(WorkItemLinkedResourceConnectionCgBuilder selection, Consumer<LinkedResourcesArgs> options) {
        return $_field("linkedResources", selection, new LinkedResourcesArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetLinkedResourcesCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetLinkedResourcesCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>linkedResources</code>. The required ones are always parameters of the method.
     */
    public static class LinkedResourcesArgs extends CgFieldBuilder<LinkedResourcesArgs> {

        public LinkedResourcesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinkedResourcesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinkedResourcesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinkedResourcesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinkedResourcesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinkedResourcesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinkedResourcesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinkedResourcesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinkedResourcesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
