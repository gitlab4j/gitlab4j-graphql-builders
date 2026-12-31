package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the pipeline execution schedule policy
 */
public class PipelineExecutionSchedulePolicyCgBuilder extends CgTypeBuilder<PipelineExecutionSchedulePolicyCgBuilder> {

    public PipelineExecutionSchedulePolicyCgBuilder() {
        super("PipelineExecutionSchedulePolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineExecutionSchedulePolicyCgBuilder $_addAllFields() {
        $_field("description");
        $_field("editPath");
        $_field("enabled");
        $_field("name");
        $_field("policyBlobFilePath");
        $_field("updatedAt");
        $_field("warnings");
        $_field("yaml");
        return this;
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder csp() {
        return $_field("csp");
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder csp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("csp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of policy edit page.
     */
    public PipelineExecutionSchedulePolicyCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * URL of policy edit page.
     */
    public PipelineExecutionSchedulePolicyCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public PipelineExecutionSchedulePolicyCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public PipelineExecutionSchedulePolicyCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the policy file in the project.
     */
    public PipelineExecutionSchedulePolicyCgBuilder policyBlobFilePath() {
        return $_field("policyBlobFilePath");
    }

    /**
     * Path to the policy file in the project.
     */
    public PipelineExecutionSchedulePolicyCgBuilder policyBlobFilePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyBlobFilePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder policyConfigurationId() {
        return $_field("policyConfigurationId");
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder policyConfigurationId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyConfigurationId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection);
    }

    /**
     * Scope of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder policyScope(PolicyScopeCgBuilder selection) {
        return $_field("policyScope", selection);
    }

    /**
     * Scope of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder policyScope(PolicyScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipelines created by this scheduled policy. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder schedulePipelines(Consumer<PolicySchedulePipelineConnectionCgBuilder> selection) {
        return $_field("schedulePipelines", new PolicySchedulePipelineConnectionCgBuilder(), selection);
    }

    /**
     * Pipelines created by this scheduled policy. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder schedulePipelines(PolicySchedulePipelineConnectionCgBuilder selection) {
        return $_field("schedulePipelines", selection);
    }

    /**
     * Pipelines created by this scheduled policy. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder schedulePipelines(Consumer<PolicySchedulePipelineConnectionCgBuilder> selection, Consumer<SchedulePipelinesArgs> options) {
        return $_field("schedulePipelines", new PolicySchedulePipelineConnectionCgBuilder(), selection, new SchedulePipelinesArgs(), options);
    }

    /**
     * Pipelines created by this scheduled policy. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder schedulePipelines(PolicySchedulePipelineConnectionCgBuilder selection, Consumer<SchedulePipelinesArgs> options) {
        return $_field("schedulePipelines", selection, new SchedulePipelinesArgs(), options);
    }

    /**
     * Time window in seconds from the first schedule of the policy. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder scheduleTimeWindowSeconds() {
        return $_field("scheduleTimeWindowSeconds");
    }

    /**
     * Time window in seconds from the first schedule of the policy. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder scheduleTimeWindowSeconds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scheduleTimeWindowSeconds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionSchedulePolicyCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionSchedulePolicyCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionSchedulePolicyCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public PipelineExecutionSchedulePolicyCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upcoming scheduled runs for this policy. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder upcomingSchedules(Consumer<PipelineExecutionProjectScheduleConnectionCgBuilder> selection) {
        return $_field("upcomingSchedules", new PipelineExecutionProjectScheduleConnectionCgBuilder(), selection);
    }

    /**
     * Upcoming scheduled runs for this policy. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder upcomingSchedules(PipelineExecutionProjectScheduleConnectionCgBuilder selection) {
        return $_field("upcomingSchedules", selection);
    }

    /**
     * Upcoming scheduled runs for this policy. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder upcomingSchedules(Consumer<PipelineExecutionProjectScheduleConnectionCgBuilder> selection, Consumer<UpcomingSchedulesArgs> options) {
        return $_field("upcomingSchedules", new PipelineExecutionProjectScheduleConnectionCgBuilder(), selection, new UpcomingSchedulesArgs(), options);
    }

    /**
     * Upcoming scheduled runs for this policy. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PipelineExecutionSchedulePolicyCgBuilder upcomingSchedules(PipelineExecutionProjectScheduleConnectionCgBuilder selection, Consumer<UpcomingSchedulesArgs> options) {
        return $_field("upcomingSchedules", selection, new UpcomingSchedulesArgs(), options);
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public PipelineExecutionSchedulePolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public PipelineExecutionSchedulePolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Warnings associated with the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder warnings() {
        return $_field("warnings");
    }

    /**
     * Warnings associated with the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder warnings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * YAML definition of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder yaml() {
        return $_field("yaml");
    }

    /**
     * YAML definition of the policy.
     */
    public PipelineExecutionSchedulePolicyCgBuilder yaml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yaml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>schedulePipelines</code>. The required ones are always parameters of the method.
     */
    public static class SchedulePipelinesArgs extends CgFieldBuilder<SchedulePipelinesArgs> {

        public SchedulePipelinesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SchedulePipelinesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SchedulePipelinesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SchedulePipelinesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SchedulePipelinesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SchedulePipelinesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SchedulePipelinesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SchedulePipelinesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SchedulePipelinesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>upcomingSchedules</code>. The required ones are always parameters of the method.
     */
    public static class UpcomingSchedulesArgs extends CgFieldBuilder<UpcomingSchedulesArgs> {

        public UpcomingSchedulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UpcomingSchedulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UpcomingSchedulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UpcomingSchedulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UpcomingSchedulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UpcomingSchedulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UpcomingSchedulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UpcomingSchedulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UpcomingSchedulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
