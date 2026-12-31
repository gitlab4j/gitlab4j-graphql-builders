package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a HTTP header key/value that belongs to an audit streaming destination.
 */
public class AuditEventStreamingHeaderCgBuilder extends CgTypeBuilder<AuditEventStreamingHeaderCgBuilder> {

    public AuditEventStreamingHeaderCgBuilder() {
        super("AuditEventStreamingHeader");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventStreamingHeaderCgBuilder $_addAllFields() {
        $_field("active");
        $_field("id");
        $_field("key");
        $_field("value");
        return this;
    }

    /**
     * Header is active or not.
     */
    public AuditEventStreamingHeaderCgBuilder active() {
        return $_field("active");
    }

    /**
     * Header is active or not.
     */
    public AuditEventStreamingHeaderCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the header.
     */
    public AuditEventStreamingHeaderCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the header.
     */
    public AuditEventStreamingHeaderCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Key of the header.
     */
    public AuditEventStreamingHeaderCgBuilder key() {
        return $_field("key");
    }

    /**
     * Key of the header.
     */
    public AuditEventStreamingHeaderCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the header.
     */
    public AuditEventStreamingHeaderCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the header.
     */
    public AuditEventStreamingHeaderCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
