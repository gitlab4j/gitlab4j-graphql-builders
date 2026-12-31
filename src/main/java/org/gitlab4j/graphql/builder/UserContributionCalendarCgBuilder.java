package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A user's contribution calendar: the profile page's activity heatmap for the past year.
 */
public class UserContributionCalendarCgBuilder extends CgTypeBuilder<UserContributionCalendarCgBuilder> {

    public UserContributionCalendarCgBuilder() {
        super("UserContributionCalendar");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserContributionCalendarCgBuilder $_addAllFields() {
        $_field("timezone");
        $_field("totalCount");
        $_field("utcOffset");
        return this;
    }

    /**
     * Days with at least one contribution, oldest first.
     */
    public UserContributionCalendarCgBuilder days(Consumer<UserContributionDayCgBuilder> selection) {
        return $_field("days", new UserContributionDayCgBuilder(), selection);
    }

    /**
     * Days with at least one contribution, oldest first.
     */
    public UserContributionCalendarCgBuilder days(UserContributionDayCgBuilder selection) {
        return $_field("days", selection);
    }

    /**
     * Days with at least one contribution, oldest first.
     */
    public UserContributionCalendarCgBuilder days(Consumer<UserContributionDayCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("days", new UserContributionDayCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Days with at least one contribution, oldest first.
     */
    public UserContributionCalendarCgBuilder days(UserContributionDayCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("days", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the timezone the days are counted in: the user's timezone, or the instance default if the user has not set one.
     */
    public UserContributionCalendarCgBuilder timezone() {
        return $_field("timezone");
    }

    /**
     * Identifier of the timezone the days are counted in: the user's timezone, or the instance default if the user has not set one.
     */
    public UserContributionCalendarCgBuilder timezone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timezone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of contributions in the past year.
     */
    public UserContributionCalendarCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of contributions in the past year.
     */
    public UserContributionCalendarCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Offset of `timezone` from UTC, in seconds, as of the request.
     */
    public UserContributionCalendarCgBuilder utcOffset() {
        return $_field("utcOffset");
    }

    /**
     * Offset of `timezone` from UTC, in seconds, as of the request.
     */
    public UserContributionCalendarCgBuilder utcOffset(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("utcOffset", new CgFieldBuilder.WithoutArgs(), options);
    }
}
