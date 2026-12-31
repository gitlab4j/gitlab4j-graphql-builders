package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A Duo Agent Platform session artifact.
 */
public class DuoWorkflowSessionArtifactCgBuilder extends CgTypeBuilder<DuoWorkflowSessionArtifactCgBuilder> {

    public DuoWorkflowSessionArtifactCgBuilder() {
        super("DuoWorkflowSessionArtifact");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowSessionArtifactCgBuilder $_addAllFields() {
        $_field("auditEventsCount");
        $_field("downloadPath");
        $_field("id");
        $_field("webPath");
        $_field("workflowCreatedAt");
        $_field("workflowDefinition");
        return this;
    }

    /**
     * Type of the external agent that ran the session, for example `claude-code`. Null for sessions run on the GitLab Duo Agent Platform. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowSessionArtifactCgBuilder agentType() {
        return $_field("agentType");
    }

    /**
     * Type of the external agent that ran the session, for example `claude-code`. Null for sessions run on the GitLab Duo Agent Platform. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowSessionArtifactCgBuilder agentType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Audit events recorded for the session. Readable with `read_agent_artifacts` on the parent group or project; does not require access to the underlying workflow.
     */
    public DuoWorkflowSessionArtifactCgBuilder auditEvents(Consumer<AiAuditEventConnectionCgBuilder> selection) {
        return $_field("auditEvents", new AiAuditEventConnectionCgBuilder(), selection);
    }

    /**
     * Audit events recorded for the session. Readable with `read_agent_artifacts` on the parent group or project; does not require access to the underlying workflow.
     */
    public DuoWorkflowSessionArtifactCgBuilder auditEvents(AiAuditEventConnectionCgBuilder selection) {
        return $_field("auditEvents", selection);
    }

    /**
     * Audit events recorded for the session. Readable with `read_agent_artifacts` on the parent group or project; does not require access to the underlying workflow.
     */
    public DuoWorkflowSessionArtifactCgBuilder auditEvents(Consumer<AiAuditEventConnectionCgBuilder> selection, Consumer<AuditEventsArgs> options) {
        return $_field("auditEvents", new AiAuditEventConnectionCgBuilder(), selection, new AuditEventsArgs(), options);
    }

    /**
     * Audit events recorded for the session. Readable with `read_agent_artifacts` on the parent group or project; does not require access to the underlying workflow.
     */
    public DuoWorkflowSessionArtifactCgBuilder auditEvents(AiAuditEventConnectionCgBuilder selection, Consumer<AuditEventsArgs> options) {
        return $_field("auditEvents", selection, new AuditEventsArgs(), options);
    }

    /**
     * Number of audit events recorded for the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder auditEventsCount() {
        return $_field("auditEventsCount");
    }

    /**
     * Number of audit events recorded for the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder auditEventsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("auditEventsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total GitLab Credits consumed by the session. Readable with `read_agent_artifacts` on the parent group or project. Requires ClickHouse to be configured for analytics; ingestion is gated by the `duo_workflow_session_credits_ingestion` feature flag. Null until credit data has been ingested for the session, including sessions that failed before ingestion. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowSessionArtifactCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * Total GitLab Credits consumed by the session. Readable with `read_agent_artifacts` on the parent group or project. Requires ClickHouse to be configured for analytics; ingestion is gated by the `duo_workflow_session_credits_ingestion` feature flag. Null until credit data has been ingested for the session, including sessions that failed before ingestion. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowSessionArtifactCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to download the session artifact as a JSON file.
     */
    public DuoWorkflowSessionArtifactCgBuilder downloadPath() {
        return $_field("downloadPath");
    }

    /**
     * Path to download the session artifact as a JSON file.
     */
    public DuoWorkflowSessionArtifactCgBuilder downloadPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the session, as an `Ai::DuoWorkflows::Workflow`.
     */
    public DuoWorkflowSessionArtifactCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the session, as an `Ai::DuoWorkflows::Workflow`.
     */
    public DuoWorkflowSessionArtifactCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the session belongs to.
     */
    public DuoWorkflowSessionArtifactCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the session belongs to.
     */
    public DuoWorkflowSessionArtifactCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the session belongs to.
     */
    public DuoWorkflowSessionArtifactCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the session belongs to.
     */
    public DuoWorkflowSessionArtifactCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who initiated the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder triggeredBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("triggeredBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who initiated the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder triggeredBy(UserCoreCgBuilder selection) {
        return $_field("triggeredBy", selection);
    }

    /**
     * User who initiated the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder triggeredBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who initiated the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder triggeredBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Path of the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the session was created.
     */
    public DuoWorkflowSessionArtifactCgBuilder workflowCreatedAt() {
        return $_field("workflowCreatedAt");
    }

    /**
     * Timestamp of when the session was created.
     */
    public DuoWorkflowSessionArtifactCgBuilder workflowCreatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowCreatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Workflow definition type of the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder workflowDefinition() {
        return $_field("workflowDefinition");
    }

    /**
     * Workflow definition type of the session.
     */
    public DuoWorkflowSessionArtifactCgBuilder workflowDefinition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowDefinition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>auditEvents</code>. The required ones are always parameters of the method.
     */
    public static class AuditEventsArgs extends CgFieldBuilder<AuditEventsArgs> {

        public AuditEventsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuditEventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuditEventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuditEventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuditEventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuditEventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuditEventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuditEventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuditEventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
