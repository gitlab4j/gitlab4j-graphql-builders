package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Contains statistics about a milestone
 */
public class MilestoneStatsCgBuilder extends CgTypeBuilder<MilestoneStatsCgBuilder> {

    public MilestoneStatsCgBuilder() {
        super("MilestoneStats");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MilestoneStatsCgBuilder $_addAllFields() {
        $_field("closedIssuesCount");
        $_field("totalIssuesCount");
        return this;
    }

    /**
     * Number of closed issues associated with the milestone.
     */
    public MilestoneStatsCgBuilder closedIssuesCount() {
        return $_field("closedIssuesCount");
    }

    /**
     * Number of closed issues associated with the milestone.
     */
    public MilestoneStatsCgBuilder closedIssuesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedIssuesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of issues associated with the milestone.
     */
    public MilestoneStatsCgBuilder totalIssuesCount() {
        return $_field("totalIssuesCount");
    }

    /**
     * Total number of issues associated with the milestone.
     */
    public MilestoneStatsCgBuilder totalIssuesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalIssuesCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
