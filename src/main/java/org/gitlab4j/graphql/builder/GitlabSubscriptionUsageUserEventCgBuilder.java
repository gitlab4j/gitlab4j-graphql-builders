package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes a usage event for the subscription.
 */
public class GitlabSubscriptionUsageUserEventCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageUserEventCgBuilder> {

    public GitlabSubscriptionUsageUserEventCgBuilder() {
        super("GitlabSubscriptionUsageUserEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder $_addAllFields() {
        $_field("billable");
        $_field("creditsUsed");
        $_field("eventType");
        $_field("flowType");
        $_field("locationId");
        $_field("sessionLink");
        $_field("skipReason");
        $_field("timestamp");
        return this;
    }

    /**
     * Whether the event was billed. Only populated when `events` was queried with `includeNonBillable: true`; null otherwise, and null when the Customer Portal does not report it.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder billable() {
        return $_field("billable");
    }

    /**
     * Whether the event was billed. Only populated when `events` was queried with `includeNonBillable: true`; null otherwise, and null when the Customer Portal does not report it.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder billable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("billable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Credits consumed on the date.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * GitLab Credits consumed on the date.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Event type. Null when `events` was queried with `includeNonBillable: true`; use `flowType`.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder eventType() {
        return $_field("eventType");
    }

    /**
     * Event type. Null when `events` was queried with `includeNonBillable: true`; use `flowType`.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder eventType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User-friendly display name for the event flow type.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder flowType() {
        return $_field("flowType");
    }

    /**
     * User-friendly display name for the event flow type.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder flowType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Event location: project or namespace.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder location(Consumer<GitlabSubscriptionUsageEventLocationCgBuilder> selection) {
        return $_field("location", new GitlabSubscriptionUsageEventLocationCgBuilder(), selection);
    }

    /**
     * Event location: project or namespace.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder location(GitlabSubscriptionUsageEventLocationCgBuilder selection) {
        return $_field("location", selection);
    }

    /**
     * Event location: project or namespace.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder location(Consumer<GitlabSubscriptionUsageEventLocationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new GitlabSubscriptionUsageEventLocationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Event location: project or namespace.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder location(GitlabSubscriptionUsageEventLocationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the event location. Populated even when the referenced record is deleted or not visible to the user, unlike `location`. When both fields are present, they identify the same record.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder locationId() {
        return $_field("locationId");
    }

    /**
     * Global ID of the event location. Populated even when the referenced record is deleted or not visible to the user, unlike `location`. When both fields are present, they identify the same record.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder locationId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("locationId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the agent session associated with the event.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder sessionLink() {
        return $_field("sessionLink");
    }

    /**
     * URL of the agent session associated with the event.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder sessionLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the event was not billed, as recorded on the usage event. Null for billable events and for skipped events without a recorded reason.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder skipReason() {
        return $_field("skipReason");
    }

    /**
     * Reason the event was not billed, as recorded on the usage event. Null for billable events and for skipped events without a recorded reason.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder skipReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("skipReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time of the event.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * Date and time of the event.
     */
    public GitlabSubscriptionUsageUserEventCgBuilder timestamp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timestamp", new CgFieldBuilder.WithoutArgs(), options);
    }
}
