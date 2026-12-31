package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Pre-aggregated per-user metrics for GitLab Code Suggestions and GitLab Duo Chat. Requires ClickHouse to be enabled. Premium or Ultimate only.
 */
public class AiUserMetricsCgBuilder extends CgTypeBuilder<AiUserMetricsCgBuilder> {

    public AiUserMetricsCgBuilder() {
        super("AiUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiUserMetricsCgBuilder $_addAllFields() {
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Agent Platform metrics for the user.
     */
    public AiUserMetricsCgBuilder agentPlatform(Consumer<agentPlatformUserMetricsCgBuilder> selection) {
        return $_field("agentPlatform", new agentPlatformUserMetricsCgBuilder(), selection);
    }

    /**
     * Agent Platform metrics for the user.
     */
    public AiUserMetricsCgBuilder agentPlatform(agentPlatformUserMetricsCgBuilder selection) {
        return $_field("agentPlatform", selection);
    }

    /**
     * Agent Platform metrics for the user.
     */
    public AiUserMetricsCgBuilder agentPlatform(Consumer<agentPlatformUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlatform", new agentPlatformUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent Platform metrics for the user.
     */
    public AiUserMetricsCgBuilder agentPlatform(agentPlatformUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlatform", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ai Catalog metrics for the user.
     */
    public AiUserMetricsCgBuilder aiCatalog(Consumer<aiCatalogUserMetricsCgBuilder> selection) {
        return $_field("aiCatalog", new aiCatalogUserMetricsCgBuilder(), selection);
    }

    /**
     * Ai Catalog metrics for the user.
     */
    public AiUserMetricsCgBuilder aiCatalog(aiCatalogUserMetricsCgBuilder selection) {
        return $_field("aiCatalog", selection);
    }

    /**
     * Ai Catalog metrics for the user.
     */
    public AiUserMetricsCgBuilder aiCatalog(Consumer<aiCatalogUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiCatalog", new aiCatalogUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ai Catalog metrics for the user.
     */
    public AiUserMetricsCgBuilder aiCatalog(aiCatalogUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiCatalog", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Chat metrics for the user.
     */
    public AiUserMetricsCgBuilder chat(Consumer<chatUserMetricsCgBuilder> selection) {
        return $_field("chat", new chatUserMetricsCgBuilder(), selection);
    }

    /**
     * Chat metrics for the user.
     */
    public AiUserMetricsCgBuilder chat(chatUserMetricsCgBuilder selection) {
        return $_field("chat", selection);
    }

    /**
     * Chat metrics for the user.
     */
    public AiUserMetricsCgBuilder chat(Consumer<chatUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("chat", new chatUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Chat metrics for the user.
     */
    public AiUserMetricsCgBuilder chat(chatUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("chat", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code Review metrics for the user.
     */
    public AiUserMetricsCgBuilder codeReview(Consumer<codeReviewUserMetricsCgBuilder> selection) {
        return $_field("codeReview", new codeReviewUserMetricsCgBuilder(), selection);
    }

    /**
     * Code Review metrics for the user.
     */
    public AiUserMetricsCgBuilder codeReview(codeReviewUserMetricsCgBuilder selection) {
        return $_field("codeReview", selection);
    }

    /**
     * Code Review metrics for the user.
     */
    public AiUserMetricsCgBuilder codeReview(Consumer<codeReviewUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeReview", new codeReviewUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code Review metrics for the user.
     */
    public AiUserMetricsCgBuilder codeReview(codeReviewUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeReview", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code Suggestions metrics for the user.
     */
    public AiUserMetricsCgBuilder codeSuggestions(Consumer<codeSuggestionsUserMetricsCgBuilder> selection) {
        return $_field("codeSuggestions", new codeSuggestionsUserMetricsCgBuilder(), selection);
    }

    /**
     * Code Suggestions metrics for the user.
     */
    public AiUserMetricsCgBuilder codeSuggestions(codeSuggestionsUserMetricsCgBuilder selection) {
        return $_field("codeSuggestions", selection);
    }

    /**
     * Code Suggestions metrics for the user.
     */
    public AiUserMetricsCgBuilder codeSuggestions(Consumer<codeSuggestionsUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestions", new codeSuggestionsUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code Suggestions metrics for the user.
     */
    public AiUserMetricsCgBuilder codeSuggestions(codeSuggestionsUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of code suggestions accepted by the user. Deprecated in GitLab 18.7: Use `codeSuggestions.codeSuggestionAcceptedInIdeEventCount` instead.
     *
     * @deprecated Use `codeSuggestions.codeSuggestionAcceptedInIdeEventCount` instead. Deprecated in GitLab 18.7.
     */
    @Deprecated
    public AiUserMetricsCgBuilder codeSuggestionsAcceptedCount() {
        return $_field("codeSuggestionsAcceptedCount");
    }

    /**
     * Total count of code suggestions accepted by the user. Deprecated in GitLab 18.7: Use `codeSuggestions.codeSuggestionAcceptedInIdeEventCount` instead.
     *
     * @deprecated Use `codeSuggestions.codeSuggestionAcceptedInIdeEventCount` instead. Deprecated in GitLab 18.7.
     */
    @Deprecated
    public AiUserMetricsCgBuilder codeSuggestionsAcceptedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionsAcceptedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user interactions with GitLab Duo Chat. Deprecated in GitLab 18.7: Use `chat.requestDuoChatResponseEventCount` instead.
     *
     * @deprecated Use `chat.requestDuoChatResponseEventCount` instead. Deprecated in GitLab 18.7.
     */
    @Deprecated
    public AiUserMetricsCgBuilder duoChatInteractionsCount() {
        return $_field("duoChatInteractionsCount");
    }

    /**
     * Number of user interactions with GitLab Duo Chat. Deprecated in GitLab 18.7: Use `chat.requestDuoChatResponseEventCount` instead.
     *
     * @deprecated Use `chat.requestDuoChatResponseEventCount` instead. Deprecated in GitLab 18.7.
     */
    @Deprecated
    public AiUserMetricsCgBuilder duoChatInteractionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoChatInteractionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Messaging metrics for the user.
     */
    public AiUserMetricsCgBuilder duoMessaging(Consumer<duoMessagingUserMetricsCgBuilder> selection) {
        return $_field("duoMessaging", new duoMessagingUserMetricsCgBuilder(), selection);
    }

    /**
     * Duo Messaging metrics for the user.
     */
    public AiUserMetricsCgBuilder duoMessaging(duoMessagingUserMetricsCgBuilder selection) {
        return $_field("duoMessaging", selection);
    }

    /**
     * Duo Messaging metrics for the user.
     */
    public AiUserMetricsCgBuilder duoMessaging(Consumer<duoMessagingUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoMessaging", new duoMessagingUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Messaging metrics for the user.
     */
    public AiUserMetricsCgBuilder duoMessaging(duoMessagingUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoMessaging", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Workflow metrics for the user.
     */
    public AiUserMetricsCgBuilder duoWorkflow(Consumer<duoWorkflowUserMetricsCgBuilder> selection) {
        return $_field("duoWorkflow", new duoWorkflowUserMetricsCgBuilder(), selection);
    }

    /**
     * Duo Workflow metrics for the user.
     */
    public AiUserMetricsCgBuilder duoWorkflow(duoWorkflowUserMetricsCgBuilder selection) {
        return $_field("duoWorkflow", selection);
    }

    /**
     * Duo Workflow metrics for the user.
     */
    public AiUserMetricsCgBuilder duoWorkflow(Consumer<duoWorkflowUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflow", new duoWorkflowUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Workflow metrics for the user.
     */
    public AiUserMetricsCgBuilder duoWorkflow(duoWorkflowUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflow", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Explain Code metrics for the user.
     */
    public AiUserMetricsCgBuilder explainCode(Consumer<explainCodeUserMetricsCgBuilder> selection) {
        return $_field("explainCode", new explainCodeUserMetricsCgBuilder(), selection);
    }

    /**
     * Explain Code metrics for the user.
     */
    public AiUserMetricsCgBuilder explainCode(explainCodeUserMetricsCgBuilder selection) {
        return $_field("explainCode", selection);
    }

    /**
     * Explain Code metrics for the user.
     */
    public AiUserMetricsCgBuilder explainCode(Consumer<explainCodeUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("explainCode", new explainCodeUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Explain Code metrics for the user.
     */
    public AiUserMetricsCgBuilder explainCode(explainCodeUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("explainCode", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Explain Vulnerability metrics for the user.
     */
    public AiUserMetricsCgBuilder explainVulnerability(Consumer<explainVulnerabilityUserMetricsCgBuilder> selection) {
        return $_field("explainVulnerability", new explainVulnerabilityUserMetricsCgBuilder(), selection);
    }

    /**
     * Explain Vulnerability metrics for the user.
     */
    public AiUserMetricsCgBuilder explainVulnerability(explainVulnerabilityUserMetricsCgBuilder selection) {
        return $_field("explainVulnerability", selection);
    }

    /**
     * Explain Vulnerability metrics for the user.
     */
    public AiUserMetricsCgBuilder explainVulnerability(Consumer<explainVulnerabilityUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("explainVulnerability", new explainVulnerabilityUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Explain Vulnerability metrics for the user.
     */
    public AiUserMetricsCgBuilder explainVulnerability(explainVulnerabilityUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("explainVulnerability", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Feature Discovery metrics for the user.
     */
    public AiUserMetricsCgBuilder featureDiscovery(Consumer<featureDiscoveryUserMetricsCgBuilder> selection) {
        return $_field("featureDiscovery", new featureDiscoveryUserMetricsCgBuilder(), selection);
    }

    /**
     * Feature Discovery metrics for the user.
     */
    public AiUserMetricsCgBuilder featureDiscovery(featureDiscoveryUserMetricsCgBuilder selection) {
        return $_field("featureDiscovery", selection);
    }

    /**
     * Feature Discovery metrics for the user.
     */
    public AiUserMetricsCgBuilder featureDiscovery(Consumer<featureDiscoveryUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("featureDiscovery", new featureDiscoveryUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Feature Discovery metrics for the user.
     */
    public AiUserMetricsCgBuilder featureDiscovery(featureDiscoveryUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("featureDiscovery", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fix Code metrics for the user.
     */
    public AiUserMetricsCgBuilder fixCode(Consumer<fixCodeUserMetricsCgBuilder> selection) {
        return $_field("fixCode", new fixCodeUserMetricsCgBuilder(), selection);
    }

    /**
     * Fix Code metrics for the user.
     */
    public AiUserMetricsCgBuilder fixCode(fixCodeUserMetricsCgBuilder selection) {
        return $_field("fixCode", selection);
    }

    /**
     * Fix Code metrics for the user.
     */
    public AiUserMetricsCgBuilder fixCode(Consumer<fixCodeUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixCode", new fixCodeUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fix Code metrics for the user.
     */
    public AiUserMetricsCgBuilder fixCode(fixCodeUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixCode", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fix Pipeline metrics for the user.
     */
    public AiUserMetricsCgBuilder fixPipeline(Consumer<fixPipelineUserMetricsCgBuilder> selection) {
        return $_field("fixPipeline", new fixPipelineUserMetricsCgBuilder(), selection);
    }

    /**
     * Fix Pipeline metrics for the user.
     */
    public AiUserMetricsCgBuilder fixPipeline(fixPipelineUserMetricsCgBuilder selection) {
        return $_field("fixPipeline", selection);
    }

    /**
     * Fix Pipeline metrics for the user.
     */
    public AiUserMetricsCgBuilder fixPipeline(Consumer<fixPipelineUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixPipeline", new fixPipelineUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fix Pipeline metrics for the user.
     */
    public AiUserMetricsCgBuilder fixPipeline(fixPipelineUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixPipeline", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Generate Merge Commit Message metrics for the user.
     */
    public AiUserMetricsCgBuilder generateMergeCommitMessage(Consumer<generateMergeCommitMessageUserMetricsCgBuilder> selection) {
        return $_field("generateMergeCommitMessage", new generateMergeCommitMessageUserMetricsCgBuilder(), selection);
    }

    /**
     * Generate Merge Commit Message metrics for the user.
     */
    public AiUserMetricsCgBuilder generateMergeCommitMessage(generateMergeCommitMessageUserMetricsCgBuilder selection) {
        return $_field("generateMergeCommitMessage", selection);
    }

    /**
     * Generate Merge Commit Message metrics for the user.
     */
    public AiUserMetricsCgBuilder generateMergeCommitMessage(Consumer<generateMergeCommitMessageUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generateMergeCommitMessage", new generateMergeCommitMessageUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Generate Merge Commit Message metrics for the user.
     */
    public AiUserMetricsCgBuilder generateMergeCommitMessage(generateMergeCommitMessageUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generateMergeCommitMessage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Duo activity across all features for the user.
     */
    public AiUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Duo activity across all features for the user.
     */
    public AiUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mcp metrics for the user.
     */
    public AiUserMetricsCgBuilder mcp(Consumer<mcpUserMetricsCgBuilder> selection) {
        return $_field("mcp", new mcpUserMetricsCgBuilder(), selection);
    }

    /**
     * Mcp metrics for the user.
     */
    public AiUserMetricsCgBuilder mcp(mcpUserMetricsCgBuilder selection) {
        return $_field("mcp", selection);
    }

    /**
     * Mcp metrics for the user.
     */
    public AiUserMetricsCgBuilder mcp(Consumer<mcpUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mcp", new mcpUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mcp metrics for the user.
     */
    public AiUserMetricsCgBuilder mcp(mcpUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mcp", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Refactor Code metrics for the user.
     */
    public AiUserMetricsCgBuilder refactorCode(Consumer<refactorCodeUserMetricsCgBuilder> selection) {
        return $_field("refactorCode", new refactorCodeUserMetricsCgBuilder(), selection);
    }

    /**
     * Refactor Code metrics for the user.
     */
    public AiUserMetricsCgBuilder refactorCode(refactorCodeUserMetricsCgBuilder selection) {
        return $_field("refactorCode", selection);
    }

    /**
     * Refactor Code metrics for the user.
     */
    public AiUserMetricsCgBuilder refactorCode(Consumer<refactorCodeUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refactorCode", new refactorCodeUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Refactor Code metrics for the user.
     */
    public AiUserMetricsCgBuilder refactorCode(refactorCodeUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refactorCode", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Request Duo Vulnerability Resolution metrics for the user.
     */
    public AiUserMetricsCgBuilder requestDuoVulnerabilityResolution(Consumer<requestDuoVulnerabilityResolutionUserMetricsCgBuilder> selection) {
        return $_field("requestDuoVulnerabilityResolution", new requestDuoVulnerabilityResolutionUserMetricsCgBuilder(), selection);
    }

    /**
     * Request Duo Vulnerability Resolution metrics for the user.
     */
    public AiUserMetricsCgBuilder requestDuoVulnerabilityResolution(requestDuoVulnerabilityResolutionUserMetricsCgBuilder selection) {
        return $_field("requestDuoVulnerabilityResolution", selection);
    }

    /**
     * Request Duo Vulnerability Resolution metrics for the user.
     */
    public AiUserMetricsCgBuilder requestDuoVulnerabilityResolution(Consumer<requestDuoVulnerabilityResolutionUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestDuoVulnerabilityResolution", new requestDuoVulnerabilityResolutionUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Request Duo Vulnerability Resolution metrics for the user.
     */
    public AiUserMetricsCgBuilder requestDuoVulnerabilityResolution(requestDuoVulnerabilityResolutionUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestDuoVulnerabilityResolution", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summarize New Merge Request metrics for the user.
     */
    public AiUserMetricsCgBuilder summarizeNewMergeRequest(Consumer<summarizeNewMergeRequestUserMetricsCgBuilder> selection) {
        return $_field("summarizeNewMergeRequest", new summarizeNewMergeRequestUserMetricsCgBuilder(), selection);
    }

    /**
     * Summarize New Merge Request metrics for the user.
     */
    public AiUserMetricsCgBuilder summarizeNewMergeRequest(summarizeNewMergeRequestUserMetricsCgBuilder selection) {
        return $_field("summarizeNewMergeRequest", selection);
    }

    /**
     * Summarize New Merge Request metrics for the user.
     */
    public AiUserMetricsCgBuilder summarizeNewMergeRequest(Consumer<summarizeNewMergeRequestUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summarizeNewMergeRequest", new summarizeNewMergeRequestUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summarize New Merge Request metrics for the user.
     */
    public AiUserMetricsCgBuilder summarizeNewMergeRequest(summarizeNewMergeRequestUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summarizeNewMergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summarize Review metrics for the user.
     */
    public AiUserMetricsCgBuilder summarizeReview(Consumer<summarizeReviewUserMetricsCgBuilder> selection) {
        return $_field("summarizeReview", new summarizeReviewUserMetricsCgBuilder(), selection);
    }

    /**
     * Summarize Review metrics for the user.
     */
    public AiUserMetricsCgBuilder summarizeReview(summarizeReviewUserMetricsCgBuilder selection) {
        return $_field("summarizeReview", selection);
    }

    /**
     * Summarize Review metrics for the user.
     */
    public AiUserMetricsCgBuilder summarizeReview(Consumer<summarizeReviewUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summarizeReview", new summarizeReviewUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summarize Review metrics for the user.
     */
    public AiUserMetricsCgBuilder summarizeReview(summarizeReviewUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summarizeReview", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all tracked events for the user.
     */
    public AiUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all tracked events for the user.
     */
    public AiUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Troubleshoot Job metrics for the user. Deprecated in GitLab 19.1: Legacy troubleshoot job metrics for the user (event ID 7 only). For current GitLab Duo Agent Platform-based troubleshoot jobs, use `agentPlatformSessions` with `flow_type = 'fix_pipeline/v1'`.
     *
     * @deprecated Legacy troubleshoot job metrics for the user (event ID 7 only). For current GitLab Duo Agent Platform-based troubleshoot jobs, use `agentPlatformSessions` with `flow_type = 'fix_pipeline/v1'`. Deprecated in GitLab 19.1.
     */
    @Deprecated
    public AiUserMetricsCgBuilder troubleshootJob(Consumer<troubleshootJobUserMetricsCgBuilder> selection) {
        return $_field("troubleshootJob", new troubleshootJobUserMetricsCgBuilder(), selection);
    }

    /**
     * Troubleshoot Job metrics for the user. Deprecated in GitLab 19.1: Legacy troubleshoot job metrics for the user (event ID 7 only). For current GitLab Duo Agent Platform-based troubleshoot jobs, use `agentPlatformSessions` with `flow_type = 'fix_pipeline/v1'`.
     *
     * @deprecated Legacy troubleshoot job metrics for the user (event ID 7 only). For current GitLab Duo Agent Platform-based troubleshoot jobs, use `agentPlatformSessions` with `flow_type = 'fix_pipeline/v1'`. Deprecated in GitLab 19.1.
     */
    @Deprecated
    public AiUserMetricsCgBuilder troubleshootJob(troubleshootJobUserMetricsCgBuilder selection) {
        return $_field("troubleshootJob", selection);
    }

    /**
     * Troubleshoot Job metrics for the user. Deprecated in GitLab 19.1: Legacy troubleshoot job metrics for the user (event ID 7 only). For current GitLab Duo Agent Platform-based troubleshoot jobs, use `agentPlatformSessions` with `flow_type = 'fix_pipeline/v1'`.
     *
     * @deprecated Legacy troubleshoot job metrics for the user (event ID 7 only). For current GitLab Duo Agent Platform-based troubleshoot jobs, use `agentPlatformSessions` with `flow_type = 'fix_pipeline/v1'`. Deprecated in GitLab 19.1.
     */
    @Deprecated
    public AiUserMetricsCgBuilder troubleshootJob(Consumer<troubleshootJobUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("troubleshootJob", new troubleshootJobUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Troubleshoot Job metrics for the user. Deprecated in GitLab 19.1: Legacy troubleshoot job metrics for the user (event ID 7 only). For current GitLab Duo Agent Platform-based troubleshoot jobs, use `agentPlatformSessions` with `flow_type = 'fix_pipeline/v1'`.
     *
     * @deprecated Legacy troubleshoot job metrics for the user (event ID 7 only). For current GitLab Duo Agent Platform-based troubleshoot jobs, use `agentPlatformSessions` with `flow_type = 'fix_pipeline/v1'`. Deprecated in GitLab 19.1.
     */
    @Deprecated
    public AiUserMetricsCgBuilder troubleshootJob(troubleshootJobUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("troubleshootJob", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with metrics.
     */
    public AiUserMetricsCgBuilder user(Consumer<AddOnUserCgBuilder> selection) {
        return $_field("user", new AddOnUserCgBuilder(), selection);
    }

    /**
     * User associated with metrics.
     */
    public AiUserMetricsCgBuilder user(AddOnUserCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with metrics.
     */
    public AiUserMetricsCgBuilder user(Consumer<AddOnUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new AddOnUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with metrics.
     */
    public AiUserMetricsCgBuilder user(AddOnUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Write Tests metrics for the user.
     */
    public AiUserMetricsCgBuilder writeTests(Consumer<writeTestsUserMetricsCgBuilder> selection) {
        return $_field("writeTests", new writeTestsUserMetricsCgBuilder(), selection);
    }

    /**
     * Write Tests metrics for the user.
     */
    public AiUserMetricsCgBuilder writeTests(writeTestsUserMetricsCgBuilder selection) {
        return $_field("writeTests", selection);
    }

    /**
     * Write Tests metrics for the user.
     */
    public AiUserMetricsCgBuilder writeTests(Consumer<writeTestsUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("writeTests", new writeTestsUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Write Tests metrics for the user.
     */
    public AiUserMetricsCgBuilder writeTests(writeTestsUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("writeTests", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
