package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemCustomFieldValueCgBuilder extends CgTypeBuilder<WorkItemCustomFieldValueCgBuilder> {

    public WorkItemCustomFieldValueCgBuilder() {
        super("WorkItemCustomFieldValue");
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemCustomFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection) {
        return $_field("customField", new CustomFieldCgBuilder(), selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemCustomFieldValueCgBuilder customField(CustomFieldCgBuilder selection) {
        return $_field("customField", selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemCustomFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", new CustomFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemCustomFieldValueCgBuilder customField(CustomFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public WorkItemCustomFieldValueCgBuilder $_onWorkItemDateFieldValue(Consumer<WorkItemDateFieldValueCgBuilder> selection) {
        return $_on(new WorkItemDateFieldValueCgBuilder(), selection);
    }

    public WorkItemCustomFieldValueCgBuilder $_onWorkItemDateFieldValue(WorkItemDateFieldValueCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemCustomFieldValueCgBuilder $_onWorkItemNumberFieldValue(Consumer<WorkItemNumberFieldValueCgBuilder> selection) {
        return $_on(new WorkItemNumberFieldValueCgBuilder(), selection);
    }

    public WorkItemCustomFieldValueCgBuilder $_onWorkItemNumberFieldValue(WorkItemNumberFieldValueCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemCustomFieldValueCgBuilder $_onWorkItemSelectFieldValue(Consumer<WorkItemSelectFieldValueCgBuilder> selection) {
        return $_on(new WorkItemSelectFieldValueCgBuilder(), selection);
    }

    public WorkItemCustomFieldValueCgBuilder $_onWorkItemSelectFieldValue(WorkItemSelectFieldValueCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemCustomFieldValueCgBuilder $_onWorkItemTextFieldValue(Consumer<WorkItemTextFieldValueCgBuilder> selection) {
        return $_on(new WorkItemTextFieldValueCgBuilder(), selection);
    }

    public WorkItemCustomFieldValueCgBuilder $_onWorkItemTextFieldValue(WorkItemTextFieldValueCgBuilder selection) {
        return $_on(selection);
    }
}
