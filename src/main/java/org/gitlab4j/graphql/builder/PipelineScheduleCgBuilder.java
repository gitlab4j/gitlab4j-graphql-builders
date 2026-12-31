package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a pipeline schedule
 */
public class PipelineScheduleCgBuilder extends CgTypeBuilder<PipelineScheduleCgBuilder> {

    public PipelineScheduleCgBuilder() {
        super("PipelineSchedule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineScheduleCgBuilder $_addAllFields() {
        $_field("active");
        $_field("createdAt");
        $_field("cron");
        $_field("cronTimezone");
        $_field("description");
        $_field("editPath");
        $_field("forTag");
        $_field("id");
        $_field("nextRunAt");
        $_field("realNextRun");
        $_field("ref");
        $_field("refForDisplay");
        $_field("refPath");
        $_field("updatedAt");
        return this;
    }

    /**
     * Indicates if the pipeline schedule is active.
     */
    public PipelineScheduleCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates if the pipeline schedule is active.
     */
    public PipelineScheduleCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the pipeline schedule was created.
     */
    public PipelineScheduleCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the pipeline schedule was created.
     */
    public PipelineScheduleCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cron notation for the schedule.
     */
    public PipelineScheduleCgBuilder cron() {
        return $_field("cron");
    }

    /**
     * Cron notation for the schedule.
     */
    public PipelineScheduleCgBuilder cron(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cron", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timezone for the pipeline schedule.
     */
    public PipelineScheduleCgBuilder cronTimezone() {
        return $_field("cronTimezone");
    }

    /**
     * Timezone for the pipeline schedule.
     */
    public PipelineScheduleCgBuilder cronTimezone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cronTimezone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Edit path of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Edit path of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a pipelines schedule belongs to a tag.
     */
    public PipelineScheduleCgBuilder forTag() {
        return $_field("forTag");
    }

    /**
     * Indicates if a pipelines schedule belongs to a tag.
     */
    public PipelineScheduleCgBuilder forTag(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forTag", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs configured for the pipeline schedule. Introduced in GitLab 17.10: Status: Experiment.
     */
    public PipelineScheduleCgBuilder inputs(Consumer<CiInputsFieldConnectionCgBuilder> selection) {
        return $_field("inputs", new CiInputsFieldConnectionCgBuilder(), selection);
    }

    /**
     * Inputs configured for the pipeline schedule. Introduced in GitLab 17.10: Status: Experiment.
     */
    public PipelineScheduleCgBuilder inputs(CiInputsFieldConnectionCgBuilder selection) {
        return $_field("inputs", selection);
    }

    /**
     * Inputs configured for the pipeline schedule. Introduced in GitLab 17.10: Status: Experiment.
     */
    public PipelineScheduleCgBuilder inputs(Consumer<CiInputsFieldConnectionCgBuilder> selection, Consumer<InputsArgs> options) {
        return $_field("inputs", new CiInputsFieldConnectionCgBuilder(), selection, new InputsArgs(), options);
    }

    /**
     * Inputs configured for the pipeline schedule. Introduced in GitLab 17.10: Status: Experiment.
     */
    public PipelineScheduleCgBuilder inputs(CiInputsFieldConnectionCgBuilder selection, Consumer<InputsArgs> options) {
        return $_field("inputs", selection, new InputsArgs(), options);
    }

    /**
     * Last pipeline object.
     */
    public PipelineScheduleCgBuilder lastPipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("lastPipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Last pipeline object.
     */
    public PipelineScheduleCgBuilder lastPipeline(PipelineCgBuilder selection) {
        return $_field("lastPipeline", selection);
    }

    /**
     * Last pipeline object.
     */
    public PipelineScheduleCgBuilder lastPipeline(Consumer<PipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastPipeline", new PipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last pipeline object.
     */
    public PipelineScheduleCgBuilder lastPipeline(PipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastPipeline", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time when the next pipeline will run.
     */
    public PipelineScheduleCgBuilder nextRunAt() {
        return $_field("nextRunAt");
    }

    /**
     * Time when the next pipeline will run.
     */
    public PipelineScheduleCgBuilder nextRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Owner of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder owner(Consumer<UserCoreCgBuilder> selection) {
        return $_field("owner", new UserCoreCgBuilder(), selection);
    }

    /**
     * Owner of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder owner(UserCoreCgBuilder selection) {
        return $_field("owner", selection);
    }

    /**
     * Owner of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder owner(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("owner", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Owner of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder owner(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("owner", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time when the next pipeline will run.
     */
    public PipelineScheduleCgBuilder realNextRun() {
        return $_field("realNextRun");
    }

    /**
     * Time when the next pipeline will run.
     */
    public PipelineScheduleCgBuilder realNextRun(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("realNextRun", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ref of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder ref() {
        return $_field("ref");
    }

    /**
     * Ref of the pipeline schedule.
     */
    public PipelineScheduleCgBuilder ref(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git ref for the pipeline schedule.
     */
    public PipelineScheduleCgBuilder refForDisplay() {
        return $_field("refForDisplay");
    }

    /**
     * Git ref for the pipeline schedule.
     */
    public PipelineScheduleCgBuilder refForDisplay(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refForDisplay", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the ref that triggered the pipeline.
     */
    public PipelineScheduleCgBuilder refPath() {
        return $_field("refPath");
    }

    /**
     * Path to the ref that triggered the pipeline.
     */
    public PipelineScheduleCgBuilder refPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the pipeline schedule was last updated.
     */
    public PipelineScheduleCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the pipeline schedule was last updated.
     */
    public PipelineScheduleCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineScheduleCgBuilder userPermissions(Consumer<PipelineSchedulePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new PipelineSchedulePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineScheduleCgBuilder userPermissions(PipelineSchedulePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineScheduleCgBuilder userPermissions(Consumer<PipelineSchedulePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new PipelineSchedulePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineScheduleCgBuilder userPermissions(PipelineSchedulePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline schedule variables.
     */
    public PipelineScheduleCgBuilder variables(Consumer<PipelineScheduleVariableConnectionCgBuilder> selection) {
        return $_field("variables", new PipelineScheduleVariableConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline schedule variables.
     */
    public PipelineScheduleCgBuilder variables(PipelineScheduleVariableConnectionCgBuilder selection) {
        return $_field("variables", selection);
    }

    /**
     * Pipeline schedule variables.
     */
    public PipelineScheduleCgBuilder variables(Consumer<PipelineScheduleVariableConnectionCgBuilder> selection, Consumer<VariablesArgs> options) {
        return $_field("variables", new PipelineScheduleVariableConnectionCgBuilder(), selection, new VariablesArgs(), options);
    }

    /**
     * Pipeline schedule variables.
     */
    public PipelineScheduleCgBuilder variables(PipelineScheduleVariableConnectionCgBuilder selection, Consumer<VariablesArgs> options) {
        return $_field("variables", selection, new VariablesArgs(), options);
    }

    /**
     * Arguments of <code>inputs</code>. The required ones are always parameters of the method.
     */
    public static class InputsArgs extends CgFieldBuilder<InputsArgs> {

        public InputsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InputsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InputsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InputsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InputsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InputsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InputsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InputsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InputsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>variables</code>. The required ones are always parameters of the method.
     */
    public static class VariablesArgs extends CgFieldBuilder<VariablesArgs> {

        public VariablesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VariablesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VariablesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VariablesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VariablesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VariablesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VariablesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VariablesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VariablesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
