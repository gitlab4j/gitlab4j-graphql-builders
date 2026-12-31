package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an external destination to stream group level audit events.
 */
public class GroupAuditEventStreamingDestinationCgBuilder extends CgTypeBuilder<GroupAuditEventStreamingDestinationCgBuilder> {

    public GroupAuditEventStreamingDestinationCgBuilder() {
        super("GroupAuditEventStreamingDestination");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupAuditEventStreamingDestinationCgBuilder $_addAllFields() {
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
    public GroupAuditEventStreamingDestinationCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Category of the external destination to send audit events to.
     */
    public GroupAuditEventStreamingDestinationCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of the external destination to send audit events to.
     */
    public GroupAuditEventStreamingDestinationCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Config of the external destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder config() {
        return $_field("config");
    }

    /**
     * Config of the external destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder config(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("config", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of event type filters added for streaming.
     */
    public GroupAuditEventStreamingDestinationCgBuilder eventTypeFilters() {
        return $_field("eventTypeFilters");
    }

    /**
     * List of event type filters added for streaming.
     */
    public GroupAuditEventStreamingDestinationCgBuilder eventTypeFilters(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventTypeFilters", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group to which the destination belongs.
     */
    public GroupAuditEventStreamingDestinationCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group to which the destination belongs.
     */
    public GroupAuditEventStreamingDestinationCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group to which the destination belongs.
     */
    public GroupAuditEventStreamingDestinationCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group to which the destination belongs.
     */
    public GroupAuditEventStreamingDestinationCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public GroupAuditEventStreamingDestinationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public GroupAuditEventStreamingDestinationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of subgroup or project filters for the destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder namespaceFilters(Consumer<GroupAuditEventNamespaceFilterCgBuilder> selection) {
        return $_field("namespaceFilters", new GroupAuditEventNamespaceFilterCgBuilder(), selection);
    }

    /**
     * List of subgroup or project filters for the destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder namespaceFilters(GroupAuditEventNamespaceFilterCgBuilder selection) {
        return $_field("namespaceFilters", selection);
    }

    /**
     * List of subgroup or project filters for the destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder namespaceFilters(Consumer<GroupAuditEventNamespaceFilterCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceFilters", new GroupAuditEventNamespaceFilterCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of subgroup or project filters for the destination.
     */
    public GroupAuditEventStreamingDestinationCgBuilder namespaceFilters(GroupAuditEventNamespaceFilterCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceFilters", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Secret token for the destination, will be non-empty value only for http category.
     */
    public GroupAuditEventStreamingDestinationCgBuilder secretToken() {
        return $_field("secretToken");
    }

    /**
     * Secret token for the destination, will be non-empty value only for http category.
     */
    public GroupAuditEventStreamingDestinationCgBuilder secretToken(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretToken", new CgFieldBuilder.WithoutArgs(), options);
    }
}
