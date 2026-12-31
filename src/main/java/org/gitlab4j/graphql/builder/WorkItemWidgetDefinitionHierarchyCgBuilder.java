package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a hierarchy widget definition
 */
public class WorkItemWidgetDefinitionHierarchyCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionHierarchyCgBuilder> {

    public WorkItemWidgetDefinitionHierarchyCgBuilder() {
        super("WorkItemWidgetDefinitionHierarchy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Allowed child types for the work item type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder allowedChildTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection) {
        return $_field("allowedChildTypes", new WorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Allowed child types for the work item type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder allowedChildTypes(WorkItemTypeConnectionCgBuilder selection) {
        return $_field("allowedChildTypes", selection);
    }

    /**
     * Allowed child types for the work item type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder allowedChildTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection, Consumer<AllowedChildTypesArgs> options) {
        return $_field("allowedChildTypes", new WorkItemTypeConnectionCgBuilder(), selection, new AllowedChildTypesArgs(), options);
    }

    /**
     * Allowed child types for the work item type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder allowedChildTypes(WorkItemTypeConnectionCgBuilder selection, Consumer<AllowedChildTypesArgs> options) {
        return $_field("allowedChildTypes", selection, new AllowedChildTypesArgs(), options);
    }

    /**
     * Allowed parent types for the work item type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder allowedParentTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection) {
        return $_field("allowedParentTypes", new WorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Allowed parent types for the work item type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder allowedParentTypes(WorkItemTypeConnectionCgBuilder selection) {
        return $_field("allowedParentTypes", selection);
    }

    /**
     * Allowed parent types for the work item type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder allowedParentTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection, Consumer<AllowedParentTypesArgs> options) {
        return $_field("allowedParentTypes", new WorkItemTypeConnectionCgBuilder(), selection, new AllowedParentTypesArgs(), options);
    }

    /**
     * Allowed parent types for the work item type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder allowedParentTypes(WorkItemTypeConnectionCgBuilder selection, Consumer<AllowedParentTypesArgs> options) {
        return $_field("allowedParentTypes", selection, new AllowedParentTypesArgs(), options);
    }

    /**
     * Indicates whether the hierarchy widget should auto expand the tree during move operation. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder autoExpandTreeOnMove() {
        return $_field("autoExpandTreeOnMove");
    }

    /**
     * Indicates whether the hierarchy widget should auto expand the tree during move operation. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder autoExpandTreeOnMove(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoExpandTreeOnMove", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the hierarchy widget propagates milestone. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder propagatesMilestone() {
        return $_field("propagatesMilestone");
    }

    /**
     * Indicates whether the hierarchy widget propagates milestone. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder propagatesMilestone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("propagatesMilestone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionHierarchyCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>allowedChildTypes</code>. The required ones are always parameters of the method.
     */
    public static class AllowedChildTypesArgs extends CgFieldBuilder<AllowedChildTypesArgs> {

        public AllowedChildTypesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AllowedChildTypesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AllowedChildTypesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AllowedChildTypesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AllowedChildTypesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AllowedChildTypesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AllowedChildTypesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AllowedChildTypesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AllowedChildTypesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>allowedParentTypes</code>. The required ones are always parameters of the method.
     */
    public static class AllowedParentTypesArgs extends CgFieldBuilder<AllowedParentTypesArgs> {

        public AllowedParentTypesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AllowedParentTypesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AllowedParentTypesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AllowedParentTypesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AllowedParentTypesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AllowedParentTypesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AllowedParentTypesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AllowedParentTypesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AllowedParentTypesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
