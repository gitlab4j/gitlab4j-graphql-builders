package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Plan limits for the current project.
 */
public class ProjectPlanLimitsCgBuilder extends CgTypeBuilder<ProjectPlanLimitsCgBuilder> {

    public ProjectPlanLimitsCgBuilder() {
        super("ProjectPlanLimits");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectPlanLimitsCgBuilder $_addAllFields() {
        $_field("ciPipelineSchedules");
        return this;
    }

    /**
     * Maximum number of pipeline schedules allowed per project.
     */
    public ProjectPlanLimitsCgBuilder ciPipelineSchedules() {
        return $_field("ciPipelineSchedules");
    }

    /**
     * Maximum number of pipeline schedules allowed per project.
     */
    public ProjectPlanLimitsCgBuilder ciPipelineSchedules(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciPipelineSchedules", new CgFieldBuilder.WithoutArgs(), options);
    }
}
