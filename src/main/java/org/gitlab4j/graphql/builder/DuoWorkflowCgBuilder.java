package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab Duo Agent Platform session
 */
public class DuoWorkflowCgBuilder extends CgTypeBuilder<DuoWorkflowCgBuilder> {

    public DuoWorkflowCgBuilder() {
        super("DuoWorkflow");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowCgBuilder $_addAllFields() {
        $_field("agentPrivilegesNames");
        $_field("allExecutorLogsUrls");
        $_field("allowAgentToRequestUser");
        $_field("archived");
        $_field("createdAt");
        $_field("environment");
        $_field("goal");
        $_field("humanStatus");
        $_field("id");
        $_field("incrementalCheckpointsEnabled");
        $_field("lastExecutorLogsUrl");
        $_field("mcpEnabled");
        $_field("name");
        $_field("namespaceId");
        $_field("preApprovedAgentPrivilegesNames");
        $_field("projectId");
        $_field("resourceIid");
        $_field("resourceWebUrl");
        $_field("stalled");
        $_field("status");
        $_field("statusGroup");
        $_field("statusName");
        $_field("summary");
        $_field("title");
        $_field("toolCallApprovals");
        $_field("updatedAt");
        $_field("userId");
        $_field("webUrl");
        $_field("workflowDefinition");
        return this;
    }

    /**
     * Name of the agent used for the workflow. Introduced in GitLab 18.8: Status: Experiment.
     */
    public DuoWorkflowCgBuilder agentName() {
        return $_field("agentName");
    }

    /**
     * Name of the agent used for the workflow. Introduced in GitLab 18.8: Status: Experiment.
     */
    public DuoWorkflowCgBuilder agentName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Privileges granted to the agent during execution.
     */
    public DuoWorkflowCgBuilder agentPrivilegesNames() {
        return $_field("agentPrivilegesNames");
    }

    /**
     * Privileges granted to the agent during execution.
     */
    public DuoWorkflowCgBuilder agentPrivilegesNames(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPrivilegesNames", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI catalog item (flow or agent definition) that the session ran. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder aiCatalogItem(Consumer<AiCatalogItemCgBuilder> selection) {
        return $_field("aiCatalogItem", new AiCatalogItemCgBuilder(), selection);
    }

    /**
     * AI catalog item (flow or agent definition) that the session ran. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder aiCatalogItem(AiCatalogItemCgBuilder selection) {
        return $_field("aiCatalogItem", selection);
    }

    /**
     * AI catalog item (flow or agent definition) that the session ran. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder aiCatalogItem(Consumer<AiCatalogItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiCatalogItem", new AiCatalogItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI catalog item (flow or agent definition) that the session ran. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder aiCatalogItem(AiCatalogItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiCatalogItem", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the AI catalog item version that triggered the workflow. Introduced in GitLab 18.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder aiCatalogItemVersionId() {
        return $_field("aiCatalogItemVersionId");
    }

    /**
     * ID of the AI catalog item version that triggered the workflow. Introduced in GitLab 18.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder aiCatalogItemVersionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiCatalogItemVersionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of all the executor logs for the workflow.
     */
    public DuoWorkflowCgBuilder allExecutorLogsUrls() {
        return $_field("allExecutorLogsUrls");
    }

    /**
     * List of all the executor logs for the workflow.
     */
    public DuoWorkflowCgBuilder allExecutorLogsUrls(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allExecutorLogsUrls", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allow the agent to request user input.
     */
    public DuoWorkflowCgBuilder allowAgentToRequestUser() {
        return $_field("allowAgentToRequestUser");
    }

    /**
     * Allow the agent to request user input.
     */
    public DuoWorkflowCgBuilder allowAgentToRequestUser(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowAgentToRequestUser", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates MCP tools supplied by the client skip the tool call approval gate. Toggled by the `dap_allow_client_injected_mcp_tools` feature flag; returns `false` when it is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DuoWorkflowCgBuilder allowClientInjectedMcpTools() {
        return $_field("allowClientInjectedMcpTools");
    }

    /**
     * Indicates MCP tools supplied by the client skip the tool call approval gate. Toggled by the `dap_allow_client_injected_mcp_tools` feature flag; returns `false` when it is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DuoWorkflowCgBuilder allowClientInjectedMcpTools(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowClientInjectedMcpTools", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Archived due to retention policy.
     */
    public DuoWorkflowCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Archived due to retention policy.
     */
    public DuoWorkflowCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Audit events recorded for the session. Requires `read_agent_artifacts` on the workflow's project or namespace. Returns no events when the `agent_artifacts_page` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoWorkflowCgBuilder auditEvents(Consumer<AiAuditEventConnectionCgBuilder> selection) {
        return $_field("auditEvents", new AiAuditEventConnectionCgBuilder(), selection);
    }

    /**
     * Audit events recorded for the session. Requires `read_agent_artifacts` on the workflow's project or namespace. Returns no events when the `agent_artifacts_page` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoWorkflowCgBuilder auditEvents(AiAuditEventConnectionCgBuilder selection) {
        return $_field("auditEvents", selection);
    }

    /**
     * Audit events recorded for the session. Requires `read_agent_artifacts` on the workflow's project or namespace. Returns no events when the `agent_artifacts_page` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoWorkflowCgBuilder auditEvents(Consumer<AiAuditEventConnectionCgBuilder> selection, Consumer<AuditEventsArgs> options) {
        return $_field("auditEvents", new AiAuditEventConnectionCgBuilder(), selection, new AuditEventsArgs(), options);
    }

    /**
     * Audit events recorded for the session. Requires `read_agent_artifacts` on the workflow's project or namespace. Returns no events when the `agent_artifacts_page` feature flag is disabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoWorkflowCgBuilder auditEvents(AiAuditEventConnectionCgBuilder selection, Consumer<AuditEventsArgs> options) {
        return $_field("auditEvents", selection, new AuditEventsArgs(), options);
    }

    /**
     * Timestamp of when the session was created.
     */
    public DuoWorkflowCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the session was created.
     */
    public DuoWorkflowCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment, like IDE or web.
     */
    public DuoWorkflowCgBuilder environment() {
        return $_field("environment");
    }

    /**
     * Environment, like IDE or web.
     */
    public DuoWorkflowCgBuilder environment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First checkpoint of the session.
     */
    public DuoWorkflowCgBuilder firstCheckpoint(Consumer<DuoWorkflowEventCgBuilder> selection) {
        return $_field("firstCheckpoint", new DuoWorkflowEventCgBuilder(), selection);
    }

    /**
     * First checkpoint of the session.
     */
    public DuoWorkflowCgBuilder firstCheckpoint(DuoWorkflowEventCgBuilder selection) {
        return $_field("firstCheckpoint", selection);
    }

    /**
     * First checkpoint of the session.
     */
    public DuoWorkflowCgBuilder firstCheckpoint(Consumer<DuoWorkflowEventCgBuilder> selection, Consumer<FirstCheckpointArgs> options) {
        return $_field("firstCheckpoint", new DuoWorkflowEventCgBuilder(), selection, new FirstCheckpointArgs(), options);
    }

    /**
     * First checkpoint of the session.
     */
    public DuoWorkflowCgBuilder firstCheckpoint(DuoWorkflowEventCgBuilder selection, Consumer<FirstCheckpointArgs> options) {
        return $_field("firstCheckpoint", selection, new FirstCheckpointArgs(), options);
    }

    /**
     * Identifier of the flow that was executed in the session. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder flowMetadataId() {
        return $_field("flowMetadataId");
    }

    /**
     * Identifier of the flow that was executed in the session. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder flowMetadataId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowMetadataId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Schema version of the flow metadata for the session. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder flowMetadataSchemaVersion() {
        return $_field("flowMetadataSchemaVersion");
    }

    /**
     * Schema version of the flow metadata for the session. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder flowMetadataSchemaVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowMetadataSchemaVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the flow that was executed in the session. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder flowMetadataVersion() {
        return $_field("flowMetadataVersion");
    }

    /**
     * Version of the flow that was executed in the session. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder flowMetadataVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowMetadataVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Goal of the session.
     */
    public DuoWorkflowCgBuilder goal() {
        return $_field("goal");
    }

    /**
     * Goal of the session.
     */
    public DuoWorkflowCgBuilder goal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("goal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable status of the session.
     */
    public DuoWorkflowCgBuilder humanStatus() {
        return $_field("humanStatus");
    }

    /**
     * Human-readable status of the session.
     */
    public DuoWorkflowCgBuilder humanStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the session.
     */
    public DuoWorkflowCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the session.
     */
    public DuoWorkflowCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates incremental checkpoints were enabled for the session at creation.
     */
    public DuoWorkflowCgBuilder incrementalCheckpointsEnabled() {
        return $_field("incrementalCheckpointsEnabled");
    }

    /**
     * Indicates incremental checkpoints were enabled for the session at creation.
     */
    public DuoWorkflowCgBuilder incrementalCheckpointsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("incrementalCheckpointsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Other sessions that link to the session, for example the sessions restarted from it. On each link, `workflow` is the other session and `linkedWorkflow` is the session.
     */
    public DuoWorkflowCgBuilder inverseWorkflowLinks(Consumer<DuoWorkflowWorkflowLinkConnectionCgBuilder> selection) {
        return $_field("inverseWorkflowLinks", new DuoWorkflowWorkflowLinkConnectionCgBuilder(), selection);
    }

    /**
     * Other sessions that link to the session, for example the sessions restarted from it. On each link, `workflow` is the other session and `linkedWorkflow` is the session.
     */
    public DuoWorkflowCgBuilder inverseWorkflowLinks(DuoWorkflowWorkflowLinkConnectionCgBuilder selection) {
        return $_field("inverseWorkflowLinks", selection);
    }

    /**
     * Other sessions that link to the session, for example the sessions restarted from it. On each link, `workflow` is the other session and `linkedWorkflow` is the session.
     */
    public DuoWorkflowCgBuilder inverseWorkflowLinks(Consumer<DuoWorkflowWorkflowLinkConnectionCgBuilder> selection, Consumer<InverseWorkflowLinksArgs> options) {
        return $_field("inverseWorkflowLinks", new DuoWorkflowWorkflowLinkConnectionCgBuilder(), selection, new InverseWorkflowLinksArgs(), options);
    }

    /**
     * Other sessions that link to the session, for example the sessions restarted from it. On each link, `workflow` is the other session and `linkedWorkflow` is the session.
     */
    public DuoWorkflowCgBuilder inverseWorkflowLinks(DuoWorkflowWorkflowLinkConnectionCgBuilder selection, Consumer<InverseWorkflowLinksArgs> options) {
        return $_field("inverseWorkflowLinks", selection, new InverseWorkflowLinksArgs(), options);
    }

    /**
     * URL to the latest executor logs of the workflow.
     */
    public DuoWorkflowCgBuilder lastExecutorLogsUrl() {
        return $_field("lastExecutorLogsUrl");
    }

    /**
     * URL to the latest executor logs of the workflow.
     */
    public DuoWorkflowCgBuilder lastExecutorLogsUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastExecutorLogsUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest checkpoint of the session.
     */
    public DuoWorkflowCgBuilder latestCheckpoint(Consumer<DuoWorkflowEventCgBuilder> selection) {
        return $_field("latestCheckpoint", new DuoWorkflowEventCgBuilder(), selection);
    }

    /**
     * Latest checkpoint of the session.
     */
    public DuoWorkflowCgBuilder latestCheckpoint(DuoWorkflowEventCgBuilder selection) {
        return $_field("latestCheckpoint", selection);
    }

    /**
     * Latest checkpoint of the session.
     */
    public DuoWorkflowCgBuilder latestCheckpoint(Consumer<DuoWorkflowEventCgBuilder> selection, Consumer<LatestCheckpointArgs> options) {
        return $_field("latestCheckpoint", new DuoWorkflowEventCgBuilder(), selection, new LatestCheckpointArgs(), options);
    }

    /**
     * Latest checkpoint of the session.
     */
    public DuoWorkflowCgBuilder latestCheckpoint(DuoWorkflowEventCgBuilder selection, Consumer<LatestCheckpointArgs> options) {
        return $_field("latestCheckpoint", selection, new LatestCheckpointArgs(), options);
    }

    /**
     * Has MCP been enabled for the namespace.
     */
    public DuoWorkflowCgBuilder mcpEnabled() {
        return $_field("mcpEnabled");
    }

    /**
     * Has MCP been enabled for the namespace.
     */
    public DuoWorkflowCgBuilder mcpEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mcpEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated merge request, if any.
     */
    public DuoWorkflowCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Associated merge request, if any.
     */
    public DuoWorkflowCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * Associated merge request, if any.
     */
    public DuoWorkflowCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated merge request, if any.
     */
    public DuoWorkflowCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge requests linked to the session.
     */
    public DuoWorkflowCgBuilder mergeRequestLinks(Consumer<DuoWorkflowMergeRequestLinkConnectionCgBuilder> selection) {
        return $_field("mergeRequestLinks", new DuoWorkflowMergeRequestLinkConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests linked to the session.
     */
    public DuoWorkflowCgBuilder mergeRequestLinks(DuoWorkflowMergeRequestLinkConnectionCgBuilder selection) {
        return $_field("mergeRequestLinks", selection);
    }

    /**
     * Merge requests linked to the session.
     */
    public DuoWorkflowCgBuilder mergeRequestLinks(Consumer<DuoWorkflowMergeRequestLinkConnectionCgBuilder> selection, Consumer<MergeRequestLinksArgs> options) {
        return $_field("mergeRequestLinks", new DuoWorkflowMergeRequestLinkConnectionCgBuilder(), selection, new MergeRequestLinksArgs(), options);
    }

    /**
     * Merge requests linked to the session.
     */
    public DuoWorkflowCgBuilder mergeRequestLinks(DuoWorkflowMergeRequestLinkConnectionCgBuilder selection, Consumer<MergeRequestLinksArgs> options) {
        return $_field("mergeRequestLinks", selection, new MergeRequestLinksArgs(), options);
    }

    /**
     * Provider model identifier used for the session. Introduced in GitLab 19.2: Status: Experiment.
     */
    public DuoWorkflowCgBuilder modelMetadataIdentifier() {
        return $_field("modelMetadataIdentifier");
    }

    /**
     * Provider model identifier used for the session. Introduced in GitLab 19.2: Status: Experiment.
     */
    public DuoWorkflowCgBuilder modelMetadataIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelMetadataIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model used for the session. Introduced in GitLab 19.2: Status: Experiment.
     */
    public DuoWorkflowCgBuilder modelMetadataName() {
        return $_field("modelMetadataName");
    }

    /**
     * Model used for the session. Introduced in GitLab 19.2: Status: Experiment.
     */
    public DuoWorkflowCgBuilder modelMetadataName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelMetadataName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public DuoWorkflowCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public DuoWorkflowCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * namespace that the session is in.
     */
    public DuoWorkflowCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * namespace that the session is in.
     */
    public DuoWorkflowCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * namespace that the session is in.
     */
    public DuoWorkflowCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * namespace that the session is in.
     */
    public DuoWorkflowCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the namespace.
     */
    public DuoWorkflowCgBuilder namespaceId() {
        return $_field("namespaceId");
    }

    /**
     * ID of the namespace.
     */
    public DuoWorkflowCgBuilder namespaceId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Notes linked to the session.
     */
    public DuoWorkflowCgBuilder noteLinks(Consumer<DuoWorkflowNoteLinkConnectionCgBuilder> selection) {
        return $_field("noteLinks", new DuoWorkflowNoteLinkConnectionCgBuilder(), selection);
    }

    /**
     * Notes linked to the session.
     */
    public DuoWorkflowCgBuilder noteLinks(DuoWorkflowNoteLinkConnectionCgBuilder selection) {
        return $_field("noteLinks", selection);
    }

    /**
     * Notes linked to the session.
     */
    public DuoWorkflowCgBuilder noteLinks(Consumer<DuoWorkflowNoteLinkConnectionCgBuilder> selection, Consumer<NoteLinksArgs> options) {
        return $_field("noteLinks", new DuoWorkflowNoteLinkConnectionCgBuilder(), selection, new NoteLinksArgs(), options);
    }

    /**
     * Notes linked to the session.
     */
    public DuoWorkflowCgBuilder noteLinks(DuoWorkflowNoteLinkConnectionCgBuilder selection, Consumer<NoteLinksArgs> options) {
        return $_field("noteLinks", selection, new NoteLinksArgs(), options);
    }

    /**
     * Pipelines linked to the session.
     */
    public DuoWorkflowCgBuilder pipelineLinks(Consumer<DuoWorkflowPipelineLinkConnectionCgBuilder> selection) {
        return $_field("pipelineLinks", new DuoWorkflowPipelineLinkConnectionCgBuilder(), selection);
    }

    /**
     * Pipelines linked to the session.
     */
    public DuoWorkflowCgBuilder pipelineLinks(DuoWorkflowPipelineLinkConnectionCgBuilder selection) {
        return $_field("pipelineLinks", selection);
    }

    /**
     * Pipelines linked to the session.
     */
    public DuoWorkflowCgBuilder pipelineLinks(Consumer<DuoWorkflowPipelineLinkConnectionCgBuilder> selection, Consumer<PipelineLinksArgs> options) {
        return $_field("pipelineLinks", new DuoWorkflowPipelineLinkConnectionCgBuilder(), selection, new PipelineLinksArgs(), options);
    }

    /**
     * Pipelines linked to the session.
     */
    public DuoWorkflowCgBuilder pipelineLinks(DuoWorkflowPipelineLinkConnectionCgBuilder selection, Consumer<PipelineLinksArgs> options) {
        return $_field("pipelineLinks", selection, new PipelineLinksArgs(), options);
    }

    /**
     * Privileges pre-approved for the agent during execution.
     */
    public DuoWorkflowCgBuilder preApprovedAgentPrivilegesNames() {
        return $_field("preApprovedAgentPrivilegesNames");
    }

    /**
     * Privileges pre-approved for the agent during execution.
     */
    public DuoWorkflowCgBuilder preApprovedAgentPrivilegesNames(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preApprovedAgentPrivilegesNames", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that the session is in.
     */
    public DuoWorkflowCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project that the session is in.
     */
    public DuoWorkflowCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project that the session is in.
     */
    public DuoWorkflowCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that the session is in.
     */
    public DuoWorkflowCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project.
     */
    public DuoWorkflowCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the project.
     */
    public DuoWorkflowCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IID of the associated resource (issue or merge request).
     */
    public DuoWorkflowCgBuilder resourceIid() {
        return $_field("resourceIid");
    }

    /**
     * IID of the associated resource (issue or merge request).
     */
    public DuoWorkflowCgBuilder resourceIid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resourceIid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the associated resource (issue or merge request).
     */
    public DuoWorkflowCgBuilder resourceWebUrl() {
        return $_field("resourceWebUrl");
    }

    /**
     * Web URL of the associated resource (issue or merge request).
     */
    public DuoWorkflowCgBuilder resourceWebUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resourceWebUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL or deep link to the location where the session was triggered from. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder sourceLink() {
        return $_field("sourceLink");
    }

    /**
     * URL or deep link to the location where the session was triggered from. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder sourceLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of source that initiated the session. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder sourceType() {
        return $_field("sourceType");
    }

    /**
     * Type of source that initiated the session. Introduced in GitLab 19.4: Status: Experiment.
     */
    public DuoWorkflowCgBuilder sourceType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Workflow got created but has no checkpoints.
     */
    public DuoWorkflowCgBuilder stalled() {
        return $_field("stalled");
    }

    /**
     * Workflow got created but has no checkpoints.
     */
    public DuoWorkflowCgBuilder stalled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stalled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the session.
     */
    public DuoWorkflowCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the session.
     */
    public DuoWorkflowCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status group of the flow session.
     */
    public DuoWorkflowCgBuilder statusGroup() {
        return $_field("statusGroup");
    }

    /**
     * Status group of the flow session.
     */
    public DuoWorkflowCgBuilder statusGroup(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusGroup", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status name of the session.
     */
    public DuoWorkflowCgBuilder statusName() {
        return $_field("statusName");
    }

    /**
     * Status name of the session.
     */
    public DuoWorkflowCgBuilder statusName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of the session.
     */
    public DuoWorkflowCgBuilder summary() {
        return $_field("summary");
    }

    /**
     * Summary of the session.
     */
    public DuoWorkflowCgBuilder summary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the session.
     */
    public DuoWorkflowCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the session.
     */
    public DuoWorkflowCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval match details for the specified tool call. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder toolCallApprovalMatch(Consumer<DuoWorkflowToolCallApprovalMatchCgBuilder> selection) {
        return $_field("toolCallApprovalMatch", new DuoWorkflowToolCallApprovalMatchCgBuilder(), selection);
    }

    /**
     * Approval match details for the specified tool call. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder toolCallApprovalMatch(DuoWorkflowToolCallApprovalMatchCgBuilder selection) {
        return $_field("toolCallApprovalMatch", selection);
    }

    /**
     * Approval match details for the specified tool call. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder toolCallApprovalMatch(Consumer<DuoWorkflowToolCallApprovalMatchCgBuilder> selection, Consumer<ToolCallApprovalMatchArgs> options) {
        return $_field("toolCallApprovalMatch", new DuoWorkflowToolCallApprovalMatchCgBuilder(), selection, new ToolCallApprovalMatchArgs(), options);
    }

    /**
     * Approval match details for the specified tool call. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder toolCallApprovalMatch(DuoWorkflowToolCallApprovalMatchCgBuilder selection, Consumer<ToolCallApprovalMatchArgs> options) {
        return $_field("toolCallApprovalMatch", selection, new ToolCallApprovalMatchArgs(), options);
    }

    /**
     * Tools approval per session policy.
     */
    public DuoWorkflowCgBuilder toolCallApprovals() {
        return $_field("toolCallApprovals");
    }

    /**
     * Tools approval per session policy.
     */
    public DuoWorkflowCgBuilder toolCallApprovals(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolCallApprovals", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the specified tool call is approved for the session.
     */
    public DuoWorkflowCgBuilder toolCallApproved() {
        return $_field("toolCallApproved");
    }

    /**
     * Whether the specified tool call is approved for the session.
     */
    public DuoWorkflowCgBuilder toolCallApproved(Consumer<ToolCallApprovedArgs> options) {
        return $_field("toolCallApproved", new ToolCallApprovedArgs(), options);
    }

    /**
     * Timestamp of when the session was last updated.
     */
    public DuoWorkflowCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the session was last updated.
     */
    public DuoWorkflowCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the session.
     */
    public DuoWorkflowCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the session.
     */
    public DuoWorkflowCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who created the session.
     */
    public DuoWorkflowCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the session.
     */
    public DuoWorkflowCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the user.
     */
    public DuoWorkflowCgBuilder userId() {
        return $_field("userId");
    }

    /**
     * ID of the user.
     */
    public DuoWorkflowCgBuilder userId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions of the current user for the workflow.
     */
    public DuoWorkflowCgBuilder userPermissions(Consumer<DuoWorkflowPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new DuoWorkflowPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions of the current user for the workflow.
     */
    public DuoWorkflowCgBuilder userPermissions(DuoWorkflowPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions of the current user for the workflow.
     */
    public DuoWorkflowCgBuilder userPermissions(Consumer<DuoWorkflowPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new DuoWorkflowPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions of the current user for the workflow.
     */
    public DuoWorkflowCgBuilder userPermissions(DuoWorkflowPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether web search is enabled for the session. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder webSearchEnabled() {
        return $_field("webSearchEnabled");
    }

    /**
     * Whether web search is enabled for the session. Introduced in GitLab 19.3: Status: Experiment.
     */
    public DuoWorkflowCgBuilder webSearchEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webSearchEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the session.
     */
    public DuoWorkflowCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the session.
     */
    public DuoWorkflowCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated work item (issue or epic), if any.
     */
    public DuoWorkflowCgBuilder workItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Associated work item (issue or epic), if any.
     */
    public DuoWorkflowCgBuilder workItem(WorkItemCgBuilder selection) {
        return $_field("workItem", selection);
    }

    /**
     * Associated work item (issue or epic), if any.
     */
    public DuoWorkflowCgBuilder workItem(Consumer<WorkItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", new WorkItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated work item (issue or epic), if any.
     */
    public DuoWorkflowCgBuilder workItem(WorkItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work items linked to the session.
     */
    public DuoWorkflowCgBuilder workItemLinks(Consumer<DuoWorkflowWorkItemLinkConnectionCgBuilder> selection) {
        return $_field("workItemLinks", new DuoWorkflowWorkItemLinkConnectionCgBuilder(), selection);
    }

    /**
     * Work items linked to the session.
     */
    public DuoWorkflowCgBuilder workItemLinks(DuoWorkflowWorkItemLinkConnectionCgBuilder selection) {
        return $_field("workItemLinks", selection);
    }

    /**
     * Work items linked to the session.
     */
    public DuoWorkflowCgBuilder workItemLinks(Consumer<DuoWorkflowWorkItemLinkConnectionCgBuilder> selection, Consumer<WorkItemLinksArgs> options) {
        return $_field("workItemLinks", new DuoWorkflowWorkItemLinkConnectionCgBuilder(), selection, new WorkItemLinksArgs(), options);
    }

    /**
     * Work items linked to the session.
     */
    public DuoWorkflowCgBuilder workItemLinks(DuoWorkflowWorkItemLinkConnectionCgBuilder selection, Consumer<WorkItemLinksArgs> options) {
        return $_field("workItemLinks", selection, new WorkItemLinksArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform flow type based on its capabilities.
     */
    public DuoWorkflowCgBuilder workflowDefinition() {
        return $_field("workflowDefinition");
    }

    /**
     * GitLab Duo Agent Platform flow type based on its capabilities.
     */
    public DuoWorkflowCgBuilder workflowDefinition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowDefinition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Other sessions linked to the session, for example the session it was restarted from.
     */
    public DuoWorkflowCgBuilder workflowLinks(Consumer<DuoWorkflowWorkflowLinkConnectionCgBuilder> selection) {
        return $_field("workflowLinks", new DuoWorkflowWorkflowLinkConnectionCgBuilder(), selection);
    }

    /**
     * Other sessions linked to the session, for example the session it was restarted from.
     */
    public DuoWorkflowCgBuilder workflowLinks(DuoWorkflowWorkflowLinkConnectionCgBuilder selection) {
        return $_field("workflowLinks", selection);
    }

    /**
     * Other sessions linked to the session, for example the session it was restarted from.
     */
    public DuoWorkflowCgBuilder workflowLinks(Consumer<DuoWorkflowWorkflowLinkConnectionCgBuilder> selection, Consumer<WorkflowLinksArgs> options) {
        return $_field("workflowLinks", new DuoWorkflowWorkflowLinkConnectionCgBuilder(), selection, new WorkflowLinksArgs(), options);
    }

    /**
     * Other sessions linked to the session, for example the session it was restarted from.
     */
    public DuoWorkflowCgBuilder workflowLinks(DuoWorkflowWorkflowLinkConnectionCgBuilder selection, Consumer<WorkflowLinksArgs> options) {
        return $_field("workflowLinks", selection, new WorkflowLinksArgs(), options);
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

    /**
     * Arguments of <code>firstCheckpoint</code>. The required ones are always parameters of the method.
     */
    public static class FirstCheckpointArgs extends CgFieldBuilder<FirstCheckpointArgs> {

        public FirstCheckpointArgs $_addAllArgs() {
            $_arg("checkpointNs");
            return this;
        }

        /**
         * LangGraph checkpoint namespace to scope the lookup to. Omit (or pass an empty string) for the session's own top-level checkpoint lineage; used internally to resolve one nested subgraph invocation, e.g. a delegated subagent. Introduced in GitLab 19.3: Status: Experiment.
         */
        public FirstCheckpointArgs checkpointNs() {
            return $_arg("checkpointNs");
        }

        /**
         * LangGraph checkpoint namespace to scope the lookup to. Omit (or pass an empty string) for the session's own top-level checkpoint lineage; used internally to resolve one nested subgraph invocation, e.g. a delegated subagent. Introduced in GitLab 19.3: Status: Experiment.
         */
        public FirstCheckpointArgs checkpointNs(Consumer<CgArgBuilder> options) {
            return $_arg("checkpointNs", options);
        }
    }

    /**
     * Arguments of <code>inverseWorkflowLinks</code>. The required ones are always parameters of the method.
     */
    public static class InverseWorkflowLinksArgs extends CgFieldBuilder<InverseWorkflowLinksArgs> {

        public InverseWorkflowLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public InverseWorkflowLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public InverseWorkflowLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InverseWorkflowLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InverseWorkflowLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InverseWorkflowLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InverseWorkflowLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InverseWorkflowLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InverseWorkflowLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InverseWorkflowLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InverseWorkflowLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>latestCheckpoint</code>. The required ones are always parameters of the method.
     */
    public static class LatestCheckpointArgs extends CgFieldBuilder<LatestCheckpointArgs> {

        public LatestCheckpointArgs $_addAllArgs() {
            $_arg("checkpointNs");
            return this;
        }

        /**
         * LangGraph checkpoint namespace to scope the lookup to. Omit (or pass an empty string) for the session's own top-level checkpoint lineage; used internally to resolve one nested subgraph invocation, e.g. a delegated subagent. Introduced in GitLab 19.3: Status: Experiment.
         */
        public LatestCheckpointArgs checkpointNs() {
            return $_arg("checkpointNs");
        }

        /**
         * LangGraph checkpoint namespace to scope the lookup to. Omit (or pass an empty string) for the session's own top-level checkpoint lineage; used internally to resolve one nested subgraph invocation, e.g. a delegated subagent. Introduced in GitLab 19.3: Status: Experiment.
         */
        public LatestCheckpointArgs checkpointNs(Consumer<CgArgBuilder> options) {
            return $_arg("checkpointNs", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestLinks</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestLinksArgs extends CgFieldBuilder<MergeRequestLinksArgs> {

        public MergeRequestLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public MergeRequestLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public MergeRequestLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>noteLinks</code>. The required ones are always parameters of the method.
     */
    public static class NoteLinksArgs extends CgFieldBuilder<NoteLinksArgs> {

        public NoteLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public NoteLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public NoteLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NoteLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NoteLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NoteLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NoteLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NoteLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NoteLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NoteLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NoteLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipelineLinks</code>. The required ones are always parameters of the method.
     */
    public static class PipelineLinksArgs extends CgFieldBuilder<PipelineLinksArgs> {

        public PipelineLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public PipelineLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public PipelineLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>toolCallApprovalMatch</code>. The required ones are always parameters of the method.
     */
    public static class ToolCallApprovalMatchArgs extends CgFieldBuilder<ToolCallApprovalMatchArgs> {

        public ToolCallApprovalMatchArgs $_addAllArgs() {
            $_arg("toolCallArgs");
            $_arg("toolName");
            return this;
        }

        /**
         * JSON-serialized arguments for the tool call.
         */
        public ToolCallApprovalMatchArgs toolCallArgs() {
            return $_arg("toolCallArgs");
        }

        /**
         * JSON-serialized arguments for the tool call.
         */
        public ToolCallApprovalMatchArgs toolCallArgs(Consumer<CgArgBuilder> options) {
            return $_arg("toolCallArgs", options);
        }

        /**
         * Name of the tool to check.
         */
        public ToolCallApprovalMatchArgs toolName() {
            return $_arg("toolName");
        }

        /**
         * Name of the tool to check.
         */
        public ToolCallApprovalMatchArgs toolName(Consumer<CgArgBuilder> options) {
            return $_arg("toolName", options);
        }
    }

    /**
     * Arguments of <code>toolCallApproved</code>. The required ones are always parameters of the method.
     */
    public static class ToolCallApprovedArgs extends CgFieldBuilder<ToolCallApprovedArgs> {

        public ToolCallApprovedArgs $_addAllArgs() {
            $_arg("toolCallArgs");
            $_arg("toolName");
            return this;
        }

        /**
         * JSON-serialized arguments for the tool call.
         */
        public ToolCallApprovedArgs toolCallArgs() {
            return $_arg("toolCallArgs");
        }

        /**
         * JSON-serialized arguments for the tool call.
         */
        public ToolCallApprovedArgs toolCallArgs(Consumer<CgArgBuilder> options) {
            return $_arg("toolCallArgs", options);
        }

        /**
         * Name of the tool to check.
         */
        public ToolCallApprovedArgs toolName() {
            return $_arg("toolName");
        }

        /**
         * Name of the tool to check.
         */
        public ToolCallApprovedArgs toolName(Consumer<CgArgBuilder> options) {
            return $_arg("toolName", options);
        }
    }

    /**
     * Arguments of <code>workItemLinks</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemLinksArgs extends CgFieldBuilder<WorkItemLinksArgs> {

        public WorkItemLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public WorkItemLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public WorkItemLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>workflowLinks</code>. The required ones are always parameters of the method.
     */
    public static class WorkflowLinksArgs extends CgFieldBuilder<WorkflowLinksArgs> {

        public WorkflowLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public WorkflowLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public WorkflowLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkflowLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkflowLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkflowLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkflowLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkflowLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkflowLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkflowLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkflowLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
