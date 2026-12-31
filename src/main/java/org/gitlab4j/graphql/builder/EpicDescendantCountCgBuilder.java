package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Counts of descendent epics
 */
public class EpicDescendantCountCgBuilder extends CgTypeBuilder<EpicDescendantCountCgBuilder> {

    public EpicDescendantCountCgBuilder() {
        super("EpicDescendantCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicDescendantCountCgBuilder $_addAllFields() {
        $_field("closedEpics");
        $_field("closedIssues");
        $_field("openedEpics");
        $_field("openedIssues");
        return this;
    }

    /**
     * Number of closed child epics.
     */
    public EpicDescendantCountCgBuilder closedEpics() {
        return $_field("closedEpics");
    }

    /**
     * Number of closed child epics.
     */
    public EpicDescendantCountCgBuilder closedEpics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedEpics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of closed epic issues.
     */
    public EpicDescendantCountCgBuilder closedIssues() {
        return $_field("closedIssues");
    }

    /**
     * Number of closed epic issues.
     */
    public EpicDescendantCountCgBuilder closedIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of opened child epics.
     */
    public EpicDescendantCountCgBuilder openedEpics() {
        return $_field("openedEpics");
    }

    /**
     * Number of opened child epics.
     */
    public EpicDescendantCountCgBuilder openedEpics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openedEpics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of opened epic issues.
     */
    public EpicDescendantCountCgBuilder openedIssues() {
        return $_field("openedIssues");
    }

    /**
     * Number of opened epic issues.
     */
    public EpicDescendantCountCgBuilder openedIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openedIssues", new CgFieldBuilder.WithoutArgs(), options);
    }
}
