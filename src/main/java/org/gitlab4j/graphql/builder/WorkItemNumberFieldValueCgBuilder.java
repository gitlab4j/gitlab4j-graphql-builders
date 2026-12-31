package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemNumberFieldValueCgBuilder extends CgTypeBuilder<WorkItemNumberFieldValueCgBuilder> {

    public WorkItemNumberFieldValueCgBuilder() {
        super("WorkItemNumberFieldValue");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemNumberFieldValueCgBuilder $_addAllFields() {
        $_field("value");
        return this;
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemNumberFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection) {
        return $_field("customField", new CustomFieldCgBuilder(), selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemNumberFieldValueCgBuilder customField(CustomFieldCgBuilder selection) {
        return $_field("customField", selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemNumberFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", new CustomFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemNumberFieldValueCgBuilder customField(CustomFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number value of the custom field.
     */
    public WorkItemNumberFieldValueCgBuilder value() {
        return $_field("value");
    }

    /**
     * Number value of the custom field.
     */
    public WorkItemNumberFieldValueCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
