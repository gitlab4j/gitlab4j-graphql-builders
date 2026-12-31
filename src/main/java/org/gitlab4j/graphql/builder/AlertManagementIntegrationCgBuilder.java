package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AlertManagementIntegrationCgBuilder extends CgTypeBuilder<AlertManagementIntegrationCgBuilder> {

    public AlertManagementIntegrationCgBuilder() {
        super("AlertManagementIntegration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementIntegrationCgBuilder $_addAllFields() {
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
    public AlertManagementIntegrationCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the endpoint is currently accepting alerts.
     */
    public AlertManagementIntegrationCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL at which Prometheus metrics can be queried to populate the metrics dashboard. Deprecated in GitLab 18.2: Feature removed in 16.0.
     *
     * @deprecated Feature removed in 16.0. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public AlertManagementIntegrationCgBuilder apiUrl() {
        return $_field("apiUrl");
    }

    /**
     * URL at which Prometheus metrics can be queried to populate the metrics dashboard. Deprecated in GitLab 18.2: Feature removed in 16.0.
     *
     * @deprecated Feature removed in 16.0. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public AlertManagementIntegrationCgBuilder apiUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the integration.
     */
    public AlertManagementIntegrationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the integration.
     */
    public AlertManagementIntegrationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the integration.
     */
    public AlertManagementIntegrationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the integration.
     */
    public AlertManagementIntegrationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Token used to authenticate alert notification requests.
     */
    public AlertManagementIntegrationCgBuilder token() {
        return $_field("token");
    }

    /**
     * Token used to authenticate alert notification requests.
     */
    public AlertManagementIntegrationCgBuilder token(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("token", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of integration.
     */
    public AlertManagementIntegrationCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of integration.
     */
    public AlertManagementIntegrationCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Endpoint which accepts alert notifications.
     */
    public AlertManagementIntegrationCgBuilder url() {
        return $_field("url");
    }

    /**
     * Endpoint which accepts alert notifications.
     */
    public AlertManagementIntegrationCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    public AlertManagementIntegrationCgBuilder $_onAlertManagementHttpIntegration(Consumer<AlertManagementHttpIntegrationCgBuilder> selection) {
        return $_on(new AlertManagementHttpIntegrationCgBuilder(), selection);
    }

    public AlertManagementIntegrationCgBuilder $_onAlertManagementHttpIntegration(AlertManagementHttpIntegrationCgBuilder selection) {
        return $_on(selection);
    }

    public AlertManagementIntegrationCgBuilder $_onAlertManagementPrometheusIntegration(Consumer<AlertManagementPrometheusIntegrationCgBuilder> selection) {
        return $_on(new AlertManagementPrometheusIntegrationCgBuilder(), selection);
    }

    public AlertManagementIntegrationCgBuilder $_onAlertManagementPrometheusIntegration(AlertManagementPrometheusIntegrationCgBuilder selection) {
        return $_on(selection);
    }
}
