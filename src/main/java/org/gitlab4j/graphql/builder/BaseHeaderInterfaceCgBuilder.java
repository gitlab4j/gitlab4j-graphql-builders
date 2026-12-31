package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class BaseHeaderInterfaceCgBuilder extends CgTypeBuilder<BaseHeaderInterfaceCgBuilder> {

    public BaseHeaderInterfaceCgBuilder() {
        super("BaseHeaderInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BaseHeaderInterfaceCgBuilder $_addAllFields() {
        $_field("active");
        $_field("id");
        $_field("key");
        $_field("value");
        return this;
    }

    /**
     * Header is active or not.
     */
    public BaseHeaderInterfaceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Header is active or not.
     */
    public BaseHeaderInterfaceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the header.
     */
    public BaseHeaderInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the header.
     */
    public BaseHeaderInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Key of the header.
     */
    public BaseHeaderInterfaceCgBuilder key() {
        return $_field("key");
    }

    /**
     * Key of the header.
     */
    public BaseHeaderInterfaceCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the header.
     */
    public BaseHeaderInterfaceCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the header.
     */
    public BaseHeaderInterfaceCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    public BaseHeaderInterfaceCgBuilder $_onAuditEventStreamingHeader(Consumer<AuditEventStreamingHeaderCgBuilder> selection) {
        return $_on(new AuditEventStreamingHeaderCgBuilder(), selection);
    }

    public BaseHeaderInterfaceCgBuilder $_onAuditEventStreamingHeader(AuditEventStreamingHeaderCgBuilder selection) {
        return $_on(selection);
    }

    public BaseHeaderInterfaceCgBuilder $_onAuditEventsStreamingInstanceHeader(Consumer<AuditEventsStreamingInstanceHeaderCgBuilder> selection) {
        return $_on(new AuditEventsStreamingInstanceHeaderCgBuilder(), selection);
    }

    public BaseHeaderInterfaceCgBuilder $_onAuditEventsStreamingInstanceHeader(AuditEventsStreamingInstanceHeaderCgBuilder selection) {
        return $_on(selection);
    }
}
