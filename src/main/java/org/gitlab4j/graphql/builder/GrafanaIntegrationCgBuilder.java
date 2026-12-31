package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GrafanaIntegrationCgBuilder extends CgTypeBuilder<GrafanaIntegrationCgBuilder> {

    public GrafanaIntegrationCgBuilder() {
        super("GrafanaIntegration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GrafanaIntegrationCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("enabled");
        $_field("grafanaUrl");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of the issue's creation.
     */
    public GrafanaIntegrationCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the issue's creation.
     */
    public GrafanaIntegrationCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Grafana integration is enabled.
     */
    public GrafanaIntegrationCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether Grafana integration is enabled.
     */
    public GrafanaIntegrationCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL for the Grafana host for the Grafana integration.
     */
    public GrafanaIntegrationCgBuilder grafanaUrl() {
        return $_field("grafanaUrl");
    }

    /**
     * URL for the Grafana host for the Grafana integration.
     */
    public GrafanaIntegrationCgBuilder grafanaUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grafanaUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the Grafana integration.
     */
    public GrafanaIntegrationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Internal ID of the Grafana integration.
     */
    public GrafanaIntegrationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the issue's last activity.
     */
    public GrafanaIntegrationCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of the issue's last activity.
     */
    public GrafanaIntegrationCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
