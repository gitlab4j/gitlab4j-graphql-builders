package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Parsed field from an alert used for custom mappings
 */
public class AlertManagementPayloadAlertFieldCgBuilder extends CgTypeBuilder<AlertManagementPayloadAlertFieldCgBuilder> {

    public AlertManagementPayloadAlertFieldCgBuilder() {
        super("AlertManagementPayloadAlertField");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementPayloadAlertFieldCgBuilder $_addAllFields() {
        $_field("label");
        $_field("path");
        $_field("type");
        return this;
    }

    /**
     * Human-readable label of the payload path.
     */
    public AlertManagementPayloadAlertFieldCgBuilder label() {
        return $_field("label");
    }

    /**
     * Human-readable label of the payload path.
     */
    public AlertManagementPayloadAlertFieldCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to value inside payload JSON.
     */
    public AlertManagementPayloadAlertFieldCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path to value inside payload JSON.
     */
    public AlertManagementPayloadAlertFieldCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the parsed value.
     */
    public AlertManagementPayloadAlertFieldCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the parsed value.
     */
    public AlertManagementPayloadAlertFieldCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
