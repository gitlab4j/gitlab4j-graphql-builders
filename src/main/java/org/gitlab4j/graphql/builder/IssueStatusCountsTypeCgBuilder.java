package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents total number of issues for the represented statuses
 */
public class IssueStatusCountsTypeCgBuilder extends CgTypeBuilder<IssueStatusCountsTypeCgBuilder> {

    public IssueStatusCountsTypeCgBuilder() {
        super("IssueStatusCountsType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IssueStatusCountsTypeCgBuilder $_addAllFields() {
        $_field("all");
        $_field("closed");
        $_field("opened");
        return this;
    }

    /**
     * Number of issues with status ALL for the project
     */
    public IssueStatusCountsTypeCgBuilder all() {
        return $_field("all");
    }

    /**
     * Number of issues with status ALL for the project
     */
    public IssueStatusCountsTypeCgBuilder all(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("all", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of issues with status CLOSED for the project
     */
    public IssueStatusCountsTypeCgBuilder closed() {
        return $_field("closed");
    }

    /**
     * Number of issues with status CLOSED for the project
     */
    public IssueStatusCountsTypeCgBuilder closed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of issues with status OPENED for the project
     */
    public IssueStatusCountsTypeCgBuilder opened() {
        return $_field("opened");
    }

    /**
     * Number of issues with status OPENED for the project
     */
    public IssueStatusCountsTypeCgBuilder opened(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("opened", new CgFieldBuilder.WithoutArgs(), options);
    }
}
