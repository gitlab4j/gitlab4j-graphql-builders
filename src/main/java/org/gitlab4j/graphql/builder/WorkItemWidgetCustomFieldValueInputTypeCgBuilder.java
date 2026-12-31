package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetCustomFieldValueInputTypeCgBuilder extends CgInputBuilder<WorkItemWidgetCustomFieldValueInputTypeCgBuilder> {

    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder() {
        super("WorkItemWidgetCustomFieldValueInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder $_addAllFields() {
        $_field("customFieldId");
        $_field("selectedOptionIds");
        $_field("numberValue");
        $_field("textValue");
        $_field("dateValue");
        return this;
    }

    /**
     * Global ID of the custom field.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder customFieldId() {
        return $_field("customFieldId");
    }

    /**
     * Global ID of the custom field.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder customFieldId(Consumer<CgInputFieldBuilder> options) {
        return $_field("customFieldId", options);
    }

    /**
     * Global IDs of the selected options for custom fields with select type.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder selectedOptionIds() {
        return $_field("selectedOptionIds");
    }

    /**
     * Global IDs of the selected options for custom fields with select type.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder selectedOptionIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("selectedOptionIds", options);
    }

    /**
     * Value for custom fields with number type.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder numberValue() {
        return $_field("numberValue");
    }

    /**
     * Value for custom fields with number type.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder numberValue(Consumer<CgInputFieldBuilder> options) {
        return $_field("numberValue", options);
    }

    /**
     * Value for custom fields with text type.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder textValue() {
        return $_field("textValue");
    }

    /**
     * Value for custom fields with text type.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder textValue(Consumer<CgInputFieldBuilder> options) {
        return $_field("textValue", options);
    }

    /**
     * Value for custom fields with date type.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder dateValue() {
        return $_field("dateValue");
    }

    /**
     * Value for custom fields with date type.
     */
    public WorkItemWidgetCustomFieldValueInputTypeCgBuilder dateValue(Consumer<CgInputFieldBuilder> options) {
        return $_field("dateValue", options);
    }
}
