package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a custom fields widget
 */
public class WorkItemWidgetCustomFieldsCgBuilder extends CgTypeBuilder<WorkItemWidgetCustomFieldsCgBuilder> {

    public WorkItemWidgetCustomFieldsCgBuilder() {
        super("WorkItemWidgetCustomFields");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetCustomFieldsCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Custom field values associated to the work item. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkItemWidgetCustomFieldsCgBuilder customFieldValues(Consumer<WorkItemCustomFieldValueCgBuilder> selection) {
        return $_field("customFieldValues", new WorkItemCustomFieldValueCgBuilder(), selection);
    }

    /**
     * Custom field values associated to the work item. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkItemWidgetCustomFieldsCgBuilder customFieldValues(WorkItemCustomFieldValueCgBuilder selection) {
        return $_field("customFieldValues", selection);
    }

    /**
     * Custom field values associated to the work item. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkItemWidgetCustomFieldsCgBuilder customFieldValues(Consumer<WorkItemCustomFieldValueCgBuilder> selection, Consumer<CustomFieldValuesArgs> options) {
        return $_field("customFieldValues", new WorkItemCustomFieldValueCgBuilder(), selection, new CustomFieldValuesArgs(), options);
    }

    /**
     * Custom field values associated to the work item. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkItemWidgetCustomFieldsCgBuilder customFieldValues(WorkItemCustomFieldValueCgBuilder selection, Consumer<CustomFieldValuesArgs> options) {
        return $_field("customFieldValues", selection, new CustomFieldValuesArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetCustomFieldsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetCustomFieldsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>customFieldValues</code>. The required ones are always parameters of the method.
     */
    public static class CustomFieldValuesArgs extends CgFieldBuilder<CustomFieldValuesArgs> {

        public CustomFieldValuesArgs $_addAllArgs() {
            $_arg("customFieldIds");
            return this;
        }

        /**
         * Only return values for the given custom field IDs.
         */
        public CustomFieldValuesArgs customFieldIds() {
            return $_arg("customFieldIds");
        }

        /**
         * Only return values for the given custom field IDs.
         */
        public CustomFieldValuesArgs customFieldIds(Consumer<CgArgBuilder> options) {
            return $_arg("customFieldIds", options);
        }
    }
}
