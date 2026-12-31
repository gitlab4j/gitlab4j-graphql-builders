package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a HTTP header key/value that belongs to an instance level audit streaming destination.
 */
public class AuditEventsStreamingInstanceHeaderCgBuilder extends CgTypeBuilder<AuditEventsStreamingInstanceHeaderCgBuilder> {

    public AuditEventsStreamingInstanceHeaderCgBuilder() {
        super("AuditEventsStreamingInstanceHeader");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder $_addAllFields() {
        $_field("active");
        $_field("id");
        $_field("key");
        $_field("value");
        return this;
    }

    /**
     * Header is active or not.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder active() {
        return $_field("active");
    }

    /**
     * Header is active or not.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the header.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the header.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Key of the header.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder key() {
        return $_field("key");
    }

    /**
     * Key of the header.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the header.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the header.
     */
    public AuditEventsStreamingInstanceHeaderCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
