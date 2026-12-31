package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an external resource to send instance audit events to
 */
public class InstanceExternalAuditEventDestinationCgBuilder extends CgTypeBuilder<InstanceExternalAuditEventDestinationCgBuilder> {

    public InstanceExternalAuditEventDestinationCgBuilder() {
        super("InstanceExternalAuditEventDestination");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InstanceExternalAuditEventDestinationCgBuilder $_addAllFields() {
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
    public InstanceExternalAuditEventDestinationCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public InstanceExternalAuditEventDestinationCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External destination to send audit events to.
     */
    public InstanceExternalAuditEventDestinationCgBuilder destinationUrl() {
        return $_field("destinationUrl");
    }

    /**
     * External destination to send audit events to.
     */
    public InstanceExternalAuditEventDestinationCgBuilder destinationUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destinationUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of event type filters added for streaming.
     */
    public InstanceExternalAuditEventDestinationCgBuilder eventTypeFilters() {
        return $_field("eventTypeFilters");
    }

    /**
     * List of event type filters added for streaming.
     */
    public InstanceExternalAuditEventDestinationCgBuilder eventTypeFilters(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventTypeFilters", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of additional HTTP headers sent with each event.
     */
    public InstanceExternalAuditEventDestinationCgBuilder headers(Consumer<AuditEventsStreamingInstanceHeaderConnectionCgBuilder> selection) {
        return $_field("headers", new AuditEventsStreamingInstanceHeaderConnectionCgBuilder(), selection);
    }

    /**
     * List of additional HTTP headers sent with each event.
     */
    public InstanceExternalAuditEventDestinationCgBuilder headers(AuditEventsStreamingInstanceHeaderConnectionCgBuilder selection) {
        return $_field("headers", selection);
    }

    /**
     * List of additional HTTP headers sent with each event.
     */
    public InstanceExternalAuditEventDestinationCgBuilder headers(Consumer<AuditEventsStreamingInstanceHeaderConnectionCgBuilder> selection, Consumer<HeadersArgs> options) {
        return $_field("headers", new AuditEventsStreamingInstanceHeaderConnectionCgBuilder(), selection, new HeadersArgs(), options);
    }

    /**
     * List of additional HTTP headers sent with each event.
     */
    public InstanceExternalAuditEventDestinationCgBuilder headers(AuditEventsStreamingInstanceHeaderConnectionCgBuilder selection, Consumer<HeadersArgs> options) {
        return $_field("headers", selection, new HeadersArgs(), options);
    }

    /**
     * ID of the destination.
     */
    public InstanceExternalAuditEventDestinationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the destination.
     */
    public InstanceExternalAuditEventDestinationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public InstanceExternalAuditEventDestinationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public InstanceExternalAuditEventDestinationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification token to validate source of event.
     */
    public InstanceExternalAuditEventDestinationCgBuilder verificationToken() {
        return $_field("verificationToken");
    }

    /**
     * Verification token to validate source of event.
     */
    public InstanceExternalAuditEventDestinationCgBuilder verificationToken(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationToken", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>headers</code>. The required ones are always parameters of the method.
     */
    public static class HeadersArgs extends CgFieldBuilder<HeadersArgs> {

        public HeadersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public HeadersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public HeadersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public HeadersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public HeadersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public HeadersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public HeadersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public HeadersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public HeadersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
