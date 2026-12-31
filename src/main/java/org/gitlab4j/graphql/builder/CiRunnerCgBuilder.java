package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiRunnerCgBuilder extends CgTypeBuilder<CiRunnerCgBuilder> {

    public CiRunnerCgBuilder() {
        super("CiRunner");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerCgBuilder $_addAllFields() {
        $_field("accessLevel");
        $_field("adminUrl");
        $_field("contactedAt");
        $_field("createdAt");
        $_field("creationState");
        $_field("description");
        $_field("editAdminUrl");
        $_field("id");
        $_field("jobCount");
        $_field("jobExecutionStatus");
        $_field("locked");
        $_field("maintenanceNote");
        $_field("maintenanceNoteHtml");
        $_field("maximumTimeout");
        $_field("paused");
        $_field("privateProjectsMinutesCostFactor");
        $_field("projectCount");
        $_field("publicProjectsMinutesCostFactor");
        $_field("registerAdminUrl");
        $_field("runUntagged");
        $_field("runnerType");
        $_field("shortSha");
        $_field("status");
        $_field("tagList");
        $_field("tokenExpiresAt");
        $_field("upgradeStatus");
        return this;
    }

    /**
     * Access level of the runner.
     */
    public CiRunnerCgBuilder accessLevel() {
        return $_field("accessLevel");
    }

    /**
     * Access level of the runner.
     */
    public CiRunnerCgBuilder accessLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the runner is allowed to receive jobs. Deprecated in GitLab 14.8: Use `paused`. This field is the inverse of `paused` and has no relationship to the runner's job execution status. For more details, see `jobExecutionStatus`.
     *
     * @deprecated Use `paused`. This field is the inverse of `paused` and has no relationship to the runner's job execution status. For more details, see `jobExecutionStatus`. Deprecated in GitLab 14.8.
     */
    @Deprecated
    public CiRunnerCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates the runner is allowed to receive jobs. Deprecated in GitLab 14.8: Use `paused`. This field is the inverse of `paused` and has no relationship to the runner's job execution status. For more details, see `jobExecutionStatus`.
     *
     * @deprecated Use `paused`. This field is the inverse of `paused` and has no relationship to the runner's job execution status. For more details, see `jobExecutionStatus`. Deprecated in GitLab 14.8.
     */
    @Deprecated
    public CiRunnerCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Admin URL of the runner. Only available for administrators.
     */
    public CiRunnerCgBuilder adminUrl() {
        return $_field("adminUrl");
    }

    /**
     * Admin URL of the runner. Only available for administrators.
     */
    public CiRunnerCgBuilder adminUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of last contact from the runner.
     */
    public CiRunnerCgBuilder contactedAt() {
        return $_field("contactedAt");
    }

    /**
     * Timestamp of last contact from the runner.
     */
    public CiRunnerCgBuilder contactedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contactedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of creation of the runner.
     */
    public CiRunnerCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of creation of the runner.
     */
    public CiRunnerCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the runner.
     */
    public CiRunnerCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the runner.
     */
    public CiRunnerCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that created the runner.
     */
    public CiRunnerCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the runner.
     */
    public CiRunnerCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of runner registration. Introduced in GitLab 17.0: Status: Experiment.
     */
    public CiRunnerCgBuilder creationMethod() {
        return $_field("creationMethod");
    }

    /**
     * Type of runner registration. Introduced in GitLab 17.0: Status: Experiment.
     */
    public CiRunnerCgBuilder creationMethod(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creationMethod", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner creation state. Used to determine if a runner has been registered and has contacted the GitLab instance.
     */
    public CiRunnerCgBuilder creationState() {
        return $_field("creationState");
    }

    /**
     * Runner creation state. Used to determine if a runner has been registered and has contacted the GitLab instance.
     */
    public CiRunnerCgBuilder creationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the runner.
     */
    public CiRunnerCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the runner.
     */
    public CiRunnerCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Admin form URL of the runner. Only available for administrators.
     */
    public CiRunnerCgBuilder editAdminUrl() {
        return $_field("editAdminUrl");
    }

    /**
     * Admin form URL of the runner. Only available for administrators.
     */
    public CiRunnerCgBuilder editAdminUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editAdminUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ephemeral authentication token used for runner manager registration. Only available for the creator of the runner for a limited time during registration. Introduced in GitLab 15.9: Status: Experiment.
     */
    public CiRunnerCgBuilder ephemeralAuthenticationToken() {
        return $_field("ephemeralAuthenticationToken");
    }

    /**
     * Ephemeral authentication token used for runner manager registration. Only available for the creator of the runner for a limited time during registration. Introduced in GitLab 15.9: Status: Experiment.
     */
    public CiRunnerCgBuilder ephemeralAuthenticationToken(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ephemeralAuthenticationToken", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the registration page of the runner manager. Only available for the creator of the runner for a limited time during registration. Introduced in GitLab 15.11: Status: Experiment.
     */
    public CiRunnerCgBuilder ephemeralRegisterUrl() {
        return $_field("ephemeralRegisterUrl");
    }

    /**
     * URL of the registration page of the runner manager. Only available for the creator of the runner for a limited time during registration. Introduced in GitLab 15.11: Status: Experiment.
     */
    public CiRunnerCgBuilder ephemeralRegisterUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ephemeralRegisterUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Groups the runner is associated with. For group runners only.
     */
    public CiRunnerCgBuilder groups(Consumer<GroupInterfaceConnectionCgBuilder> selection) {
        return $_field("groups", new GroupInterfaceConnectionCgBuilder(), selection);
    }

    /**
     * Groups the runner is associated with. For group runners only.
     */
    public CiRunnerCgBuilder groups(GroupInterfaceConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Groups the runner is associated with. For group runners only.
     */
    public CiRunnerCgBuilder groups(Consumer<GroupInterfaceConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new GroupInterfaceConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * Groups the runner is associated with. For group runners only.
     */
    public CiRunnerCgBuilder groups(GroupInterfaceConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * ID of the runner.
     */
    public CiRunnerCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the runner.
     */
    public CiRunnerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of jobs processed by the runner (limited to 1000, plus one to indicate that more items exist).<br>
     * `jobCount` is an optimized version of `jobs { count }`, and can be requested for multiple runners on the same request. The count only includes jobs on recent CI build partitions.
     */
    public CiRunnerCgBuilder jobCount() {
        return $_field("jobCount");
    }

    /**
     * Number of jobs processed by the runner (limited to 1000, plus one to indicate that more items exist).<br>
     * `jobCount` is an optimized version of `jobs { count }`, and can be requested for multiple runners on the same request. The count only includes jobs on recent CI build partitions.
     */
    public CiRunnerCgBuilder jobCount(Consumer<JobCountArgs> options) {
        return $_field("jobCount", new JobCountArgs(), options);
    }

    /**
     * Job execution status of the runner.
     */
    public CiRunnerCgBuilder jobExecutionStatus() {
        return $_field("jobExecutionStatus");
    }

    /**
     * Job execution status of the runner.
     */
    public CiRunnerCgBuilder jobExecutionStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobExecutionStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs assigned to the runner. This field can only be resolved for one runner in any single request.
     */
    public CiRunnerCgBuilder jobs(Consumer<CiJobInterfaceConnectionCgBuilder> selection) {
        return $_field("jobs", new CiJobInterfaceConnectionCgBuilder(), selection);
    }

    /**
     * Jobs assigned to the runner. This field can only be resolved for one runner in any single request.
     */
    public CiRunnerCgBuilder jobs(CiJobInterfaceConnectionCgBuilder selection) {
        return $_field("jobs", selection);
    }

    /**
     * Jobs assigned to the runner. This field can only be resolved for one runner in any single request.
     */
    public CiRunnerCgBuilder jobs(Consumer<CiJobInterfaceConnectionCgBuilder> selection, Consumer<JobsArgs> options) {
        return $_field("jobs", new CiJobInterfaceConnectionCgBuilder(), selection, new JobsArgs(), options);
    }

    /**
     * Jobs assigned to the runner. This field can only be resolved for one runner in any single request.
     */
    public CiRunnerCgBuilder jobs(CiJobInterfaceConnectionCgBuilder selection, Consumer<JobsArgs> options) {
        return $_field("jobs", selection, new JobsArgs(), options);
    }

    /**
     * Indicates the runner is locked.
     */
    public CiRunnerCgBuilder locked() {
        return $_field("locked");
    }

    /**
     * Indicates the runner is locked.
     */
    public CiRunnerCgBuilder locked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("locked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner's maintenance notes.
     */
    public CiRunnerCgBuilder maintenanceNote() {
        return $_field("maintenanceNote");
    }

    /**
     * Runner's maintenance notes.
     */
    public CiRunnerCgBuilder maintenanceNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maintenanceNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `maintenance_note`
     */
    public CiRunnerCgBuilder maintenanceNoteHtml() {
        return $_field("maintenanceNoteHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `maintenance_note`
     */
    public CiRunnerCgBuilder maintenanceNoteHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maintenanceNoteHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner managers associated with the runner configuration.
     */
    public CiRunnerCgBuilder managers(Consumer<CiRunnerManagerConnectionCgBuilder> selection) {
        return $_field("managers", new CiRunnerManagerConnectionCgBuilder(), selection);
    }

    /**
     * Runner managers associated with the runner configuration.
     */
    public CiRunnerCgBuilder managers(CiRunnerManagerConnectionCgBuilder selection) {
        return $_field("managers", selection);
    }

    /**
     * Runner managers associated with the runner configuration.
     */
    public CiRunnerCgBuilder managers(Consumer<CiRunnerManagerConnectionCgBuilder> selection, Consumer<ManagersArgs> options) {
        return $_field("managers", new CiRunnerManagerConnectionCgBuilder(), selection, new ManagersArgs(), options);
    }

    /**
     * Runner managers associated with the runner configuration.
     */
    public CiRunnerCgBuilder managers(CiRunnerManagerConnectionCgBuilder selection, Consumer<ManagersArgs> options) {
        return $_field("managers", selection, new ManagersArgs(), options);
    }

    /**
     * Maximum timeout (in seconds) for jobs processed by the runner.
     */
    public CiRunnerCgBuilder maximumTimeout() {
        return $_field("maximumTimeout");
    }

    /**
     * Maximum timeout (in seconds) for jobs processed by the runner.
     */
    public CiRunnerCgBuilder maximumTimeout(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maximumTimeout", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that owns the runner. For project runners only.
     */
    public CiRunnerCgBuilder ownerProject(Consumer<ProjectInterfaceCgBuilder> selection) {
        return $_field("ownerProject", new ProjectInterfaceCgBuilder(), selection);
    }

    /**
     * Project that owns the runner. For project runners only.
     */
    public CiRunnerCgBuilder ownerProject(ProjectInterfaceCgBuilder selection) {
        return $_field("ownerProject", selection);
    }

    /**
     * Project that owns the runner. For project runners only.
     */
    public CiRunnerCgBuilder ownerProject(Consumer<ProjectInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ownerProject", new ProjectInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that owns the runner. For project runners only.
     */
    public CiRunnerCgBuilder ownerProject(ProjectInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ownerProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the runner is paused and not available to run jobs.
     */
    public CiRunnerCgBuilder paused() {
        return $_field("paused");
    }

    /**
     * Indicates the runner is paused and not available to run jobs.
     */
    public CiRunnerCgBuilder paused(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("paused", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Private projects' "compute cost factor" associated with the runner (GitLab.com only).
     */
    public CiRunnerCgBuilder privateProjectsMinutesCostFactor() {
        return $_field("privateProjectsMinutesCostFactor");
    }

    /**
     * Private projects' "compute cost factor" associated with the runner (GitLab.com only).
     */
    public CiRunnerCgBuilder privateProjectsMinutesCostFactor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("privateProjectsMinutesCostFactor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects that the runner is associated with. The count includes projects that might not be visible to the current user.
     */
    public CiRunnerCgBuilder projectCount() {
        return $_field("projectCount");
    }

    /**
     * Number of projects that the runner is associated with. The count includes projects that might not be visible to the current user.
     */
    public CiRunnerCgBuilder projectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find projects the runner is associated with. For project runners only.
     */
    public CiRunnerCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Find projects the runner is associated with. For project runners only.
     */
    public CiRunnerCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Find projects the runner is associated with. For project runners only.
     */
    public CiRunnerCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Find projects the runner is associated with. For project runners only.
     */
    public CiRunnerCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Public projects' "compute cost factor" associated with the runner (GitLab.com only).
     */
    public CiRunnerCgBuilder publicProjectsMinutesCostFactor() {
        return $_field("publicProjectsMinutesCostFactor");
    }

    /**
     * Public projects' "compute cost factor" associated with the runner (GitLab.com only).
     */
    public CiRunnerCgBuilder publicProjectsMinutesCostFactor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publicProjectsMinutesCostFactor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the temporary registration page of the runner. Only available before the runner is registered. Only available for administrators.
     */
    public CiRunnerCgBuilder registerAdminUrl() {
        return $_field("registerAdminUrl");
    }

    /**
     * URL of the temporary registration page of the runner. Only available before the runner is registered. Only available for administrators.
     */
    public CiRunnerCgBuilder registerAdminUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registerAdminUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the runner is able to run untagged jobs.
     */
    public CiRunnerCgBuilder runUntagged() {
        return $_field("runUntagged");
    }

    /**
     * Indicates the runner is able to run untagged jobs.
     */
    public CiRunnerCgBuilder runUntagged(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runUntagged", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the runner.
     */
    public CiRunnerCgBuilder runnerType() {
        return $_field("runnerType");
    }

    /**
     * Type of the runner.
     */
    public CiRunnerCgBuilder runnerType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runnerType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First eight characters of the runner's token used to authenticate new job requests. Used as the runner's unique ID.
     */
    public CiRunnerCgBuilder shortSha() {
        return $_field("shortSha");
    }

    /**
     * First eight characters of the runner's token used to authenticate new job requests. Used as the runner's unique ID.
     */
    public CiRunnerCgBuilder shortSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shortSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the runner.
     */
    public CiRunnerCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the runner.
     */
    public CiRunnerCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags associated with the runner.
     */
    public CiRunnerCgBuilder tagList() {
        return $_field("tagList");
    }

    /**
     * Tags associated with the runner.
     */
    public CiRunnerCgBuilder tagList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner token expiration time.
     */
    public CiRunnerCgBuilder tokenExpiresAt() {
        return $_field("tokenExpiresAt");
    }

    /**
     * Runner token expiration time.
     */
    public CiRunnerCgBuilder tokenExpiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tokenExpiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deadline after which token rotation is rejected. Introduced in GitLab 18.10: Status: Experiment.
     */
    public CiRunnerCgBuilder tokenRotationDeadline() {
        return $_field("tokenRotationDeadline");
    }

    /**
     * Deadline after which token rotation is rejected. Introduced in GitLab 18.10: Status: Experiment.
     */
    public CiRunnerCgBuilder tokenRotationDeadline(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tokenRotationDeadline", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Availability of upgrades for the runner.
     */
    public CiRunnerCgBuilder upgradeStatus() {
        return $_field("upgradeStatus");
    }

    /**
     * Availability of upgrades for the runner.
     */
    public CiRunnerCgBuilder upgradeStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upgradeStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public CiRunnerCgBuilder userPermissions(Consumer<RunnerPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new RunnerPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public CiRunnerCgBuilder userPermissions(RunnerPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public CiRunnerCgBuilder userPermissions(Consumer<RunnerPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new RunnerPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public CiRunnerCgBuilder userPermissions(RunnerPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>groups</code>. The required ones are always parameters of the method.
     */
    public static class GroupsArgs extends CgFieldBuilder<GroupsArgs> {

        public GroupsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>jobCount</code>. The required ones are always parameters of the method.
     */
    public static class JobCountArgs extends CgFieldBuilder<JobCountArgs> {

        public JobCountArgs $_addAllArgs() {
            $_arg("statuses");
            return this;
        }

        /**
         * Filter jobs by status.
         */
        public JobCountArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Filter jobs by status.
         */
        public JobCountArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }
    }

    /**
     * Arguments of <code>jobs</code>. The required ones are always parameters of the method.
     */
    public static class JobsArgs extends CgFieldBuilder<JobsArgs> {

        public JobsArgs $_addAllArgs() {
            $_arg("statuses");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter jobs by status.
         */
        public JobsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Filter jobs by status.
         */
        public JobsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>managers</code>. The required ones are always parameters of the method.
     */
    public static class ManagersArgs extends CgFieldBuilder<ManagersArgs> {

        public ManagersArgs $_addAllArgs() {
            $_arg("systemId");
            $_arg("status");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter runner managers by system ID.
         */
        public ManagersArgs systemId() {
            return $_arg("systemId");
        }

        /**
         * Filter runner managers by system ID.
         */
        public ManagersArgs systemId(Consumer<CgArgBuilder> options) {
            return $_arg("systemId", options);
        }

        /**
         * Filter runner managers by status.
         */
        public ManagersArgs status() {
            return $_arg("status");
        }

        /**
         * Filter runner managers by status.
         */
        public ManagersArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ManagersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ManagersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ManagersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ManagersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ManagersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ManagersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ManagersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ManagersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("membership");
            $_arg("search");
            $_arg("searchNamespaces");
            $_arg("topics");
            $_arg("personal");
            $_arg("sort");
            $_arg("namespacePath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Return only projects that the current user is a member of.
         */
        public ProjectsArgs membership() {
            return $_arg("membership");
        }

        /**
         * Return only projects that the current user is a member of.
         */
        public ProjectsArgs membership(Consumer<CgArgBuilder> options) {
            return $_arg("membership", options);
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public ProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public ProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Include namespace in project search.
         */
        public ProjectsArgs searchNamespaces() {
            return $_arg("searchNamespaces");
        }

        /**
         * Include namespace in project search.
         */
        public ProjectsArgs searchNamespaces(Consumer<CgArgBuilder> options) {
            return $_arg("searchNamespaces", options);
        }

        /**
         * Filter projects by topics.
         */
        public ProjectsArgs topics() {
            return $_arg("topics");
        }

        /**
         * Filter projects by topics.
         */
        public ProjectsArgs topics(Consumer<CgArgBuilder> options) {
            return $_arg("topics", options);
        }

        /**
         * Return only personal projects.
         */
        public ProjectsArgs personal() {
            return $_arg("personal");
        }

        /**
         * Return only personal projects.
         */
        public ProjectsArgs personal(Consumer<CgArgBuilder> options) {
            return $_arg("personal", options);
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Defaults to `id_desc`, or `similarity` if search used.
         */
        public ProjectsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Defaults to `id_desc`, or `similarity` if search used.
         */
        public ProjectsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter projects by their namespace's full path (group or user).
         */
        public ProjectsArgs namespacePath() {
            return $_arg("namespacePath");
        }

        /**
         * Filter projects by their namespace's full path (group or user).
         */
        public ProjectsArgs namespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("namespacePath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
