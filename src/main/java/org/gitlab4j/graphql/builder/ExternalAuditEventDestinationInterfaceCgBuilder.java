package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ExternalAuditEventDestinationInterfaceCgBuilder extends CgTypeBuilder<ExternalAuditEventDestinationInterfaceCgBuilder> {

    public ExternalAuditEventDestinationInterfaceCgBuilder() {
        super("ExternalAuditEventDestinationInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder $_addAllFields() {
        $_field("active");
        $_field("destinationUrl");
        $_field("eventTypeFilters");
        $_field("id");
        $_field("name");
        $_field("verificationToken");
        return this;
    }

    /**
     * Active status of the destination.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External destination to send audit events to.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder destinationUrl() {
        return $_field("destinationUrl");
    }

    /**
     * External destination to send audit events to.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder destinationUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destinationUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of event type filters added for streaming.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder eventTypeFilters() {
        return $_field("eventTypeFilters");
    }

    /**
     * List of event type filters added for streaming.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder eventTypeFilters(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventTypeFilters", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the destination.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the destination.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification token to validate source of event.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder verificationToken() {
        return $_field("verificationToken");
    }

    /**
     * Verification token to validate source of event.
     */
    public ExternalAuditEventDestinationInterfaceCgBuilder verificationToken(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationToken", new CgFieldBuilder.WithoutArgs(), options);
    }

    public ExternalAuditEventDestinationInterfaceCgBuilder $_onExternalAuditEventDestination(Consumer<ExternalAuditEventDestinationCgBuilder> selection) {
        return $_on(new ExternalAuditEventDestinationCgBuilder(), selection);
    }

    public ExternalAuditEventDestinationInterfaceCgBuilder $_onExternalAuditEventDestination(ExternalAuditEventDestinationCgBuilder selection) {
        return $_on(selection);
    }

    public ExternalAuditEventDestinationInterfaceCgBuilder $_onInstanceExternalAuditEventDestination(Consumer<InstanceExternalAuditEventDestinationCgBuilder> selection) {
        return $_on(new InstanceExternalAuditEventDestinationCgBuilder(), selection);
    }

    public ExternalAuditEventDestinationInterfaceCgBuilder $_onInstanceExternalAuditEventDestination(InstanceExternalAuditEventDestinationCgBuilder selection) {
        return $_on(selection);
    }
}
