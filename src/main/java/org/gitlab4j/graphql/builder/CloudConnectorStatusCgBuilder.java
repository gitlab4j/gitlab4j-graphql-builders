package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CloudConnectorStatusCgBuilder extends CgTypeBuilder<CloudConnectorStatusCgBuilder> {

    public CloudConnectorStatusCgBuilder() {
        super("CloudConnectorStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CloudConnectorStatusCgBuilder $_addAllFields() {
        $_field("success");
        return this;
    }

    /**
     * Results of individual probes run during verification.
     */
    public CloudConnectorStatusCgBuilder probeResults(Consumer<CloudConnectorProbeResultCgBuilder> selection) {
        return $_field("probeResults", new CloudConnectorProbeResultCgBuilder(), selection);
    }

    /**
     * Results of individual probes run during verification.
     */
    public CloudConnectorStatusCgBuilder probeResults(CloudConnectorProbeResultCgBuilder selection) {
        return $_field("probeResults", selection);
    }

    /**
     * Results of individual probes run during verification.
     */
    public CloudConnectorStatusCgBuilder probeResults(Consumer<CloudConnectorProbeResultCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("probeResults", new CloudConnectorProbeResultCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Results of individual probes run during verification.
     */
    public CloudConnectorStatusCgBuilder probeResults(CloudConnectorProbeResultCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("probeResults", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the setup verification was successful.
     */
    public CloudConnectorStatusCgBuilder success() {
        return $_field("success");
    }

    /**
     * Indicates if the setup verification was successful.
     */
    public CloudConnectorStatusCgBuilder success(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("success", new CgFieldBuilder.WithoutArgs(), options);
    }
}
