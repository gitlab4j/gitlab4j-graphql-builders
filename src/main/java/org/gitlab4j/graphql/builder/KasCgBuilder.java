package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class KasCgBuilder extends CgTypeBuilder<KasCgBuilder> {

    public KasCgBuilder() {
        super("Kas");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public KasCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("externalK8sProxyUrl");
        $_field("externalUrl");
        $_field("version");
        return this;
    }

    /**
     * Indicates whether GitLab Relay (KAS) is enabled.
     */
    public KasCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether GitLab Relay (KAS) is enabled.
     */
    public KasCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL used by the Kubernetes tooling to communicate with the KAS Kubernetes API proxy.
     */
    public KasCgBuilder externalK8sProxyUrl() {
        return $_field("externalK8sProxyUrl");
    }

    /**
     * URL used by the Kubernetes tooling to communicate with the KAS Kubernetes API proxy.
     */
    public KasCgBuilder externalK8sProxyUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalK8sProxyUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL used by the agents to communicate with the server.
     */
    public KasCgBuilder externalUrl() {
        return $_field("externalUrl");
    }

    /**
     * URL used by the agents to communicate with the server.
     */
    public KasCgBuilder externalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * KAS version.
     */
    public KasCgBuilder version() {
        return $_field("version");
    }

    /**
     * KAS version.
     */
    public KasCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
