package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Recent failure history of a test case.
 */
public class RecentFailuresCgBuilder extends CgTypeBuilder<RecentFailuresCgBuilder> {

    public RecentFailuresCgBuilder() {
        super("RecentFailures");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RecentFailuresCgBuilder $_addAllFields() {
        $_field("baseBranch");
        $_field("count");
        return this;
    }

    /**
     * Name of the base branch of the project.
     */
    public RecentFailuresCgBuilder baseBranch() {
        return $_field("baseBranch");
    }

    /**
     * Name of the base branch of the project.
     */
    public RecentFailuresCgBuilder baseBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of times the test case has failed in the past 14 days.
     */
    public RecentFailuresCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of times the test case has failed in the past 14 days.
     */
    public RecentFailuresCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }
}
