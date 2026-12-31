package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CloudConnectorProbeResultCgBuilder extends CgTypeBuilder<CloudConnectorProbeResultCgBuilder> {

    public CloudConnectorProbeResultCgBuilder() {
        super("CloudConnectorProbeResult");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CloudConnectorProbeResultCgBuilder $_addAllFields() {
        $_field("details");
        $_field("errors");
        $_field("message");
        $_field("name");
        $_field("success");
        return this;
    }

    /**
     * Additional details about the probe result.
     */
    public CloudConnectorProbeResultCgBuilder details() {
        return $_field("details");
    }

    /**
     * Additional details about the probe result.
     */
    public CloudConnectorProbeResultCgBuilder details(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full list of errors about the probe result.
     */
    public CloudConnectorProbeResultCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Full list of errors about the probe result.
     */
    public CloudConnectorProbeResultCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional message or details about the probe result.
     */
    public CloudConnectorProbeResultCgBuilder message() {
        return $_field("message");
    }

    /**
     * Additional message or details about the probe result.
     */
    public CloudConnectorProbeResultCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the probe.
     */
    public CloudConnectorProbeResultCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the probe.
     */
    public CloudConnectorProbeResultCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the probe was successful.
     */
    public CloudConnectorProbeResultCgBuilder success() {
        return $_field("success");
    }

    /**
     * Indicates if the probe was successful.
     */
    public CloudConnectorProbeResultCgBuilder success(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("success", new CgFieldBuilder.WithoutArgs(), options);
    }
}
