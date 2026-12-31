package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * **DEPRECATED - Use AlertManagementHttpIntegration directly** An endpoint and credentials used to accept Prometheus alerts for a project
 */
public class AlertManagementPrometheusIntegrationCgBuilder extends CgTypeBuilder<AlertManagementPrometheusIntegrationCgBuilder> {

    public AlertManagementPrometheusIntegrationCgBuilder() {
        super("AlertManagementPrometheusIntegration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementPrometheusIntegrationCgBuilder $_addAllFields() {
        $_field("active");
        $_field("id");
        $_field("name");
        $_field("token");
        $_field("type");
        $_field("url");
        return this;
    }

    /**
     * Whether the endpoint is currently accepting alerts.
     */
    public AlertManagementPrometheusIntegrationCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the endpoint is currently accepting alerts.
     */
    public AlertManagementPrometheusIntegrationCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL at which Prometheus metrics can be queried to populate the metrics dashboard. Deprecated in GitLab 18.2: Feature removed in 16.0.
     *
     * @deprecated Feature removed in 16.0. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public AlertManagementPrometheusIntegrationCgBuilder apiUrl() {
        return $_field("apiUrl");
    }

    /**
     * URL at which Prometheus metrics can be queried to populate the metrics dashboard. Deprecated in GitLab 18.2: Feature removed in 16.0.
     *
     * @deprecated Feature removed in 16.0. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public AlertManagementPrometheusIntegrationCgBuilder apiUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the integration.
     */
    public AlertManagementPrometheusIntegrationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the integration.
     */
    public AlertManagementPrometheusIntegrationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the integration.
     */
    public AlertManagementPrometheusIntegrationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the integration.
     */
    public AlertManagementPrometheusIntegrationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Token used to authenticate alert notification requests.
     */
    public AlertManagementPrometheusIntegrationCgBuilder token() {
        return $_field("token");
    }

    /**
     * Token used to authenticate alert notification requests.
     */
    public AlertManagementPrometheusIntegrationCgBuilder token(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("token", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of integration.
     */
    public AlertManagementPrometheusIntegrationCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of integration.
     */
    public AlertManagementPrometheusIntegrationCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Endpoint which accepts alert notifications.
     */
    public AlertManagementPrometheusIntegrationCgBuilder url() {
        return $_field("url");
    }

    /**
     * Endpoint which accepts alert notifications.
     */
    public AlertManagementPrometheusIntegrationCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
