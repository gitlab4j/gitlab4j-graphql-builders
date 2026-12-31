package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemDateFieldValueCgBuilder extends CgTypeBuilder<WorkItemDateFieldValueCgBuilder> {

    public WorkItemDateFieldValueCgBuilder() {
        super("WorkItemDateFieldValue");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemDateFieldValueCgBuilder $_addAllFields() {
        $_field("value");
        return this;
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemDateFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection) {
        return $_field("customField", new CustomFieldCgBuilder(), selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemDateFieldValueCgBuilder customField(CustomFieldCgBuilder selection) {
        return $_field("customField", selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemDateFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", new CustomFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemDateFieldValueCgBuilder customField(CustomFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date value of the custom field.
     */
    public WorkItemDateFieldValueCgBuilder value() {
        return $_field("value");
    }

    /**
     * Date value of the custom field.
     */
    public WorkItemDateFieldValueCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
