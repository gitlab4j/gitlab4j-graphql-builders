package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a subgroup or project filter that belongs to a group level external audit event streaming destination.
 */
public class GroupAuditEventNamespaceFilterCgBuilder extends CgTypeBuilder<GroupAuditEventNamespaceFilterCgBuilder> {

    public GroupAuditEventNamespaceFilterCgBuilder() {
        super("GroupAuditEventNamespaceFilter");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupAuditEventNamespaceFilterCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Destination to which the filter belongs.
     */
    public GroupAuditEventNamespaceFilterCgBuilder externalStreamingDestination(Consumer<GroupAuditEventStreamingDestinationCgBuilder> selection) {
        return $_field("externalStreamingDestination", new GroupAuditEventStreamingDestinationCgBuilder(), selection);
    }

    /**
     * Destination to which the filter belongs.
     */
    public GroupAuditEventNamespaceFilterCgBuilder externalStreamingDestination(GroupAuditEventStreamingDestinationCgBuilder selection) {
        return $_field("externalStreamingDestination", selection);
    }

    /**
     * Destination to which the filter belongs.
     */
    public GroupAuditEventNamespaceFilterCgBuilder externalStreamingDestination(Consumer<GroupAuditEventStreamingDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalStreamingDestination", new GroupAuditEventStreamingDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Destination to which the filter belongs.
     */
    public GroupAuditEventNamespaceFilterCgBuilder externalStreamingDestination(GroupAuditEventStreamingDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalStreamingDestination", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the filter.
     */
    public GroupAuditEventNamespaceFilterCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the filter.
     */
    public GroupAuditEventNamespaceFilterCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public GroupAuditEventNamespaceFilterCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public GroupAuditEventNamespaceFilterCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public GroupAuditEventNamespaceFilterCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public GroupAuditEventNamespaceFilterCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
