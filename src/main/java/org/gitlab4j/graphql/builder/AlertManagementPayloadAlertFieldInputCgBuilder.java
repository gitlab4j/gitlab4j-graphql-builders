package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Field that are available while modifying the custom mapping attributes for an HTTP integration
 */
public class AlertManagementPayloadAlertFieldInputCgBuilder extends CgInputBuilder<AlertManagementPayloadAlertFieldInputCgBuilder> {

    public AlertManagementPayloadAlertFieldInputCgBuilder() {
        super("AlertManagementPayloadAlertFieldInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder $_addAllFields() {
        $_field("fieldName");
        $_field("path");
        $_field("label");
        $_field("type");
        return this;
    }

    /**
     * GitLab alert field name.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder fieldName() {
        return $_field("fieldName");
    }

    /**
     * GitLab alert field name.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder fieldName(Consumer<CgInputFieldBuilder> options) {
        return $_field("fieldName", options);
    }

    /**
     * Path to value inside payload JSON.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path to value inside payload JSON.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder path(Consumer<CgInputFieldBuilder> options) {
        return $_field("path", options);
    }

    /**
     * Human-readable label of the payload path.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder label() {
        return $_field("label");
    }

    /**
     * Human-readable label of the payload path.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder label(Consumer<CgInputFieldBuilder> options) {
        return $_field("label", options);
    }

    /**
     * Type of the parsed value.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the parsed value.
     */
    public AlertManagementPayloadAlertFieldInputCgBuilder type(Consumer<CgInputFieldBuilder> options) {
        return $_field("type", options);
    }
}
