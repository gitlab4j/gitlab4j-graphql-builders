package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a custom field
 */
public class CustomFieldCgBuilder extends CgTypeBuilder<CustomFieldCgBuilder> {

    public CustomFieldCgBuilder() {
        super("CustomField");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomFieldCgBuilder $_addAllFields() {
        $_field("active");
        $_field("createdAt");
        $_field("fieldType");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Whether the custom field is active.
     */
    public CustomFieldCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the custom field is active.
     */
    public CustomFieldCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the custom field was created.
     */
    public CustomFieldCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the custom field was created.
     */
    public CustomFieldCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the custom field.
     */
    public CustomFieldCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the custom field.
     */
    public CustomFieldCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that created the custom field.
     */
    public CustomFieldCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the custom field.
     */
    public CustomFieldCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of custom field.
     */
    public CustomFieldCgBuilder fieldType() {
        return $_field("fieldType");
    }

    /**
     * Type of custom field.
     */
    public CustomFieldCgBuilder fieldType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fieldType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the custom field.
     */
    public CustomFieldCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the custom field.
     */
    public CustomFieldCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the custom field.
     */
    public CustomFieldCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the custom field.
     */
    public CustomFieldCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Available options for a select field.
     */
    public CustomFieldCgBuilder selectOptions(Consumer<CustomFieldSelectOptionCgBuilder> selection) {
        return $_field("selectOptions", new CustomFieldSelectOptionCgBuilder(), selection);
    }

    /**
     * Available options for a select field.
     */
    public CustomFieldCgBuilder selectOptions(CustomFieldSelectOptionCgBuilder selection) {
        return $_field("selectOptions", selection);
    }

    /**
     * Available options for a select field.
     */
    public CustomFieldCgBuilder selectOptions(Consumer<CustomFieldSelectOptionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectOptions", new CustomFieldSelectOptionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Available options for a select field.
     */
    public CustomFieldCgBuilder selectOptions(CustomFieldSelectOptionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectOptions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the custom field was last updated.
     */
    public CustomFieldCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the custom field was last updated.
     */
    public CustomFieldCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that last updated the custom field.
     */
    public CustomFieldCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that last updated the custom field.
     */
    public CustomFieldCgBuilder updatedBy(UserCoreCgBuilder selection) {
        return $_field("updatedBy", selection);
    }

    /**
     * User that last updated the custom field.
     */
    public CustomFieldCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that last updated the custom field.
     */
    public CustomFieldCgBuilder updatedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item types that the custom field is available on.
     */
    public CustomFieldCgBuilder workItemTypes(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("workItemTypes", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Work item types that the custom field is available on.
     */
    public CustomFieldCgBuilder workItemTypes(WorkItemTypeCgBuilder selection) {
        return $_field("workItemTypes", selection);
    }

    /**
     * Work item types that the custom field is available on.
     */
    public CustomFieldCgBuilder workItemTypes(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemTypes", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item types that the custom field is available on.
     */
    public CustomFieldCgBuilder workItemTypes(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemTypes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
