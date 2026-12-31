package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemTextFieldValueCgBuilder extends CgTypeBuilder<WorkItemTextFieldValueCgBuilder> {

    public WorkItemTextFieldValueCgBuilder() {
        super("WorkItemTextFieldValue");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemTextFieldValueCgBuilder $_addAllFields() {
        $_field("value");
        return this;
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemTextFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection) {
        return $_field("customField", new CustomFieldCgBuilder(), selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemTextFieldValueCgBuilder customField(CustomFieldCgBuilder selection) {
        return $_field("customField", selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemTextFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", new CustomFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemTextFieldValueCgBuilder customField(CustomFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text value of the custom field.
     */
    public WorkItemTextFieldValueCgBuilder value() {
        return $_field("value");
    }

    /**
     * Text value of the custom field.
     */
    public WorkItemTextFieldValueCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
