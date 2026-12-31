package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Counts of pipeline schedules by status
 */
public class PipelineScheduleStatusCountCgBuilder extends CgTypeBuilder<PipelineScheduleStatusCountCgBuilder> {

    public PipelineScheduleStatusCountCgBuilder() {
        super("PipelineScheduleStatusCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineScheduleStatusCountCgBuilder $_addAllFields() {
        $_field("active");
        $_field("inactive");
        $_field("total");
        return this;
    }

    /**
     * Number of active pipeline schedules.
     */
    public PipelineScheduleStatusCountCgBuilder active() {
        return $_field("active");
    }

    /**
     * Number of active pipeline schedules.
     */
    public PipelineScheduleStatusCountCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of inactive pipeline schedules.
     */
    public PipelineScheduleStatusCountCgBuilder inactive() {
        return $_field("inactive");
    }

    /**
     * Number of inactive pipeline schedules.
     */
    public PipelineScheduleStatusCountCgBuilder inactive(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inactive", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of pipeline schedules.
     */
    public PipelineScheduleStatusCountCgBuilder total() {
        return $_field("total");
    }

    /**
     * Total number of pipeline schedules.
     */
    public PipelineScheduleStatusCountCgBuilder total(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new CgFieldBuilder.WithoutArgs(), options);
    }
}
