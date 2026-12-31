package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a subgroup or project filter that belongs to an instance level external audit event streaming destination.
 */
public class InstanceAuditEventNamespaceFilterCgBuilder extends CgTypeBuilder<InstanceAuditEventNamespaceFilterCgBuilder> {

    public InstanceAuditEventNamespaceFilterCgBuilder() {
        super("InstanceAuditEventNamespaceFilter");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Destination to which the filter belongs.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder externalStreamingDestination(Consumer<InstanceAuditEventStreamingDestinationCgBuilder> selection) {
        return $_field("externalStreamingDestination", new InstanceAuditEventStreamingDestinationCgBuilder(), selection);
    }

    /**
     * Destination to which the filter belongs.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder externalStreamingDestination(InstanceAuditEventStreamingDestinationCgBuilder selection) {
        return $_field("externalStreamingDestination", selection);
    }

    /**
     * Destination to which the filter belongs.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder externalStreamingDestination(Consumer<InstanceAuditEventStreamingDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalStreamingDestination", new InstanceAuditEventStreamingDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Destination to which the filter belongs.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder externalStreamingDestination(InstanceAuditEventStreamingDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalStreamingDestination", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the filter.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the filter.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public InstanceAuditEventNamespaceFilterCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
