package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * One day with at least one contribution on a user's contribution calendar.
 */
public class UserContributionDayCgBuilder extends CgTypeBuilder<UserContributionDayCgBuilder> {

    public UserContributionDayCgBuilder() {
        super("UserContributionDay");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserContributionDayCgBuilder $_addAllFields() {
        $_field("count");
        $_field("date");
        return this;
    }

    /**
     * Number of contributions on the day.
     */
    public UserContributionDayCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of contributions on the day.
     */
    public UserContributionDayCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the contributions, in the user's timezone.
     */
    public UserContributionDayCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date of the contributions, in the user's timezone.
     */
    public UserContributionDayCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }
}
