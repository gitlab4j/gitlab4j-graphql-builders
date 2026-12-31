package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Active trial information
 */
public class ActiveTrialCgBuilder extends CgTypeBuilder<ActiveTrialCgBuilder> {

    public ActiveTrialCgBuilder() {
        super("ActiveTrial");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ActiveTrialCgBuilder $_addAllFields() {
        $_field("endDate");
        $_field("startDate");
        return this;
    }

    /**
     * Trial end date.
     */
    public ActiveTrialCgBuilder endDate() {
        return $_field("endDate");
    }

    /**
     * Trial end date.
     */
    public ActiveTrialCgBuilder endDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trial start date.
     */
    public ActiveTrialCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Trial start date.
     */
    public ActiveTrialCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }
}
