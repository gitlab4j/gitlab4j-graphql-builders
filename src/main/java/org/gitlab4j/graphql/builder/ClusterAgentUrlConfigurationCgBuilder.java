package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ClusterAgentUrlConfigurationCgBuilder extends CgTypeBuilder<ClusterAgentUrlConfigurationCgBuilder> {

    public ClusterAgentUrlConfigurationCgBuilder() {
        super("ClusterAgentUrlConfiguration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentUrlConfigurationCgBuilder $_addAllFields() {
        $_field("caCert");
        $_field("clientCert");
        $_field("id");
        $_field("publicKey");
        $_field("tlsHost");
        $_field("url");
        return this;
    }

    /**
     * CA certificate of the URL configuration. It is used to verify the agent endpoint.
     */
    public ClusterAgentUrlConfigurationCgBuilder caCert() {
        return $_field("caCert");
    }

    /**
     * CA certificate of the URL configuration. It is used to verify the agent endpoint.
     */
    public ClusterAgentUrlConfigurationCgBuilder caCert(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("caCert", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Client certificate if JWT authentication is used.
     */
    public ClusterAgentUrlConfigurationCgBuilder clientCert() {
        return $_field("clientCert");
    }

    /**
     * Client certificate if JWT authentication is used.
     */
    public ClusterAgentUrlConfigurationCgBuilder clientCert(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clientCert", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cluster agent of the URL configuration.
     */
    public ClusterAgentUrlConfigurationCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection);
    }

    /**
     * Cluster agent of the URL configuration.
     */
    public ClusterAgentUrlConfigurationCgBuilder clusterAgent(ClusterAgentCgBuilder selection) {
        return $_field("clusterAgent", selection);
    }

    /**
     * Cluster agent of the URL configuration.
     */
    public ClusterAgentUrlConfigurationCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cluster agent of the URL configuration.
     */
    public ClusterAgentUrlConfigurationCgBuilder clusterAgent(ClusterAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the URL configuration.
     */
    public ClusterAgentUrlConfigurationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the URL configuration.
     */
    public ClusterAgentUrlConfigurationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Public key if JWT authentication is used.
     */
    public ClusterAgentUrlConfigurationCgBuilder publicKey() {
        return $_field("publicKey");
    }

    /**
     * Public key if JWT authentication is used.
     */
    public ClusterAgentUrlConfigurationCgBuilder publicKey(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publicKey", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * TLS host of the URL configuration. It is used to verify the server name in the agent endpoint certificate.
     */
    public ClusterAgentUrlConfigurationCgBuilder tlsHost() {
        return $_field("tlsHost");
    }

    /**
     * TLS host of the URL configuration. It is used to verify the server name in the agent endpoint certificate.
     */
    public ClusterAgentUrlConfigurationCgBuilder tlsHost(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tlsHost", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the URL configuration.
     */
    public ClusterAgentUrlConfigurationCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the URL configuration.
     */
    public ClusterAgentUrlConfigurationCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
