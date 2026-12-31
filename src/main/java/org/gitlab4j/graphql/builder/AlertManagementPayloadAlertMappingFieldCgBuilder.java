package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Parsed field (with its name) from an alert used for custom mappings
 */
public class AlertManagementPayloadAlertMappingFieldCgBuilder extends CgTypeBuilder<AlertManagementPayloadAlertMappingFieldCgBuilder> {

    public AlertManagementPayloadAlertMappingFieldCgBuilder() {
        super("AlertManagementPayloadAlertMappingField");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder $_addAllFields() {
        $_field("fieldName");
        $_field("label");
        $_field("path");
        $_field("type");
        return this;
    }

    /**
     * GitLab alert field name.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder fieldName() {
        return $_field("fieldName");
    }

    /**
     * GitLab alert field name.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder fieldName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fieldName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable label of the payload path.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder label() {
        return $_field("label");
    }

    /**
     * Human-readable label of the payload path.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to value inside payload JSON.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path to value inside payload JSON.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the parsed value.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the parsed value.
     */
    public AlertManagementPayloadAlertMappingFieldCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
