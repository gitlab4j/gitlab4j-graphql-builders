package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemSelectFieldValueCgBuilder extends CgTypeBuilder<WorkItemSelectFieldValueCgBuilder> {

    public WorkItemSelectFieldValueCgBuilder() {
        super("WorkItemSelectFieldValue");
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemSelectFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection) {
        return $_field("customField", new CustomFieldCgBuilder(), selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemSelectFieldValueCgBuilder customField(CustomFieldCgBuilder selection) {
        return $_field("customField", selection);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemSelectFieldValueCgBuilder customField(Consumer<CustomFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", new CustomFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom field associated with the custom field value.
     */
    public WorkItemSelectFieldValueCgBuilder customField(CustomFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customField", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Selected options of the custom field.
     */
    public WorkItemSelectFieldValueCgBuilder selectedOptions(Consumer<CustomFieldSelectOptionCgBuilder> selection) {
        return $_field("selectedOptions", new CustomFieldSelectOptionCgBuilder(), selection);
    }

    /**
     * Selected options of the custom field.
     */
    public WorkItemSelectFieldValueCgBuilder selectedOptions(CustomFieldSelectOptionCgBuilder selection) {
        return $_field("selectedOptions", selection);
    }

    /**
     * Selected options of the custom field.
     */
    public WorkItemSelectFieldValueCgBuilder selectedOptions(Consumer<CustomFieldSelectOptionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectedOptions", new CustomFieldSelectOptionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Selected options of the custom field.
     */
    public WorkItemSelectFieldValueCgBuilder selectedOptions(CustomFieldSelectOptionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectedOptions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
