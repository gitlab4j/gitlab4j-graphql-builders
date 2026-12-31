package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the labels widget
 */
public class WorkItemWidgetLabelsCgBuilder extends CgTypeBuilder<WorkItemWidgetLabelsCgBuilder> {

    public WorkItemWidgetLabelsCgBuilder() {
        super("WorkItemWidgetLabels");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetLabelsCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Indicates whether a scoped label is allowed. Deprecated in GitLab 16.7: Field moved to workItemType widget definition interface.
     *
     * @deprecated Field moved to workItemType widget definition interface. Use `WorkItemWidgetDefinitionLabels.allowsScopedLabels` instead. Deprecated in GitLab 16.7.
     */
    @Deprecated
    public WorkItemWidgetLabelsCgBuilder allowsScopedLabels() {
        return $_field("allowsScopedLabels");
    }

    /**
     * Indicates whether a scoped label is allowed. Deprecated in GitLab 16.7: Field moved to workItemType widget definition interface.
     *
     * @deprecated Field moved to workItemType widget definition interface. Use `WorkItemWidgetDefinitionLabels.allowsScopedLabels` instead. Deprecated in GitLab 16.7.
     */
    @Deprecated
    public WorkItemWidgetLabelsCgBuilder allowsScopedLabels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowsScopedLabels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels assigned to the work item.
     */
    public WorkItemWidgetLabelsCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels assigned to the work item.
     */
    public WorkItemWidgetLabelsCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels assigned to the work item.
     */
    public WorkItemWidgetLabelsCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels assigned to the work item.
     */
    public WorkItemWidgetLabelsCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetLabelsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetLabelsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>labels</code>. The required ones are always parameters of the method.
     */
    public static class LabelsArgs extends CgFieldBuilder<LabelsArgs> {

        public LabelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
