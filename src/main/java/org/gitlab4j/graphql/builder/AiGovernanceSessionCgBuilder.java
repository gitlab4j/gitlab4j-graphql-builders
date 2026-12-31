package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI session recorded for AI governance, from GitLab Duo or an external agent.
 */
public class AiGovernanceSessionCgBuilder extends CgTypeBuilder<AiGovernanceSessionCgBuilder> {

    public AiGovernanceSessionCgBuilder() {
        super("AiGovernanceSession");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceSessionCgBuilder $_addAllFields() {
        $_field("agentType");
        $_field("auditEventsCount");
        $_field("downloadPath");
        $_field("flowType");
        $_field("id");
        $_field("sessionId");
        $_field("sessionStartedAt");
        $_field("source");
        $_field("webPath");
        return this;
    }

    /**
     * Type of the agent that ran the session, for example `claude-code`. Values differ between sources.
     */
    public AiGovernanceSessionCgBuilder agentType() {
        return $_field("agentType");
    }

    /**
     * Type of the agent that ran the session, for example `claude-code`. Values differ between sources.
     */
    public AiGovernanceSessionCgBuilder agentType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Audit events recorded for the session. Returns no events for GitLab Duo sessions delivered through a private messaging integration. This field can only be resolved for one session in any single request.
     */
    public AiGovernanceSessionCgBuilder auditEvents(Consumer<AiAuditEventConnectionCgBuilder> selection) {
        return $_field("auditEvents", new AiAuditEventConnectionCgBuilder(), selection);
    }

    /**
     * Audit events recorded for the session. Returns no events for GitLab Duo sessions delivered through a private messaging integration. This field can only be resolved for one session in any single request.
     */
    public AiGovernanceSessionCgBuilder auditEvents(AiAuditEventConnectionCgBuilder selection) {
        return $_field("auditEvents", selection);
    }

    /**
     * Audit events recorded for the session. Returns no events for GitLab Duo sessions delivered through a private messaging integration. This field can only be resolved for one session in any single request.
     */
    public AiGovernanceSessionCgBuilder auditEvents(Consumer<AiAuditEventConnectionCgBuilder> selection, Consumer<AuditEventsArgs> options) {
        return $_field("auditEvents", new AiAuditEventConnectionCgBuilder(), selection, new AuditEventsArgs(), options);
    }

    /**
     * Audit events recorded for the session. Returns no events for GitLab Duo sessions delivered through a private messaging integration. This field can only be resolved for one session in any single request.
     */
    public AiGovernanceSessionCgBuilder auditEvents(AiAuditEventConnectionCgBuilder selection, Consumer<AuditEventsArgs> options) {
        return $_field("auditEvents", selection, new AuditEventsArgs(), options);
    }

    /**
     * Number of audit events recorded for the session.
     */
    public AiGovernanceSessionCgBuilder auditEventsCount() {
        return $_field("auditEventsCount");
    }

    /**
     * Number of audit events recorded for the session.
     */
    public AiGovernanceSessionCgBuilder auditEventsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("auditEventsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to download the session artifact as a JSON file. Null for sessions from sources other than GitLab Duo.
     */
    public AiGovernanceSessionCgBuilder downloadPath() {
        return $_field("downloadPath");
    }

    /**
     * Path to download the session artifact as a JSON file. Null for sessions from sources other than GitLab Duo.
     */
    public AiGovernanceSessionCgBuilder downloadPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow type of the session, for example `chat`. Values differ between sources.
     */
    public AiGovernanceSessionCgBuilder flowType() {
        return $_field("flowType");
    }

    /**
     * Flow type of the session, for example `chat`. Values differ between sources.
     */
    public AiGovernanceSessionCgBuilder flowType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the session.
     */
    public AiGovernanceSessionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the session.
     */
    public AiGovernanceSessionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the session belongs to. Null for namespace-scoped sessions, or when the current user cannot read the project.
     */
    public AiGovernanceSessionCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the session belongs to. Null for namespace-scoped sessions, or when the current user cannot read the project.
     */
    public AiGovernanceSessionCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the session belongs to. Null for namespace-scoped sessions, or when the current user cannot read the project.
     */
    public AiGovernanceSessionCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the session belongs to. Null for namespace-scoped sessions, or when the current user cannot read the project.
     */
    public AiGovernanceSessionCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the session in its source. For GitLab Duo sessions, the Duo workflow ID. For other sources, the session ID from the external agent.
     */
    public AiGovernanceSessionCgBuilder sessionId() {
        return $_field("sessionId");
    }

    /**
     * ID of the session in its source. For GitLab Duo sessions, the Duo workflow ID. For other sources, the session ID from the external agent.
     */
    public AiGovernanceSessionCgBuilder sessionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the session started.
     */
    public AiGovernanceSessionCgBuilder sessionStartedAt() {
        return $_field("sessionStartedAt");
    }

    /**
     * Timestamp of when the session started.
     */
    public AiGovernanceSessionCgBuilder sessionStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source that recorded the session.
     */
    public AiGovernanceSessionCgBuilder source() {
        return $_field("source");
    }

    /**
     * Source that recorded the session.
     */
    public AiGovernanceSessionCgBuilder source(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who initiated the session.
     */
    public AiGovernanceSessionCgBuilder triggeredBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("triggeredBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who initiated the session.
     */
    public AiGovernanceSessionCgBuilder triggeredBy(UserCoreCgBuilder selection) {
        return $_field("triggeredBy", selection);
    }

    /**
     * User who initiated the session.
     */
    public AiGovernanceSessionCgBuilder triggeredBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who initiated the session.
     */
    public AiGovernanceSessionCgBuilder triggeredBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the session page. Null for sessions from sources other than GitLab Duo, and for GitLab Duo sessions without a project.
     */
    public AiGovernanceSessionCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Path of the session page. Null for sessions from sources other than GitLab Duo, and for GitLab Duo sessions without a project.
     */
    public AiGovernanceSessionCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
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
