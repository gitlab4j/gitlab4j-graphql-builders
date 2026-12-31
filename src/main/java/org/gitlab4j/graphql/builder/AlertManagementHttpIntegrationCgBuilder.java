package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An endpoint and credentials used to accept alerts for a project
 */
public class AlertManagementHttpIntegrationCgBuilder extends CgTypeBuilder<AlertManagementHttpIntegrationCgBuilder> {

    public AlertManagementHttpIntegrationCgBuilder() {
        super("AlertManagementHttpIntegration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementHttpIntegrationCgBuilder $_addAllFields() {
        $_field("active");
        $_field("id");
        $_field("name");
        $_field("payloadExample");
        $_field("token");
        $_field("type");
        $_field("url");
        return this;
    }

    /**
     * Whether the endpoint is currently accepting alerts.
     */
    public AlertManagementHttpIntegrationCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the endpoint is currently accepting alerts.
     */
    public AlertManagementHttpIntegrationCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL at which Prometheus metrics can be queried to populate the metrics dashboard. Deprecated in GitLab 18.2: Feature removed in 16.0.
     *
     * @deprecated Feature removed in 16.0. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public AlertManagementHttpIntegrationCgBuilder apiUrl() {
        return $_field("apiUrl");
    }

    /**
     * URL at which Prometheus metrics can be queried to populate the metrics dashboard. Deprecated in GitLab 18.2: Feature removed in 16.0.
     *
     * @deprecated Feature removed in 16.0. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public AlertManagementHttpIntegrationCgBuilder apiUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the integration.
     */
    public AlertManagementHttpIntegrationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the integration.
     */
    public AlertManagementHttpIntegrationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the integration.
     */
    public AlertManagementHttpIntegrationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the integration.
     */
    public AlertManagementHttpIntegrationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Extract alert fields from payload example for custom mapping.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadAlertFields(Consumer<AlertManagementPayloadAlertFieldCgBuilder> selection) {
        return $_field("payloadAlertFields", new AlertManagementPayloadAlertFieldCgBuilder(), selection);
    }

    /**
     * Extract alert fields from payload example for custom mapping.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadAlertFields(AlertManagementPayloadAlertFieldCgBuilder selection) {
        return $_field("payloadAlertFields", selection);
    }

    /**
     * Extract alert fields from payload example for custom mapping.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadAlertFields(Consumer<AlertManagementPayloadAlertFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("payloadAlertFields", new AlertManagementPayloadAlertFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Extract alert fields from payload example for custom mapping.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadAlertFields(AlertManagementPayloadAlertFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("payloadAlertFields", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The custom mapping of GitLab alert attributes to fields from the payload_example.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadAttributeMappings(Consumer<AlertManagementPayloadAlertMappingFieldCgBuilder> selection) {
        return $_field("payloadAttributeMappings", new AlertManagementPayloadAlertMappingFieldCgBuilder(), selection);
    }

    /**
     * The custom mapping of GitLab alert attributes to fields from the payload_example.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadAttributeMappings(AlertManagementPayloadAlertMappingFieldCgBuilder selection) {
        return $_field("payloadAttributeMappings", selection);
    }

    /**
     * The custom mapping of GitLab alert attributes to fields from the payload_example.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadAttributeMappings(Consumer<AlertManagementPayloadAlertMappingFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("payloadAttributeMappings", new AlertManagementPayloadAlertMappingFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The custom mapping of GitLab alert attributes to fields from the payload_example.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadAttributeMappings(AlertManagementPayloadAlertMappingFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("payloadAttributeMappings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Example of an alert payload.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadExample() {
        return $_field("payloadExample");
    }

    /**
     * Example of an alert payload.
     */
    public AlertManagementHttpIntegrationCgBuilder payloadExample(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("payloadExample", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Token used to authenticate alert notification requests.
     */
    public AlertManagementHttpIntegrationCgBuilder token() {
        return $_field("token");
    }

    /**
     * Token used to authenticate alert notification requests.
     */
    public AlertManagementHttpIntegrationCgBuilder token(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("token", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of integration.
     */
    public AlertManagementHttpIntegrationCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of integration.
     */
    public AlertManagementHttpIntegrationCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Endpoint which accepts alert notifications.
     */
    public AlertManagementHttpIntegrationCgBuilder url() {
        return $_field("url");
    }

    /**
     * Endpoint which accepts alert notifications.
     */
    public AlertManagementHttpIntegrationCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
