package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an external destination to stream instance level audit events.
 */
public class InstanceAuditEventStreamingDestinationCgBuilder extends CgTypeBuilder<InstanceAuditEventStreamingDestinationCgBuilder> {

    public InstanceAuditEventStreamingDestinationCgBuilder() {
        super("InstanceAuditEventStreamingDestination");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder $_addAllFields() {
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
    public InstanceAuditEventStreamingDestinationCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Category of the external destination to send audit events to.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of the external destination to send audit events to.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Config of the external destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder config() {
        return $_field("config");
    }

    /**
     * Config of the external destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder config(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("config", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of event type filters added for streaming.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder eventTypeFilters() {
        return $_field("eventTypeFilters");
    }

    /**
     * List of event type filters added for streaming.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder eventTypeFilters(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventTypeFilters", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of subgroup or project filters for the destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder namespaceFilters(Consumer<InstanceAuditEventNamespaceFilterCgBuilder> selection) {
        return $_field("namespaceFilters", new InstanceAuditEventNamespaceFilterCgBuilder(), selection);
    }

    /**
     * List of subgroup or project filters for the destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder namespaceFilters(InstanceAuditEventNamespaceFilterCgBuilder selection) {
        return $_field("namespaceFilters", selection);
    }

    /**
     * List of subgroup or project filters for the destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder namespaceFilters(Consumer<InstanceAuditEventNamespaceFilterCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceFilters", new InstanceAuditEventNamespaceFilterCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of subgroup or project filters for the destination.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder namespaceFilters(InstanceAuditEventNamespaceFilterCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceFilters", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Secret token for the destination, will be non-empty value only for http category.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder secretToken() {
        return $_field("secretToken");
    }

    /**
     * Secret token for the destination, will be non-empty value only for http category.
     */
    public InstanceAuditEventStreamingDestinationCgBuilder secretToken(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretToken", new CgFieldBuilder.WithoutArgs(), options);
    }
}
