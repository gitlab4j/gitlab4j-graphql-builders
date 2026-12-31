package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AuditEventStreamingDestinationInterfaceCgBuilder extends CgTypeBuilder<AuditEventStreamingDestinationInterfaceCgBuilder> {

    public AuditEventStreamingDestinationInterfaceCgBuilder() {
        super("AuditEventStreamingDestinationInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder $_addAllFields() {
        $_field("active");
        $_field("category");
        $_field("config");
        $_field("eventTypeFilters");
        $_field("id");
        $_field("name");
        $_field("secretToken");
        return this;
    }

    /**
     * Active status of the destination.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Category of the external destination to send audit events to.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of the external destination to send audit events to.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Config of the external destination.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder config() {
        return $_field("config");
    }

    /**
     * Config of the external destination.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder config(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("config", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of event type filters added for streaming.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder eventTypeFilters() {
        return $_field("eventTypeFilters");
    }

    /**
     * List of event type filters added for streaming.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder eventTypeFilters(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventTypeFilters", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the destination.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the destination.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Secret token for the destination, will be non-empty value only for http category.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder secretToken() {
        return $_field("secretToken");
    }

    /**
     * Secret token for the destination, will be non-empty value only for http category.
     */
    public AuditEventStreamingDestinationInterfaceCgBuilder secretToken(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretToken", new CgFieldBuilder.WithoutArgs(), options);
    }

    public AuditEventStreamingDestinationInterfaceCgBuilder $_onGroupAuditEventStreamingDestination(Consumer<GroupAuditEventStreamingDestinationCgBuilder> selection) {
        return $_on(new GroupAuditEventStreamingDestinationCgBuilder(), selection);
    }

    public AuditEventStreamingDestinationInterfaceCgBuilder $_onGroupAuditEventStreamingDestination(GroupAuditEventStreamingDestinationCgBuilder selection) {
        return $_on(selection);
    }

    public AuditEventStreamingDestinationInterfaceCgBuilder $_onInstanceAuditEventStreamingDestination(Consumer<InstanceAuditEventStreamingDestinationCgBuilder> selection) {
        return $_on(new InstanceAuditEventStreamingDestinationCgBuilder(), selection);
    }

    public AuditEventStreamingDestinationInterfaceCgBuilder $_onInstanceAuditEventStreamingDestination(InstanceAuditEventStreamingDestinationCgBuilder selection) {
        return $_on(selection);
    }
}
