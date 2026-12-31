package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PreviewBillableUserChangeCgBuilder extends CgTypeBuilder<PreviewBillableUserChangeCgBuilder> {

    public PreviewBillableUserChangeCgBuilder() {
        super("PreviewBillableUserChange");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PreviewBillableUserChangeCgBuilder $_addAllFields() {
        $_field("newBillableUserCount");
        $_field("seatsInSubscription");
        $_field("willIncreaseOverage");
        return this;
    }

    /**
     * Total number of billable users after change.
     */
    public PreviewBillableUserChangeCgBuilder newBillableUserCount() {
        return $_field("newBillableUserCount");
    }

    /**
     * Total number of billable users after change.
     */
    public PreviewBillableUserChangeCgBuilder newBillableUserCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newBillableUserCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of seats in subscription.
     */
    public PreviewBillableUserChangeCgBuilder seatsInSubscription() {
        return $_field("seatsInSubscription");
    }

    /**
     * Number of seats in subscription.
     */
    public PreviewBillableUserChangeCgBuilder seatsInSubscription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("seatsInSubscription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If the group will have an increased overage after change.
     */
    public PreviewBillableUserChangeCgBuilder willIncreaseOverage() {
        return $_field("willIncreaseOverage");
    }

    /**
     * If the group will have an increased overage after change.
     */
    public PreviewBillableUserChangeCgBuilder willIncreaseOverage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("willIncreaseOverage", new CgFieldBuilder.WithoutArgs(), options);
    }
}
