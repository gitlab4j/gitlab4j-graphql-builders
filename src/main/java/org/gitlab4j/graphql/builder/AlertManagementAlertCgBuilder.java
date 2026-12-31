package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes an alert from the project's Alert Management
 */
public class AlertManagementAlertCgBuilder extends CgTypeBuilder<AlertManagementAlertCgBuilder> {

    public AlertManagementAlertCgBuilder() {
        super("AlertManagementAlert");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementAlertCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("details");
        $_field("detailsUrl");
        $_field("endedAt");
        $_field("eventCount");
        $_field("hosts");
        $_field("id");
        $_field("iid");
        $_field("monitoringTool");
        $_field("name");
        $_field("runbook");
        $_field("service");
        $_field("severity");
        $_field("startedAt");
        $_field("status");
        $_field("title");
        $_field("updatedAt");
        $_field("webUrl");
        return this;
    }

    /**
     * Assignees of the alert.
     */
    public AlertManagementAlertCgBuilder assignees(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("assignees", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Assignees of the alert.
     */
    public AlertManagementAlertCgBuilder assignees(UserCoreConnectionCgBuilder selection) {
        return $_field("assignees", selection);
    }

    /**
     * Assignees of the alert.
     */
    public AlertManagementAlertCgBuilder assignees(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", new UserCoreConnectionCgBuilder(), selection, new AssigneesArgs(), options);
    }

    /**
     * Assignees of the alert.
     */
    public AlertManagementAlertCgBuilder assignees(UserCoreConnectionCgBuilder selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", selection, new AssigneesArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public AlertManagementAlertCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public AlertManagementAlertCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public AlertManagementAlertCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public AlertManagementAlertCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * Timestamp the alert was created.
     */
    public AlertManagementAlertCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the alert was created.
     */
    public AlertManagementAlertCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the alert.
     */
    public AlertManagementAlertCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the alert.
     */
    public AlertManagementAlertCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Alert details.
     */
    public AlertManagementAlertCgBuilder details() {
        return $_field("details");
    }

    /**
     * Alert details.
     */
    public AlertManagementAlertCgBuilder details(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the alert detail page.
     */
    public AlertManagementAlertCgBuilder detailsUrl() {
        return $_field("detailsUrl");
    }

    /**
     * URL of the alert detail page.
     */
    public AlertManagementAlertCgBuilder detailsUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailsUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public AlertManagementAlertCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public AlertManagementAlertCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public AlertManagementAlertCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public AlertManagementAlertCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * Timestamp the alert ended.
     */
    public AlertManagementAlertCgBuilder endedAt() {
        return $_field("endedAt");
    }

    /**
     * Timestamp the alert ended.
     */
    public AlertManagementAlertCgBuilder endedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment for the alert.
     */
    public AlertManagementAlertCgBuilder environment(Consumer<EnvironmentCgBuilder> selection) {
        return $_field("environment", new EnvironmentCgBuilder(), selection);
    }

    /**
     * Environment for the alert.
     */
    public AlertManagementAlertCgBuilder environment(EnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * Environment for the alert.
     */
    public AlertManagementAlertCgBuilder environment(Consumer<EnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new EnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment for the alert.
     */
    public AlertManagementAlertCgBuilder environment(EnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of events of the alert.
     */
    public AlertManagementAlertCgBuilder eventCount() {
        return $_field("eventCount");
    }

    /**
     * Number of events of the alert.
     */
    public AlertManagementAlertCgBuilder eventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of hosts the alert came from.
     */
    public AlertManagementAlertCgBuilder hosts() {
        return $_field("hosts");
    }

    /**
     * List of hosts the alert came from.
     */
    public AlertManagementAlertCgBuilder hosts(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hosts", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the alert.
     */
    public AlertManagementAlertCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the alert.
     */
    public AlertManagementAlertCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the alert.
     */
    public AlertManagementAlertCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the alert.
     */
    public AlertManagementAlertCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue attached to the alert.
     */
    public AlertManagementAlertCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issue attached to the alert.
     */
    public AlertManagementAlertCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issue attached to the alert.
     */
    public AlertManagementAlertCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue attached to the alert.
     */
    public AlertManagementAlertCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the GitLab issue attached to the alert. Deprecated in GitLab 13.10: Use issue field.
     *
     * @deprecated Use issue field. Deprecated in GitLab 13.10.
     */
    @Deprecated
    public AlertManagementAlertCgBuilder issueIid() {
        return $_field("issueIid");
    }

    /**
     * Internal ID of the GitLab issue attached to the alert. Deprecated in GitLab 13.10: Use issue field.
     *
     * @deprecated Use issue field. Deprecated in GitLab 13.10.
     */
    @Deprecated
    public AlertManagementAlertCgBuilder issueIid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issueIid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL for metrics embed for the alert. Deprecated in GitLab 16.0: Returns no data. Underlying feature was removed in 16.0.
     *
     * @deprecated Returns no data. Underlying feature was removed in 16.0. Deprecated in GitLab 16.0.
     */
    @Deprecated
    public AlertManagementAlertCgBuilder metricsDashboardUrl() {
        return $_field("metricsDashboardUrl");
    }

    /**
     * URL for metrics embed for the alert. Deprecated in GitLab 16.0: Returns no data. Underlying feature was removed in 16.0.
     *
     * @deprecated Returns no data. Underlying feature was removed in 16.0. Deprecated in GitLab 16.0.
     */
    @Deprecated
    public AlertManagementAlertCgBuilder metricsDashboardUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metricsDashboardUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Monitoring tool the alert came from.
     */
    public AlertManagementAlertCgBuilder monitoringTool() {
        return $_field("monitoringTool");
    }

    /**
     * Monitoring tool the alert came from.
     */
    public AlertManagementAlertCgBuilder monitoringTool(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monitoringTool", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public AlertManagementAlertCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public AlertManagementAlertCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public AlertManagementAlertCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public AlertManagementAlertCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public AlertManagementAlertCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public AlertManagementAlertCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * Alert condition for Prometheus. Deprecated in GitLab 17.3: Returns no data. Underlying feature was removed in 16.0.
     *
     * @deprecated Returns no data. Underlying feature was removed in 16.0. Deprecated in GitLab 17.3.
     */
    @Deprecated
    public AlertManagementAlertCgBuilder prometheusAlert(Consumer<PrometheusAlertCgBuilder> selection) {
        return $_field("prometheusAlert", new PrometheusAlertCgBuilder(), selection);
    }

    /**
     * Alert condition for Prometheus. Deprecated in GitLab 17.3: Returns no data. Underlying feature was removed in 16.0.
     *
     * @deprecated Returns no data. Underlying feature was removed in 16.0. Deprecated in GitLab 17.3.
     */
    @Deprecated
    public AlertManagementAlertCgBuilder prometheusAlert(PrometheusAlertCgBuilder selection) {
        return $_field("prometheusAlert", selection);
    }

    /**
     * Alert condition for Prometheus. Deprecated in GitLab 17.3: Returns no data. Underlying feature was removed in 16.0.
     *
     * @deprecated Returns no data. Underlying feature was removed in 16.0. Deprecated in GitLab 17.3.
     */
    @Deprecated
    public AlertManagementAlertCgBuilder prometheusAlert(Consumer<PrometheusAlertCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("prometheusAlert", new PrometheusAlertCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Alert condition for Prometheus. Deprecated in GitLab 17.3: Returns no data. Underlying feature was removed in 16.0.
     *
     * @deprecated Returns no data. Underlying feature was removed in 16.0. Deprecated in GitLab 17.3.
     */
    @Deprecated
    public AlertManagementAlertCgBuilder prometheusAlert(PrometheusAlertCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("prometheusAlert", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runbook for the alert as defined in alert details.
     */
    public AlertManagementAlertCgBuilder runbook() {
        return $_field("runbook");
    }

    /**
     * Runbook for the alert as defined in alert details.
     */
    public AlertManagementAlertCgBuilder runbook(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runbook", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service the alert came from.
     */
    public AlertManagementAlertCgBuilder service() {
        return $_field("service");
    }

    /**
     * Service the alert came from.
     */
    public AlertManagementAlertCgBuilder service(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity of the alert.
     */
    public AlertManagementAlertCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity of the alert.
     */
    public AlertManagementAlertCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the alert was raised.
     */
    public AlertManagementAlertCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * Timestamp the alert was raised.
     */
    public AlertManagementAlertCgBuilder startedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the alert.
     */
    public AlertManagementAlertCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the alert.
     */
    public AlertManagementAlertCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the alert.
     */
    public AlertManagementAlertCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the alert.
     */
    public AlertManagementAlertCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * To-do items of the current user for the alert.
     */
    public AlertManagementAlertCgBuilder todos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("todos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items of the current user for the alert.
     */
    public AlertManagementAlertCgBuilder todos(TodoConnectionCgBuilder selection) {
        return $_field("todos", selection);
    }

    /**
     * To-do items of the current user for the alert.
     */
    public AlertManagementAlertCgBuilder todos(Consumer<TodoConnectionCgBuilder> selection, Consumer<TodosArgs> options) {
        return $_field("todos", new TodoConnectionCgBuilder(), selection, new TodosArgs(), options);
    }

    /**
     * To-do items of the current user for the alert.
     */
    public AlertManagementAlertCgBuilder todos(TodoConnectionCgBuilder selection, Consumer<TodosArgs> options) {
        return $_field("todos", selection, new TodosArgs(), options);
    }

    /**
     * Timestamp the alert was last updated.
     */
    public AlertManagementAlertCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the alert was last updated.
     */
    public AlertManagementAlertCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the alert.
     */
    public AlertManagementAlertCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the alert.
     */
    public AlertManagementAlertCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>assignees</code>. The required ones are always parameters of the method.
     */
    public static class AssigneesArgs extends CgFieldBuilder<AssigneesArgs> {

        public AssigneesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssigneesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssigneesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssigneesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssigneesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssigneesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssigneesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssigneesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssigneesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>commenters</code>. The required ones are always parameters of the method.
     */
    public static class CommentersArgs extends CgFieldBuilder<CommentersArgs> {

        public CommentersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>discussions</code>. The required ones are always parameters of the method.
     */
    public static class DiscussionsArgs extends CgFieldBuilder<DiscussionsArgs> {

        public DiscussionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DiscussionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DiscussionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DiscussionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DiscussionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>notes</code>. The required ones are always parameters of the method.
     */
    public static class NotesArgs extends CgFieldBuilder<NotesArgs> {

        public NotesArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public NotesArgs filter() {
            return $_arg("filter");
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public NotesArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>todos</code>. The required ones are always parameters of the method.
     */
    public static class TodosArgs extends CgFieldBuilder<TodosArgs> {

        public TodosArgs $_addAllArgs() {
            $_arg("action");
            $_arg("authorId");
            $_arg("projectId");
            $_arg("groupId");
            $_arg("state");
            $_arg("isSnoozed");
            $_arg("type");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Action to be filtered.
         */
        public TodosArgs action() {
            return $_arg("action");
        }

        /**
         * Action to be filtered.
         */
        public TodosArgs action(Consumer<CgArgBuilder> options) {
            return $_arg("action", options);
        }

        /**
         * ID of an author.
         */
        public TodosArgs authorId() {
            return $_arg("authorId");
        }

        /**
         * ID of an author.
         */
        public TodosArgs authorId(Consumer<CgArgBuilder> options) {
            return $_arg("authorId", options);
        }

        /**
         * ID of a project.
         */
        public TodosArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * ID of a project.
         */
        public TodosArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * ID of a group.
         */
        public TodosArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * ID of a group.
         */
        public TodosArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * State of the todo.
         */
        public TodosArgs state() {
            return $_arg("state");
        }

        /**
         * State of the todo.
         */
        public TodosArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Whether the to-do item is snoozed.
         */
        public TodosArgs isSnoozed() {
            return $_arg("isSnoozed");
        }

        /**
         * Whether the to-do item is snoozed.
         */
        public TodosArgs isSnoozed(Consumer<CgArgBuilder> options) {
            return $_arg("isSnoozed", options);
        }

        /**
         * Type of the todo.
         */
        public TodosArgs type() {
            return $_arg("type");
        }

        /**
         * Type of the todo.
         */
        public TodosArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Sort todos by given criteria.
         */
        public TodosArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort todos by given criteria.
         */
        public TodosArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TodosArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TodosArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TodosArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TodosArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TodosArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TodosArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TodosArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TodosArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
