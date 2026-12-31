package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetCustomFieldFilterInputTypeCgBuilder extends CgInputBuilder<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> {

    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder() {
        super("WorkItemWidgetCustomFieldFilterInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder $_addAllFields() {
        $_field("customFieldId");
        $_field("customFieldName");
        $_field("selectedOptionIds");
        $_field("selectedOptionValues");
        return this;
    }

    /**
     * Global ID of the custom field.
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder customFieldId() {
        return $_field("customFieldId");
    }

    /**
     * Global ID of the custom field.
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder customFieldId(Consumer<CgInputFieldBuilder> options) {
        return $_field("customFieldId", options);
    }

    /**
     * Name of the custom field.
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder customFieldName() {
        return $_field("customFieldName");
    }

    /**
     * Name of the custom field.
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder customFieldName(Consumer<CgInputFieldBuilder> options) {
        return $_field("customFieldName", options);
    }

    /**
     * Global IDs of the selected options for custom fields with select type (maximum is 100 IDs).
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder selectedOptionIds() {
        return $_field("selectedOptionIds");
    }

    /**
     * Global IDs of the selected options for custom fields with select type (maximum is 100 IDs).
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder selectedOptionIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("selectedOptionIds", options);
    }

    /**
     * Values of the selected options for custom fields with select type (maximum is 100 values).
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder selectedOptionValues() {
        return $_field("selectedOptionValues");
    }

    /**
     * Values of the selected options for custom fields with select type (maximum is 100 values).
     */
    public WorkItemWidgetCustomFieldFilterInputTypeCgBuilder selectedOptionValues(Consumer<CgInputFieldBuilder> options) {
        return $_field("selectedOptionValues", options);
    }
}
