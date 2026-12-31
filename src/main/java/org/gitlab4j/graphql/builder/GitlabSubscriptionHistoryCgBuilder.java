package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the subscription history of a given namespace
 */
public class GitlabSubscriptionHistoryCgBuilder extends CgTypeBuilder<GitlabSubscriptionHistoryCgBuilder> {

    public GitlabSubscriptionHistoryCgBuilder() {
        super("GitlabSubscriptionHistory");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionHistoryCgBuilder $_addAllFields() {
        $_field("changeType");
        $_field("createdAt");
        $_field("endDate");
        $_field("maxSeatsUsed");
        $_field("seats");
        $_field("seatsInUse");
        $_field("startDate");
        return this;
    }

    /**
     * Indicates what type of change in the subscription has happened.
     */
    public GitlabSubscriptionHistoryCgBuilder changeType() {
        return $_field("changeType");
    }

    /**
     * Indicates what type of change in the subscription has happened.
     */
    public GitlabSubscriptionHistoryCgBuilder changeType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("changeType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the subscription history entry creation.
     */
    public GitlabSubscriptionHistoryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the subscription history entry creation.
     */
    public GitlabSubscriptionHistoryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subscription end date.
     */
    public GitlabSubscriptionHistoryCgBuilder endDate() {
        return $_field("endDate");
    }

    /**
     * Subscription end date.
     */
    public GitlabSubscriptionHistoryCgBuilder endDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum seats used in subscription.
     */
    public GitlabSubscriptionHistoryCgBuilder maxSeatsUsed() {
        return $_field("maxSeatsUsed");
    }

    /**
     * Maximum seats used in subscription.
     */
    public GitlabSubscriptionHistoryCgBuilder maxSeatsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxSeatsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Seats purchased in subscription.
     */
    public GitlabSubscriptionHistoryCgBuilder seats() {
        return $_field("seats");
    }

    /**
     * Seats purchased in subscription.
     */
    public GitlabSubscriptionHistoryCgBuilder seats(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("seats", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Seats being used in subscription.
     */
    public GitlabSubscriptionHistoryCgBuilder seatsInUse() {
        return $_field("seatsInUse");
    }

    /**
     * Seats being used in subscription.
     */
    public GitlabSubscriptionHistoryCgBuilder seatsInUse(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("seatsInUse", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subscription start date.
     */
    public GitlabSubscriptionHistoryCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Subscription start date.
     */
    public GitlabSubscriptionHistoryCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }
}
