package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a subgroup or project filter that belongs to an external audit event streaming destination.
 */
public class AuditEventStreamingHTTPNamespaceFilterCgBuilder extends CgTypeBuilder<AuditEventStreamingHTTPNamespaceFilterCgBuilder> {

    public AuditEventStreamingHTTPNamespaceFilterCgBuilder() {
        super("AuditEventStreamingHTTPNamespaceFilter");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Destination to which the filter belongs.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder externalAuditEventDestination(Consumer<ExternalAuditEventDestinationCgBuilder> selection) {
        return $_field("externalAuditEventDestination", new ExternalAuditEventDestinationCgBuilder(), selection);
    }

    /**
     * Destination to which the filter belongs.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder externalAuditEventDestination(ExternalAuditEventDestinationCgBuilder selection) {
        return $_field("externalAuditEventDestination", selection);
    }

    /**
     * Destination to which the filter belongs.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder externalAuditEventDestination(Consumer<ExternalAuditEventDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalAuditEventDestination", new ExternalAuditEventDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Destination to which the filter belongs.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder externalAuditEventDestination(ExternalAuditEventDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalAuditEventDestination", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the filter.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the filter.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group or project namespace the filter belongs to.
     */
    public AuditEventStreamingHTTPNamespaceFilterCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
