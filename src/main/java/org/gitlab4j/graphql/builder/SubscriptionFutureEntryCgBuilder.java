package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an entry from the future subscriptions
 */
public class SubscriptionFutureEntryCgBuilder extends CgTypeBuilder<SubscriptionFutureEntryCgBuilder> {

    public SubscriptionFutureEntryCgBuilder() {
        super("SubscriptionFutureEntry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SubscriptionFutureEntryCgBuilder $_addAllFields() {
        $_field("company");
        $_field("email");
        $_field("expiresAt");
        $_field("name");
        $_field("plan");
        $_field("startsAt");
        $_field("type");
        $_field("usersInLicenseCount");
        return this;
    }

    /**
     * Company of the licensee.
     */
    public SubscriptionFutureEntryCgBuilder company() {
        return $_field("company");
    }

    /**
     * Company of the licensee.
     */
    public SubscriptionFutureEntryCgBuilder company(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("company", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email of the licensee.
     */
    public SubscriptionFutureEntryCgBuilder email() {
        return $_field("email");
    }

    /**
     * Email of the licensee.
     */
    public SubscriptionFutureEntryCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license expires.
     */
    public SubscriptionFutureEntryCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Date when the license expires.
     */
    public SubscriptionFutureEntryCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the licensee.
     */
    public SubscriptionFutureEntryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the licensee.
     */
    public SubscriptionFutureEntryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the subscription plan.
     */
    public SubscriptionFutureEntryCgBuilder plan() {
        return $_field("plan");
    }

    /**
     * Name of the subscription plan.
     */
    public SubscriptionFutureEntryCgBuilder plan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license started.
     */
    public SubscriptionFutureEntryCgBuilder startsAt() {
        return $_field("startsAt");
    }

    /**
     * Date when the license started.
     */
    public SubscriptionFutureEntryCgBuilder startsAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startsAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of license the subscription will yield.
     */
    public SubscriptionFutureEntryCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of license the subscription will yield.
     */
    public SubscriptionFutureEntryCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of paid user seats.
     */
    public SubscriptionFutureEntryCgBuilder usersInLicenseCount() {
        return $_field("usersInLicenseCount");
    }

    /**
     * Number of paid user seats.
     */
    public SubscriptionFutureEntryCgBuilder usersInLicenseCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersInLicenseCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
