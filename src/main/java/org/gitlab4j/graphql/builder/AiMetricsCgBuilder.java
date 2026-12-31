package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Requires ClickHouse. Premium and Ultimate only.
 */
public class AiMetricsCgBuilder extends CgTypeBuilder<AiMetricsCgBuilder> {

    public AiMetricsCgBuilder() {
        super("AiMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiMetricsCgBuilder $_addAllFields() {
        $_field("codeContributorsCount");
        $_field("duoChatContributorsCount");
        $_field("duoUsedCount");
        $_field("rootCauseAnalysisUsersCount");
        return this;
    }

    /**
     * Duo Agent Platform metrics.
     */
    public AiMetricsCgBuilder agentPlatform(Consumer<agentPlatformMetricsCgBuilder> selection) {
        return $_field("agentPlatform", new agentPlatformMetricsCgBuilder(), selection);
    }

    /**
     * Duo Agent Platform metrics.
     */
    public AiMetricsCgBuilder agentPlatform(agentPlatformMetricsCgBuilder selection) {
        return $_field("agentPlatform", selection);
    }

    /**
     * Duo Agent Platform metrics.
     */
    public AiMetricsCgBuilder agentPlatform(Consumer<agentPlatformMetricsCgBuilder> selection, Consumer<AgentPlatformArgs> options) {
        return $_field("agentPlatform", new agentPlatformMetricsCgBuilder(), selection, new AgentPlatformArgs(), options);
    }

    /**
     * Duo Agent Platform metrics.
     */
    public AiMetricsCgBuilder agentPlatform(agentPlatformMetricsCgBuilder selection, Consumer<AgentPlatformArgs> options) {
        return $_field("agentPlatform", selection, new AgentPlatformArgs(), options);
    }

    /**
     * Duo Chat metrics.
     */
    public AiMetricsCgBuilder chat(Consumer<duoChatMetricsCgBuilder> selection) {
        return $_field("chat", new duoChatMetricsCgBuilder(), selection);
    }

    /**
     * Duo Chat metrics.
     */
    public AiMetricsCgBuilder chat(duoChatMetricsCgBuilder selection) {
        return $_field("chat", selection);
    }

    /**
     * Duo Chat metrics.
     */
    public AiMetricsCgBuilder chat(Consumer<duoChatMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("chat", new duoChatMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Chat metrics.
     */
    public AiMetricsCgBuilder chat(duoChatMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("chat", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of code contributors.
     */
    public AiMetricsCgBuilder codeContributorsCount() {
        return $_field("codeContributorsCount");
    }

    /**
     * Number of code contributors.
     */
    public AiMetricsCgBuilder codeContributorsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeContributorsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code review metrics.
     */
    public AiMetricsCgBuilder codeReview(Consumer<codeReviewMetricsCgBuilder> selection) {
        return $_field("codeReview", new codeReviewMetricsCgBuilder(), selection);
    }

    /**
     * Code review metrics.
     */
    public AiMetricsCgBuilder codeReview(codeReviewMetricsCgBuilder selection) {
        return $_field("codeReview", selection);
    }

    /**
     * Code review metrics.
     */
    public AiMetricsCgBuilder codeReview(Consumer<codeReviewMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeReview", new codeReviewMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code review metrics.
     */
    public AiMetricsCgBuilder codeReview(codeReviewMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeReview", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code suggestions metrics.
     */
    public AiMetricsCgBuilder codeSuggestions(Consumer<codeSuggestionMetricsCgBuilder> selection) {
        return $_field("codeSuggestions", new codeSuggestionMetricsCgBuilder(), selection);
    }

    /**
     * Code suggestions metrics.
     */
    public AiMetricsCgBuilder codeSuggestions(codeSuggestionMetricsCgBuilder selection) {
        return $_field("codeSuggestions", selection);
    }

    /**
     * Code suggestions metrics.
     */
    public AiMetricsCgBuilder codeSuggestions(Consumer<codeSuggestionMetricsCgBuilder> selection, Consumer<CodeSuggestionsArgs> options) {
        return $_field("codeSuggestions", new codeSuggestionMetricsCgBuilder(), selection, new CodeSuggestionsArgs(), options);
    }

    /**
     * Code suggestions metrics.
     */
    public AiMetricsCgBuilder codeSuggestions(codeSuggestionMetricsCgBuilder selection, Consumer<CodeSuggestionsArgs> options) {
        return $_field("codeSuggestions", selection, new CodeSuggestionsArgs(), options);
    }

    /**
     * Total count of code suggestions accepted by code contributors. Deprecated in GitLab 18.0: moved to codeSuggestions field.
     *
     * @deprecated moved to codeSuggestions field. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public AiMetricsCgBuilder codeSuggestionsAcceptedCount() {
        return $_field("codeSuggestionsAcceptedCount");
    }

    /**
     * Total count of code suggestions accepted by code contributors. Deprecated in GitLab 18.0: moved to codeSuggestions field.
     *
     * @deprecated moved to codeSuggestions field. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public AiMetricsCgBuilder codeSuggestionsAcceptedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionsAcceptedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of code contributors who used GitLab Duo Code Suggestions features. Deprecated in GitLab 18.0: moved to codeSuggestions field.
     *
     * @deprecated moved to codeSuggestions field. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public AiMetricsCgBuilder codeSuggestionsContributorsCount() {
        return $_field("codeSuggestionsContributorsCount");
    }

    /**
     * Number of code contributors who used GitLab Duo Code Suggestions features. Deprecated in GitLab 18.0: moved to codeSuggestions field.
     *
     * @deprecated moved to codeSuggestions field. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public AiMetricsCgBuilder codeSuggestionsContributorsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionsContributorsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of code suggestions shown to code contributors. Deprecated in GitLab 18.0: moved to codeSuggestions field.
     *
     * @deprecated moved to codeSuggestions field. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public AiMetricsCgBuilder codeSuggestionsShownCount() {
        return $_field("codeSuggestionsShownCount");
    }

    /**
     * Total count of code suggestions shown to code contributors. Deprecated in GitLab 18.0: moved to codeSuggestions field.
     *
     * @deprecated moved to codeSuggestions field. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public AiMetricsCgBuilder codeSuggestionsShownCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionsShownCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of contributors who used GitLab Duo Chat features.
     */
    public AiMetricsCgBuilder duoChatContributorsCount() {
        return $_field("duoChatContributorsCount");
    }

    /**
     * Number of contributors who used GitLab Duo Chat features.
     */
    public AiMetricsCgBuilder duoChatContributorsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoChatContributorsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of contributors who used any GitLab Duo feature.
     */
    public AiMetricsCgBuilder duoUsedCount() {
        return $_field("duoUsedCount");
    }

    /**
     * Number of contributors who used any GitLab Duo feature.
     */
    public AiMetricsCgBuilder duoUsedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoUsedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model Context Protocol metrics.
     */
    public AiMetricsCgBuilder mcp(Consumer<mcpMetricsCgBuilder> selection) {
        return $_field("mcp", new mcpMetricsCgBuilder(), selection);
    }

    /**
     * Model Context Protocol metrics.
     */
    public AiMetricsCgBuilder mcp(mcpMetricsCgBuilder selection) {
        return $_field("mcp", selection);
    }

    /**
     * Model Context Protocol metrics.
     */
    public AiMetricsCgBuilder mcp(Consumer<mcpMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mcp", new mcpMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model Context Protocol metrics.
     */
    public AiMetricsCgBuilder mcp(mcpMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mcp", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of users using troubleshoot within a failed pipeline.
     */
    public AiMetricsCgBuilder rootCauseAnalysisUsersCount() {
        return $_field("rootCauseAnalysisUsersCount");
    }

    /**
     * Number of users using troubleshoot within a failed pipeline.
     */
    public AiMetricsCgBuilder rootCauseAnalysisUsersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootCauseAnalysisUsersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Troubleshoot job metrics.
     */
    public AiMetricsCgBuilder troubleshoot(Consumer<troubleshootJobMetricsCgBuilder> selection) {
        return $_field("troubleshoot", new troubleshootJobMetricsCgBuilder(), selection);
    }

    /**
     * Troubleshoot job metrics.
     */
    public AiMetricsCgBuilder troubleshoot(troubleshootJobMetricsCgBuilder selection) {
        return $_field("troubleshoot", selection);
    }

    /**
     * Troubleshoot job metrics.
     */
    public AiMetricsCgBuilder troubleshoot(Consumer<troubleshootJobMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("troubleshoot", new troubleshootJobMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Troubleshoot job metrics.
     */
    public AiMetricsCgBuilder troubleshoot(troubleshootJobMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("troubleshoot", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>agentPlatform</code>. The required ones are always parameters of the method.
     */
    public static class AgentPlatformArgs extends CgFieldBuilder<AgentPlatformArgs> {

        public AgentPlatformArgs $_addAllArgs() {
            $_arg("flowTypes");
            $_arg("not");
            return this;
        }

        /**
         * List of flow types to filter.
         */
        public AgentPlatformArgs flowTypes() {
            return $_arg("flowTypes");
        }

        /**
         * List of flow types to filter.
         */
        public AgentPlatformArgs flowTypes(Consumer<CgArgBuilder> options) {
            return $_arg("flowTypes", options);
        }

        /**
         * Negation filters.
         */
        public AgentPlatformArgs not() {
            return $_arg("not");
        }

        /**
         * Negation filters.
         */
        public AgentPlatformArgs not(Consumer<AgentPlatformMetricsNotInputCgBuilder> selection) {
            return $_arg("not", new AgentPlatformMetricsNotInputCgBuilder(), selection);
        }

        /**
         * Negation filters.
         */
        public AgentPlatformArgs not(Consumer<AgentPlatformMetricsNotInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new AgentPlatformMetricsNotInputCgBuilder(), selection, options);
        }
    }

    /**
     * Arguments of <code>codeSuggestions</code>. The required ones are always parameters of the method.
     */
    public static class CodeSuggestionsArgs extends CgFieldBuilder<CodeSuggestionsArgs> {

        public CodeSuggestionsArgs $_addAllArgs() {
            $_arg("ideNames");
            $_arg("languages");
            return this;
        }

        /**
         * Filter code suggestion metrics by one or more IDE names.
         */
        public CodeSuggestionsArgs ideNames() {
            return $_arg("ideNames");
        }

        /**
         * Filter code suggestion metrics by one or more IDE names.
         */
        public CodeSuggestionsArgs ideNames(Consumer<CgArgBuilder> options) {
            return $_arg("ideNames", options);
        }

        /**
         * Filter code suggestion metrics by one or more languages.
         */
        public CodeSuggestionsArgs languages() {
            return $_arg("languages");
        }

        /**
         * Filter code suggestion metrics by one or more languages.
         */
        public CodeSuggestionsArgs languages(Consumer<CgArgBuilder> options) {
            return $_arg("languages", options);
        }
    }
}
