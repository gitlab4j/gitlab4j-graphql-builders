package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * ClickHouse-based analytics endpoints aggregating data across groups and projects. Data can be delayed by 10 minutes.
 */
public class AnalyticsCgBuilder extends CgTypeBuilder<AnalyticsCgBuilder> {

    public AnalyticsCgBuilder() {
        super("Analytics");
    }

    /**
     * Aggregation engine for GitLab Duo Agent Platform sessions usage
     */
    public AnalyticsCgBuilder agentPlatformSessions(Consumer<AgentPlatformSessionsAggregationScopeCgBuilder> selection) {
        return $_field("agentPlatformSessions", new AgentPlatformSessionsAggregationScopeCgBuilder(), selection);
    }

    /**
     * Aggregation engine for GitLab Duo Agent Platform sessions usage
     */
    public AnalyticsCgBuilder agentPlatformSessions(AgentPlatformSessionsAggregationScopeCgBuilder selection) {
        return $_field("agentPlatformSessions", selection);
    }

    /**
     * Aggregation engine for GitLab Duo Agent Platform sessions usage
     */
    public AnalyticsCgBuilder agentPlatformSessions(Consumer<AgentPlatformSessionsAggregationScopeCgBuilder> selection, Consumer<AgentPlatformSessionsArgs> options) {
        return $_field("agentPlatformSessions", new AgentPlatformSessionsAggregationScopeCgBuilder(), selection, new AgentPlatformSessionsArgs(), options);
    }

    /**
     * Aggregation engine for GitLab Duo Agent Platform sessions usage
     */
    public AnalyticsCgBuilder agentPlatformSessions(AgentPlatformSessionsAggregationScopeCgBuilder selection, Consumer<AgentPlatformSessionsArgs> options) {
        return $_field("agentPlatformSessions", selection, new AgentPlatformSessionsArgs(), options);
    }

    /**
     * Aggregation engine for contribution analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyticsCgBuilder contributions(Consumer<ContributionsAggregationScopeCgBuilder> selection) {
        return $_field("contributions", new ContributionsAggregationScopeCgBuilder(), selection);
    }

    /**
     * Aggregation engine for contribution analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyticsCgBuilder contributions(ContributionsAggregationScopeCgBuilder selection) {
        return $_field("contributions", selection);
    }

    /**
     * Aggregation engine for contribution analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyticsCgBuilder contributions(Consumer<ContributionsAggregationScopeCgBuilder> selection, Consumer<ContributionsArgs> options) {
        return $_field("contributions", new ContributionsAggregationScopeCgBuilder(), selection, new ContributionsArgs(), options);
    }

    /**
     * Aggregation engine for contribution analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyticsCgBuilder contributions(ContributionsAggregationScopeCgBuilder selection, Consumer<ContributionsArgs> options) {
        return $_field("contributions", selection, new ContributionsArgs(), options);
    }

    /**
     * Aggregation engine for deployment analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyticsCgBuilder deployments(Consumer<DeploymentsAggregationScopeCgBuilder> selection) {
        return $_field("deployments", new DeploymentsAggregationScopeCgBuilder(), selection);
    }

    /**
     * Aggregation engine for deployment analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyticsCgBuilder deployments(DeploymentsAggregationScopeCgBuilder selection) {
        return $_field("deployments", selection);
    }

    /**
     * Aggregation engine for deployment analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyticsCgBuilder deployments(Consumer<DeploymentsAggregationScopeCgBuilder> selection, Consumer<DeploymentsArgs> options) {
        return $_field("deployments", new DeploymentsAggregationScopeCgBuilder(), selection, new DeploymentsArgs(), options);
    }

    /**
     * Aggregation engine for deployment analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.0: Status: Experiment.
     */
    public AnalyticsCgBuilder deployments(DeploymentsAggregationScopeCgBuilder selection, Consumer<DeploymentsArgs> options) {
        return $_field("deployments", selection, new DeploymentsArgs(), options);
    }

    /**
     * Aggregation engine for GitLab Duo Code Suggestions usage
     */
    public AnalyticsCgBuilder duoCodeSuggestions(Consumer<DuoCodeSuggestionsAggregationScopeCgBuilder> selection) {
        return $_field("duoCodeSuggestions", new DuoCodeSuggestionsAggregationScopeCgBuilder(), selection);
    }

    /**
     * Aggregation engine for GitLab Duo Code Suggestions usage
     */
    public AnalyticsCgBuilder duoCodeSuggestions(DuoCodeSuggestionsAggregationScopeCgBuilder selection) {
        return $_field("duoCodeSuggestions", selection);
    }

    /**
     * Aggregation engine for GitLab Duo Code Suggestions usage
     */
    public AnalyticsCgBuilder duoCodeSuggestions(Consumer<DuoCodeSuggestionsAggregationScopeCgBuilder> selection, Consumer<DuoCodeSuggestionsArgs> options) {
        return $_field("duoCodeSuggestions", new DuoCodeSuggestionsAggregationScopeCgBuilder(), selection, new DuoCodeSuggestionsArgs(), options);
    }

    /**
     * Aggregation engine for GitLab Duo Code Suggestions usage
     */
    public AnalyticsCgBuilder duoCodeSuggestions(DuoCodeSuggestionsAggregationScopeCgBuilder selection, Consumer<DuoCodeSuggestionsArgs> options) {
        return $_field("duoCodeSuggestions", selection, new DuoCodeSuggestionsArgs(), options);
    }

    /**
     * Aggregation engine for GitLab Duo AI usage events
     */
    public AnalyticsCgBuilder duoUsageEvents(Consumer<DuoUsageEventsAggregationScopeCgBuilder> selection) {
        return $_field("duoUsageEvents", new DuoUsageEventsAggregationScopeCgBuilder(), selection);
    }

    /**
     * Aggregation engine for GitLab Duo AI usage events
     */
    public AnalyticsCgBuilder duoUsageEvents(DuoUsageEventsAggregationScopeCgBuilder selection) {
        return $_field("duoUsageEvents", selection);
    }

    /**
     * Aggregation engine for GitLab Duo AI usage events
     */
    public AnalyticsCgBuilder duoUsageEvents(Consumer<DuoUsageEventsAggregationScopeCgBuilder> selection, Consumer<DuoUsageEventsArgs> options) {
        return $_field("duoUsageEvents", new DuoUsageEventsAggregationScopeCgBuilder(), selection, new DuoUsageEventsArgs(), options);
    }

    /**
     * Aggregation engine for GitLab Duo AI usage events
     */
    public AnalyticsCgBuilder duoUsageEvents(DuoUsageEventsAggregationScopeCgBuilder selection, Consumer<DuoUsageEventsArgs> options) {
        return $_field("duoUsageEvents", selection, new DuoUsageEventsArgs(), options);
    }

    /**
     * Aggregation engine for GitLab Duo Agent Platform flows. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AnalyticsCgBuilder duoWorkflows(Consumer<DuoWorkflowsAggregationScopeCgBuilder> selection) {
        return $_field("duoWorkflows", new DuoWorkflowsAggregationScopeCgBuilder(), selection);
    }

    /**
     * Aggregation engine for GitLab Duo Agent Platform flows. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AnalyticsCgBuilder duoWorkflows(DuoWorkflowsAggregationScopeCgBuilder selection) {
        return $_field("duoWorkflows", selection);
    }

    /**
     * Aggregation engine for GitLab Duo Agent Platform flows. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AnalyticsCgBuilder duoWorkflows(Consumer<DuoWorkflowsAggregationScopeCgBuilder> selection, Consumer<DuoWorkflowsArgs> options) {
        return $_field("duoWorkflows", new DuoWorkflowsAggregationScopeCgBuilder(), selection, new DuoWorkflowsArgs(), options);
    }

    /**
     * Aggregation engine for GitLab Duo Agent Platform flows. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AnalyticsCgBuilder duoWorkflows(DuoWorkflowsAggregationScopeCgBuilder selection, Consumer<DuoWorkflowsArgs> options) {
        return $_field("duoWorkflows", selection, new DuoWorkflowsArgs(), options);
    }

    /**
     * Aggregation engine for merge request analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AnalyticsCgBuilder mergeRequests(Consumer<MergeRequestsAggregationScopeCgBuilder> selection) {
        return $_field("mergeRequests", new MergeRequestsAggregationScopeCgBuilder(), selection);
    }

    /**
     * Aggregation engine for merge request analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AnalyticsCgBuilder mergeRequests(MergeRequestsAggregationScopeCgBuilder selection) {
        return $_field("mergeRequests", selection);
    }

    /**
     * Aggregation engine for merge request analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AnalyticsCgBuilder mergeRequests(Consumer<MergeRequestsAggregationScopeCgBuilder> selection, Consumer<MergeRequestsArgs> options) {
        return $_field("mergeRequests", new MergeRequestsAggregationScopeCgBuilder(), selection, new MergeRequestsArgs(), options);
    }

    /**
     * Aggregation engine for merge request analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AnalyticsCgBuilder mergeRequests(MergeRequestsAggregationScopeCgBuilder selection, Consumer<MergeRequestsArgs> options) {
        return $_field("mergeRequests", selection, new MergeRequestsArgs(), options);
    }

    /**
     * Aggregation engine for CI pipeline analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AnalyticsCgBuilder pipelines(Consumer<PipelinesAggregationScopeCgBuilder> selection) {
        return $_field("pipelines", new PipelinesAggregationScopeCgBuilder(), selection);
    }

    /**
     * Aggregation engine for CI pipeline analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AnalyticsCgBuilder pipelines(PipelinesAggregationScopeCgBuilder selection) {
        return $_field("pipelines", selection);
    }

    /**
     * Aggregation engine for CI pipeline analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AnalyticsCgBuilder pipelines(Consumer<PipelinesAggregationScopeCgBuilder> selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", new PipelinesAggregationScopeCgBuilder(), selection, new PipelinesArgs(), options);
    }

    /**
     * Aggregation engine for CI pipeline analytics. Requires Siphon replication to be enabled on the instance. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AnalyticsCgBuilder pipelines(PipelinesAggregationScopeCgBuilder selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", selection, new PipelinesArgs(), options);
    }

    /**
     * Arguments of <code>agentPlatformSessions</code>. The required ones are always parameters of the method.
     */
    public static class AgentPlatformSessionsArgs extends CgFieldBuilder<AgentPlatformSessionsArgs> {

        public AgentPlatformSessionsArgs $_addAllArgs() {
            $_arg("descendantsScope");
            $_arg("userId");
            $_arg("userIdNot");
            $_arg("flowType");
            $_arg("flowTypeNot");
            $_arg("projectId");
            $_arg("projectIdNot");
            $_arg("createdEventAtFrom");
            $_arg("createdEventAtTo");
            return this;
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public AgentPlatformSessionsArgs descendantsScope() {
            return $_arg("descendantsScope");
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public AgentPlatformSessionsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection);
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public AgentPlatformSessionsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection, options);
        }

        /**
         * Filter by one or many user Global IDs
         */
        public AgentPlatformSessionsArgs userId() {
            return $_arg("userId");
        }

        /**
         * Filter by one or many user Global IDs
         */
        public AgentPlatformSessionsArgs userId(Consumer<CgArgBuilder> options) {
            return $_arg("userId", options);
        }

        /**
         * Exclude one or many user Global IDs. Maximum is 100.
         */
        public AgentPlatformSessionsArgs userIdNot() {
            return $_arg("userIdNot");
        }

        /**
         * Exclude one or many user Global IDs. Maximum is 100.
         */
        public AgentPlatformSessionsArgs userIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("userIdNot", options);
        }

        /**
         * Filter by one or many flow types
         */
        public AgentPlatformSessionsArgs flowType() {
            return $_arg("flowType");
        }

        /**
         * Filter by one or many flow types
         */
        public AgentPlatformSessionsArgs flowType(Consumer<CgArgBuilder> options) {
            return $_arg("flowType", options);
        }

        /**
         * Exclude one or many flow types. Maximum is 100.
         */
        public AgentPlatformSessionsArgs flowTypeNot() {
            return $_arg("flowTypeNot");
        }

        /**
         * Exclude one or many flow types. Maximum is 100.
         */
        public AgentPlatformSessionsArgs flowTypeNot(Consumer<CgArgBuilder> options) {
            return $_arg("flowTypeNot", options);
        }

        /**
         * Filter by one or many project Global IDs
         */
        public AgentPlatformSessionsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Filter by one or many project Global IDs
         */
        public AgentPlatformSessionsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Exclude one or many project Global IDs. Sessions not scoped to a project are returned, because they store `0` rather than NULL. Maximum is 100.
         */
        public AgentPlatformSessionsArgs projectIdNot() {
            return $_arg("projectIdNot");
        }

        /**
         * Exclude one or many project Global IDs. Sessions not scoped to a project are returned, because they store `0` rather than NULL. Maximum is 100.
         */
        public AgentPlatformSessionsArgs projectIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("projectIdNot", options);
        }

        /**
         * Filter by session creation timestamp. Start of the range.
         */
        public AgentPlatformSessionsArgs createdEventAtFrom() {
            return $_arg("createdEventAtFrom");
        }

        /**
         * Filter by session creation timestamp. Start of the range.
         */
        public AgentPlatformSessionsArgs createdEventAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("createdEventAtFrom", options);
        }

        /**
         * Filter by session creation timestamp. End of the range.
         */
        public AgentPlatformSessionsArgs createdEventAtTo() {
            return $_arg("createdEventAtTo");
        }

        /**
         * Filter by session creation timestamp. End of the range.
         */
        public AgentPlatformSessionsArgs createdEventAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("createdEventAtTo", options);
        }
    }

    /**
     * Arguments of <code>contributions</code>. The required ones are always parameters of the method.
     */
    public static class ContributionsArgs extends CgFieldBuilder<ContributionsArgs> {

        public ContributionsArgs $_addAllArgs() {
            $_arg("descendantsScope");
            $_arg("authorId");
            $_arg("authorIdNot");
            $_arg("createdAtFrom");
            $_arg("createdAtTo");
            return this;
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public ContributionsArgs descendantsScope() {
            return $_arg("descendantsScope");
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public ContributionsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection);
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public ContributionsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection, options);
        }

        /**
         * Filter by one or many author Global IDs
         */
        public ContributionsArgs authorId() {
            return $_arg("authorId");
        }

        /**
         * Filter by one or many author Global IDs
         */
        public ContributionsArgs authorId(Consumer<CgArgBuilder> options) {
            return $_arg("authorId", options);
        }

        /**
         * Exclude one or many author Global IDs. Maximum is 100.
         */
        public ContributionsArgs authorIdNot() {
            return $_arg("authorIdNot");
        }

        /**
         * Exclude one or many author Global IDs. Maximum is 100.
         */
        public ContributionsArgs authorIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("authorIdNot", options);
        }

        /**
         * Filter by contribution timestamp. Start of the range.
         */
        public ContributionsArgs createdAtFrom() {
            return $_arg("createdAtFrom");
        }

        /**
         * Filter by contribution timestamp. Start of the range.
         */
        public ContributionsArgs createdAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("createdAtFrom", options);
        }

        /**
         * Filter by contribution timestamp. End of the range.
         */
        public ContributionsArgs createdAtTo() {
            return $_arg("createdAtTo");
        }

        /**
         * Filter by contribution timestamp. End of the range.
         */
        public ContributionsArgs createdAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("createdAtTo", options);
        }
    }

    /**
     * Arguments of <code>deployments</code>. The required ones are always parameters of the method.
     */
    public static class DeploymentsArgs extends CgFieldBuilder<DeploymentsArgs> {

        public DeploymentsArgs $_addAllArgs() {
            $_arg("descendantsScope");
            $_arg("status");
            $_arg("statusNot");
            $_arg("environmentId");
            $_arg("environmentIdNot");
            $_arg("ref");
            $_arg("refNot");
            $_arg("userId");
            $_arg("userIdNot");
            $_arg("createdAtFrom");
            $_arg("createdAtTo");
            $_arg("finishedAtFrom");
            $_arg("finishedAtTo");
            return this;
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DeploymentsArgs descendantsScope() {
            return $_arg("descendantsScope");
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DeploymentsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection);
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DeploymentsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection, options);
        }

        /**
         * Filter by one or many deployment statuses
         */
        public DeploymentsArgs status() {
            return $_arg("status");
        }

        /**
         * Filter by one or many deployment statuses
         */
        public DeploymentsArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Exclude one or many deployment statuses. Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public DeploymentsArgs statusNot() {
            return $_arg("statusNot");
        }

        /**
         * Exclude one or many deployment statuses. Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public DeploymentsArgs statusNot(Consumer<CgArgBuilder> options) {
            return $_arg("statusNot", options);
        }

        /**
         * Filter by one or many environment Global IDs
         */
        public DeploymentsArgs environmentId() {
            return $_arg("environmentId");
        }

        /**
         * Filter by one or many environment Global IDs
         */
        public DeploymentsArgs environmentId(Consumer<CgArgBuilder> options) {
            return $_arg("environmentId", options);
        }

        /**
         * Exclude one or many environment Global IDs. Maximum is 100.
         */
        public DeploymentsArgs environmentIdNot() {
            return $_arg("environmentIdNot");
        }

        /**
         * Exclude one or many environment Global IDs. Maximum is 100.
         */
        public DeploymentsArgs environmentIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("environmentIdNot", options);
        }

        /**
         * Filter by one or many deployment refs
         */
        public DeploymentsArgs ref() {
            return $_arg("ref");
        }

        /**
         * Filter by one or many deployment refs
         */
        public DeploymentsArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Exclude one or many deployment refs. Maximum is 100.
         */
        public DeploymentsArgs refNot() {
            return $_arg("refNot");
        }

        /**
         * Exclude one or many deployment refs. Maximum is 100.
         */
        public DeploymentsArgs refNot(Consumer<CgArgBuilder> options) {
            return $_arg("refNot", options);
        }

        /**
         * Filter by one or many user Global IDs
         */
        public DeploymentsArgs userId() {
            return $_arg("userId");
        }

        /**
         * Filter by one or many user Global IDs
         */
        public DeploymentsArgs userId(Consumer<CgArgBuilder> options) {
            return $_arg("userId", options);
        }

        /**
         * Exclude one or many user Global IDs. Deployments with no triggering user are excluded as well. Maximum is 100.
         */
        public DeploymentsArgs userIdNot() {
            return $_arg("userIdNot");
        }

        /**
         * Exclude one or many user Global IDs. Deployments with no triggering user are excluded as well. Maximum is 100.
         */
        public DeploymentsArgs userIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("userIdNot", options);
        }

        /**
         * Filter by deployment creation timestamp. Start of the range.
         */
        public DeploymentsArgs createdAtFrom() {
            return $_arg("createdAtFrom");
        }

        /**
         * Filter by deployment creation timestamp. Start of the range.
         */
        public DeploymentsArgs createdAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("createdAtFrom", options);
        }

        /**
         * Filter by deployment creation timestamp. End of the range.
         */
        public DeploymentsArgs createdAtTo() {
            return $_arg("createdAtTo");
        }

        /**
         * Filter by deployment creation timestamp. End of the range.
         */
        public DeploymentsArgs createdAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("createdAtTo", options);
        }

        /**
         * Filter by deployment finish timestamp. Start of the range.
         */
        public DeploymentsArgs finishedAtFrom() {
            return $_arg("finishedAtFrom");
        }

        /**
         * Filter by deployment finish timestamp. Start of the range.
         */
        public DeploymentsArgs finishedAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("finishedAtFrom", options);
        }

        /**
         * Filter by deployment finish timestamp. End of the range.
         */
        public DeploymentsArgs finishedAtTo() {
            return $_arg("finishedAtTo");
        }

        /**
         * Filter by deployment finish timestamp. End of the range.
         */
        public DeploymentsArgs finishedAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("finishedAtTo", options);
        }
    }

    /**
     * Arguments of <code>duoCodeSuggestions</code>. The required ones are always parameters of the method.
     */
    public static class DuoCodeSuggestionsArgs extends CgFieldBuilder<DuoCodeSuggestionsArgs> {

        public DuoCodeSuggestionsArgs $_addAllArgs() {
            $_arg("descendantsScope");
            $_arg("userId");
            $_arg("userIdNot");
            $_arg("language");
            $_arg("languageNot");
            $_arg("ideName");
            $_arg("ideNameNot");
            $_arg("timestampFrom");
            $_arg("timestampTo");
            return this;
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoCodeSuggestionsArgs descendantsScope() {
            return $_arg("descendantsScope");
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoCodeSuggestionsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection);
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoCodeSuggestionsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection, options);
        }

        /**
         * Filter by one or many user Global IDs
         */
        public DuoCodeSuggestionsArgs userId() {
            return $_arg("userId");
        }

        /**
         * Filter by one or many user Global IDs
         */
        public DuoCodeSuggestionsArgs userId(Consumer<CgArgBuilder> options) {
            return $_arg("userId", options);
        }

        /**
         * Exclude one or many user Global IDs. Maximum is 100.
         */
        public DuoCodeSuggestionsArgs userIdNot() {
            return $_arg("userIdNot");
        }

        /**
         * Exclude one or many user Global IDs. Maximum is 100.
         */
        public DuoCodeSuggestionsArgs userIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("userIdNot", options);
        }

        /**
         * Filter by suggestion language
         */
        public DuoCodeSuggestionsArgs language() {
            return $_arg("language");
        }

        /**
         * Filter by suggestion language
         */
        public DuoCodeSuggestionsArgs language(Consumer<CgArgBuilder> options) {
            return $_arg("language", options);
        }

        /**
         * Exclude one or many suggestion languages. Maximum is 100.
         */
        public DuoCodeSuggestionsArgs languageNot() {
            return $_arg("languageNot");
        }

        /**
         * Exclude one or many suggestion languages. Maximum is 100.
         */
        public DuoCodeSuggestionsArgs languageNot(Consumer<CgArgBuilder> options) {
            return $_arg("languageNot", options);
        }

        /**
         * Filter by IDE name
         */
        public DuoCodeSuggestionsArgs ideName() {
            return $_arg("ideName");
        }

        /**
         * Filter by IDE name
         */
        public DuoCodeSuggestionsArgs ideName(Consumer<CgArgBuilder> options) {
            return $_arg("ideName", options);
        }

        /**
         * Exclude one or many IDE names. Maximum is 100.
         */
        public DuoCodeSuggestionsArgs ideNameNot() {
            return $_arg("ideNameNot");
        }

        /**
         * Exclude one or many IDE names. Maximum is 100.
         */
        public DuoCodeSuggestionsArgs ideNameNot(Consumer<CgArgBuilder> options) {
            return $_arg("ideNameNot", options);
        }

        /**
         * Filter by suggestion timestamp. Start of the range.
         */
        public DuoCodeSuggestionsArgs timestampFrom() {
            return $_arg("timestampFrom");
        }

        /**
         * Filter by suggestion timestamp. Start of the range.
         */
        public DuoCodeSuggestionsArgs timestampFrom(Consumer<CgArgBuilder> options) {
            return $_arg("timestampFrom", options);
        }

        /**
         * Filter by suggestion timestamp. End of the range.
         */
        public DuoCodeSuggestionsArgs timestampTo() {
            return $_arg("timestampTo");
        }

        /**
         * Filter by suggestion timestamp. End of the range.
         */
        public DuoCodeSuggestionsArgs timestampTo(Consumer<CgArgBuilder> options) {
            return $_arg("timestampTo", options);
        }
    }

    /**
     * Arguments of <code>duoUsageEvents</code>. The required ones are always parameters of the method.
     */
    public static class DuoUsageEventsArgs extends CgFieldBuilder<DuoUsageEventsArgs> {

        public DuoUsageEventsArgs $_addAllArgs() {
            $_arg("descendantsScope");
            $_arg("userId");
            $_arg("userIdNot");
            $_arg("groupId");
            $_arg("event");
            $_arg("eventNot");
            $_arg("feature");
            $_arg("featureNot");
            $_arg("flowType");
            $_arg("flowTypeNot");
            $_arg("timestampFrom");
            $_arg("timestampTo");
            return this;
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoUsageEventsArgs descendantsScope() {
            return $_arg("descendantsScope");
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoUsageEventsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection);
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoUsageEventsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection, options);
        }

        /**
         * Filter by one or many user Global IDs
         */
        public DuoUsageEventsArgs userId() {
            return $_arg("userId");
        }

        /**
         * Filter by one or many user Global IDs
         */
        public DuoUsageEventsArgs userId(Consumer<CgArgBuilder> options) {
            return $_arg("userId", options);
        }

        /**
         * Exclude one or many user Global IDs. Maximum is 100.
         */
        public DuoUsageEventsArgs userIdNot() {
            return $_arg("userIdNot");
        }

        /**
         * Exclude one or many user Global IDs. Maximum is 100.
         */
        public DuoUsageEventsArgs userIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("userIdNot", options);
        }

        /**
         * Filter by one or many group Global IDs, including events from their descendants
         */
        public DuoUsageEventsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Filter by one or many group Global IDs, including events from their descendants
         */
        public DuoUsageEventsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * Filter by one or many events
         */
        public DuoUsageEventsArgs event() {
            return $_arg("event");
        }

        /**
         * Filter by one or many events
         */
        public DuoUsageEventsArgs event(Consumer<CgArgBuilder> options) {
            return $_arg("event", options);
        }

        /**
         * Exclude one or many events. Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public DuoUsageEventsArgs eventNot() {
            return $_arg("eventNot");
        }

        /**
         * Exclude one or many events. Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public DuoUsageEventsArgs eventNot(Consumer<CgArgBuilder> options) {
            return $_arg("eventNot", options);
        }

        /**
         * Filter by one or many features
         */
        public DuoUsageEventsArgs feature() {
            return $_arg("feature");
        }

        /**
         * Filter by one or many features
         */
        public DuoUsageEventsArgs feature(Consumer<CgArgBuilder> options) {
            return $_arg("feature", options);
        }

        /**
         * Exclude one or many features. Events with no recognized feature are excluded as well. Maximum is 100.
         */
        public DuoUsageEventsArgs featureNot() {
            return $_arg("featureNot");
        }

        /**
         * Exclude one or many features. Events with no recognized feature are excluded as well. Maximum is 100.
         */
        public DuoUsageEventsArgs featureNot(Consumer<CgArgBuilder> options) {
            return $_arg("featureNot", options);
        }

        /**
         * Filter by one or many Duo Agent Platform flow types
         */
        public DuoUsageEventsArgs flowType() {
            return $_arg("flowType");
        }

        /**
         * Filter by one or many Duo Agent Platform flow types
         */
        public DuoUsageEventsArgs flowType(Consumer<CgArgBuilder> options) {
            return $_arg("flowType", options);
        }

        /**
         * Exclude one or many Duo Agent Platform flow types. Returns only Duo Agent Platform events, because events from elsewhere have no flow type. Maximum is 100.
         */
        public DuoUsageEventsArgs flowTypeNot() {
            return $_arg("flowTypeNot");
        }

        /**
         * Exclude one or many Duo Agent Platform flow types. Returns only Duo Agent Platform events, because events from elsewhere have no flow type. Maximum is 100.
         */
        public DuoUsageEventsArgs flowTypeNot(Consumer<CgArgBuilder> options) {
            return $_arg("flowTypeNot", options);
        }

        /**
         * Filter by event timestamp. Start of the range.
         */
        public DuoUsageEventsArgs timestampFrom() {
            return $_arg("timestampFrom");
        }

        /**
         * Filter by event timestamp. Start of the range.
         */
        public DuoUsageEventsArgs timestampFrom(Consumer<CgArgBuilder> options) {
            return $_arg("timestampFrom", options);
        }

        /**
         * Filter by event timestamp. End of the range.
         */
        public DuoUsageEventsArgs timestampTo() {
            return $_arg("timestampTo");
        }

        /**
         * Filter by event timestamp. End of the range.
         */
        public DuoUsageEventsArgs timestampTo(Consumer<CgArgBuilder> options) {
            return $_arg("timestampTo", options);
        }
    }

    /**
     * Arguments of <code>duoWorkflows</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowsArgs extends CgFieldBuilder<DuoWorkflowsArgs> {

        public DuoWorkflowsArgs $_addAllArgs() {
            $_arg("descendantsScope");
            $_arg("workflowDefinition");
            $_arg("workflowDefinitionNot");
            $_arg("status");
            $_arg("statusNot");
            $_arg("projectId");
            $_arg("projectIdNot");
            $_arg("userId");
            $_arg("userIdNot");
            $_arg("modelUsed");
            $_arg("modelUsedNot");
            $_arg("groupId");
            $_arg("createdAtFrom");
            $_arg("createdAtTo");
            $_arg("flowTypesUsedFrom");
            $_arg("flowTypesUsedTo");
            $_arg("activeDaysFrom");
            $_arg("activeDaysTo");
            return this;
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoWorkflowsArgs descendantsScope() {
            return $_arg("descendantsScope");
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoWorkflowsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection);
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public DuoWorkflowsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection, options);
        }

        /**
         * Filter by one or many flow types
         */
        public DuoWorkflowsArgs workflowDefinition() {
            return $_arg("workflowDefinition");
        }

        /**
         * Filter by one or many flow types
         */
        public DuoWorkflowsArgs workflowDefinition(Consumer<CgArgBuilder> options) {
            return $_arg("workflowDefinition", options);
        }

        /**
         * Exclude one or many flow types. Maximum is 100.
         */
        public DuoWorkflowsArgs workflowDefinitionNot() {
            return $_arg("workflowDefinitionNot");
        }

        /**
         * Exclude one or many flow types. Maximum is 100.
         */
        public DuoWorkflowsArgs workflowDefinitionNot(Consumer<CgArgBuilder> options) {
            return $_arg("workflowDefinitionNot", options);
        }

        /**
         * Filter by one or many flow statuses (created, running, finished, failed, ...)
         */
        public DuoWorkflowsArgs status() {
            return $_arg("status");
        }

        /**
         * Filter by one or many flow statuses (created, running, finished, failed, ...)
         */
        public DuoWorkflowsArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Exclude one or many flow statuses (created, running, finished, failed, ...). Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public DuoWorkflowsArgs statusNot() {
            return $_arg("statusNot");
        }

        /**
         * Exclude one or many flow statuses (created, running, finished, failed, ...). Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public DuoWorkflowsArgs statusNot(Consumer<CgArgBuilder> options) {
            return $_arg("statusNot", options);
        }

        /**
         * Filter by one or many project Global IDs
         */
        public DuoWorkflowsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Filter by one or many project Global IDs
         */
        public DuoWorkflowsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Exclude one or many project Global IDs. Flows created at namespace level are excluded as well. Maximum is 100.
         */
        public DuoWorkflowsArgs projectIdNot() {
            return $_arg("projectIdNot");
        }

        /**
         * Exclude one or many project Global IDs. Flows created at namespace level are excluded as well. Maximum is 100.
         */
        public DuoWorkflowsArgs projectIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("projectIdNot", options);
        }

        /**
         * Filter by one or many user Global IDs
         */
        public DuoWorkflowsArgs userId() {
            return $_arg("userId");
        }

        /**
         * Filter by one or many user Global IDs
         */
        public DuoWorkflowsArgs userId(Consumer<CgArgBuilder> options) {
            return $_arg("userId", options);
        }

        /**
         * Exclude one or many user Global IDs. Maximum is 100.
         */
        public DuoWorkflowsArgs userIdNot() {
            return $_arg("userIdNot");
        }

        /**
         * Exclude one or many user Global IDs. Maximum is 100.
         */
        public DuoWorkflowsArgs userIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("userIdNot", options);
        }

        /**
         * Filter by one or many models
         */
        public DuoWorkflowsArgs modelUsed() {
            return $_arg("modelUsed");
        }

        /**
         * Filter by one or many models
         */
        public DuoWorkflowsArgs modelUsed(Consumer<CgArgBuilder> options) {
            return $_arg("modelUsed", options);
        }

        /**
         * Exclude one or many models. Flows with no attributed model are stored as an empty string, so pass one to exclude them. Maximum is 100.
         */
        public DuoWorkflowsArgs modelUsedNot() {
            return $_arg("modelUsedNot");
        }

        /**
         * Exclude one or many models. Flows with no attributed model are stored as an empty string, so pass one to exclude them. Maximum is 100.
         */
        public DuoWorkflowsArgs modelUsedNot(Consumer<CgArgBuilder> options) {
            return $_arg("modelUsedNot", options);
        }

        /**
         * Filter by one or many group Global IDs, including flows from their descendants
         */
        public DuoWorkflowsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Filter by one or many group Global IDs, including flows from their descendants
         */
        public DuoWorkflowsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * Filter by flow creation timestamp. Start of the range.
         */
        public DuoWorkflowsArgs createdAtFrom() {
            return $_arg("createdAtFrom");
        }

        /**
         * Filter by flow creation timestamp. Start of the range.
         */
        public DuoWorkflowsArgs createdAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("createdAtFrom", options);
        }

        /**
         * Filter by flow creation timestamp. End of the range.
         */
        public DuoWorkflowsArgs createdAtTo() {
            return $_arg("createdAtTo");
        }

        /**
         * Filter by flow creation timestamp. End of the range.
         */
        public DuoWorkflowsArgs createdAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("createdAtTo", options);
        }

        /**
         * Filter by the number of distinct flow types the user ran in the selected period. Start of the range.
         */
        public DuoWorkflowsArgs flowTypesUsedFrom() {
            return $_arg("flowTypesUsedFrom");
        }

        /**
         * Filter by the number of distinct flow types the user ran in the selected period. Start of the range.
         */
        public DuoWorkflowsArgs flowTypesUsedFrom(Consumer<CgArgBuilder> options) {
            return $_arg("flowTypesUsedFrom", options);
        }

        /**
         * Filter by the number of distinct flow types the user ran in the selected period. End of the range.
         */
        public DuoWorkflowsArgs flowTypesUsedTo() {
            return $_arg("flowTypesUsedTo");
        }

        /**
         * Filter by the number of distinct flow types the user ran in the selected period. End of the range.
         */
        public DuoWorkflowsArgs flowTypesUsedTo(Consumer<CgArgBuilder> options) {
            return $_arg("flowTypesUsedTo", options);
        }

        /**
         * Filter by the number of distinct days the user created flows in the selected period. Start of the range.
         */
        public DuoWorkflowsArgs activeDaysFrom() {
            return $_arg("activeDaysFrom");
        }

        /**
         * Filter by the number of distinct days the user created flows in the selected period. Start of the range.
         */
        public DuoWorkflowsArgs activeDaysFrom(Consumer<CgArgBuilder> options) {
            return $_arg("activeDaysFrom", options);
        }

        /**
         * Filter by the number of distinct days the user created flows in the selected period. End of the range.
         */
        public DuoWorkflowsArgs activeDaysTo() {
            return $_arg("activeDaysTo");
        }

        /**
         * Filter by the number of distinct days the user created flows in the selected period. End of the range.
         */
        public DuoWorkflowsArgs activeDaysTo(Consumer<CgArgBuilder> options) {
            return $_arg("activeDaysTo", options);
        }
    }

    /**
     * Arguments of <code>mergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestsArgs extends CgFieldBuilder<MergeRequestsArgs> {

        public MergeRequestsArgs $_addAllArgs() {
            $_arg("descendantsScope");
            $_arg("targetBranch");
            $_arg("targetBranchNot");
            $_arg("stateId");
            $_arg("stateIdNot");
            $_arg("authorId");
            $_arg("authorIdNot");
            $_arg("createdByDuo");
            $_arg("createdAtFrom");
            $_arg("createdAtTo");
            $_arg("metricMergedAtFrom");
            $_arg("metricMergedAtTo");
            return this;
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public MergeRequestsArgs descendantsScope() {
            return $_arg("descendantsScope");
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public MergeRequestsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection);
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public MergeRequestsArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection, options);
        }

        /**
         * Filter by one or many target branches
         */
        public MergeRequestsArgs targetBranch() {
            return $_arg("targetBranch");
        }

        /**
         * Filter by one or many target branches
         */
        public MergeRequestsArgs targetBranch(Consumer<CgArgBuilder> options) {
            return $_arg("targetBranch", options);
        }

        /**
         * Exclude one or many target branches. Maximum is 100.
         */
        public MergeRequestsArgs targetBranchNot() {
            return $_arg("targetBranchNot");
        }

        /**
         * Exclude one or many target branches. Maximum is 100.
         */
        public MergeRequestsArgs targetBranchNot(Consumer<CgArgBuilder> options) {
            return $_arg("targetBranchNot", options);
        }

        /**
         * Filter by one or many states (opened, closed, merged, locked)
         */
        public MergeRequestsArgs stateId() {
            return $_arg("stateId");
        }

        /**
         * Filter by one or many states (opened, closed, merged, locked)
         */
        public MergeRequestsArgs stateId(Consumer<CgArgBuilder> options) {
            return $_arg("stateId", options);
        }

        /**
         * Exclude one or many states (opened, closed, merged, locked). Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public MergeRequestsArgs stateIdNot() {
            return $_arg("stateIdNot");
        }

        /**
         * Exclude one or many states (opened, closed, merged, locked). Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public MergeRequestsArgs stateIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("stateIdNot", options);
        }

        /**
         * Filter by one or many author Global IDs
         */
        public MergeRequestsArgs authorId() {
            return $_arg("authorId");
        }

        /**
         * Filter by one or many author Global IDs
         */
        public MergeRequestsArgs authorId(Consumer<CgArgBuilder> options) {
            return $_arg("authorId", options);
        }

        /**
         * Exclude one or many author Global IDs. Merge requests with no author are excluded as well. Maximum is 100.
         */
        public MergeRequestsArgs authorIdNot() {
            return $_arg("authorIdNot");
        }

        /**
         * Exclude one or many author Global IDs. Merge requests with no author are excluded as well. Maximum is 100.
         */
        public MergeRequestsArgs authorIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("authorIdNot", options);
        }

        /**
         * Filter by whether the merge request was created by a GitLab Duo Agent Platform session
         */
        public MergeRequestsArgs createdByDuo() {
            return $_arg("createdByDuo");
        }

        /**
         * Filter by whether the merge request was created by a GitLab Duo Agent Platform session
         */
        public MergeRequestsArgs createdByDuo(Consumer<CgArgBuilder> options) {
            return $_arg("createdByDuo", options);
        }

        /**
         * Filter by merge request creation timestamp. Start of the range.
         */
        public MergeRequestsArgs createdAtFrom() {
            return $_arg("createdAtFrom");
        }

        /**
         * Filter by merge request creation timestamp. Start of the range.
         */
        public MergeRequestsArgs createdAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("createdAtFrom", options);
        }

        /**
         * Filter by merge request creation timestamp. End of the range.
         */
        public MergeRequestsArgs createdAtTo() {
            return $_arg("createdAtTo");
        }

        /**
         * Filter by merge request creation timestamp. End of the range.
         */
        public MergeRequestsArgs createdAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("createdAtTo", options);
        }

        /**
         * Filter by merge timestamp. Start of the range.
         */
        public MergeRequestsArgs metricMergedAtFrom() {
            return $_arg("metricMergedAtFrom");
        }

        /**
         * Filter by merge timestamp. Start of the range.
         */
        public MergeRequestsArgs metricMergedAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("metricMergedAtFrom", options);
        }

        /**
         * Filter by merge timestamp. End of the range.
         */
        public MergeRequestsArgs metricMergedAtTo() {
            return $_arg("metricMergedAtTo");
        }

        /**
         * Filter by merge timestamp. End of the range.
         */
        public MergeRequestsArgs metricMergedAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("metricMergedAtTo", options);
        }
    }

    /**
     * Arguments of <code>pipelines</code>. The required ones are always parameters of the method.
     */
    public static class PipelinesArgs extends CgFieldBuilder<PipelinesArgs> {

        public PipelinesArgs $_addAllArgs() {
            $_arg("descendantsScope");
            $_arg("status");
            $_arg("statusNot");
            $_arg("source");
            $_arg("sourceNot");
            $_arg("ref");
            $_arg("refNot");
            $_arg("userId");
            $_arg("userIdNot");
            $_arg("startedAtFrom");
            $_arg("startedAtTo");
            $_arg("finishedAtFrom");
            $_arg("finishedAtTo");
            return this;
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public PipelinesArgs descendantsScope() {
            return $_arg("descendantsScope");
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public PipelinesArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection);
        }

        /**
         * Child groups and projects to aggregate data for. Not supported at project level.
         */
        public PipelinesArgs descendantsScope(Consumer<AggregationScopeInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("descendantsScope", new AggregationScopeInputCgBuilder(), selection, options);
        }

        /**
         * Filter by one or many pipeline statuses
         */
        public PipelinesArgs status() {
            return $_arg("status");
        }

        /**
         * Filter by one or many pipeline statuses
         */
        public PipelinesArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Exclude one or many pipeline statuses. Maximum is 100.
         */
        public PipelinesArgs statusNot() {
            return $_arg("statusNot");
        }

        /**
         * Exclude one or many pipeline statuses. Maximum is 100.
         */
        public PipelinesArgs statusNot(Consumer<CgArgBuilder> options) {
            return $_arg("statusNot", options);
        }

        /**
         * Filter by one or many pipeline sources
         */
        public PipelinesArgs source() {
            return $_arg("source");
        }

        /**
         * Filter by one or many pipeline sources
         */
        public PipelinesArgs source(Consumer<CgArgBuilder> options) {
            return $_arg("source", options);
        }

        /**
         * Exclude one or many pipeline sources. Pipelines with no source are excluded as well. Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public PipelinesArgs sourceNot() {
            return $_arg("sourceNot");
        }

        /**
         * Exclude one or many pipeline sources. Pipelines with no source are excluded as well. Unrecognized values are ignored, so a list with none recognized excludes nothing. Maximum is 100.
         */
        public PipelinesArgs sourceNot(Consumer<CgArgBuilder> options) {
            return $_arg("sourceNot", options);
        }

        /**
         * Filter by one or many pipeline refs
         */
        public PipelinesArgs ref() {
            return $_arg("ref");
        }

        /**
         * Filter by one or many pipeline refs
         */
        public PipelinesArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Exclude one or many pipeline refs. Pipelines with no ref are excluded as well. Maximum is 100.
         */
        public PipelinesArgs refNot() {
            return $_arg("refNot");
        }

        /**
         * Exclude one or many pipeline refs. Pipelines with no ref are excluded as well. Maximum is 100.
         */
        public PipelinesArgs refNot(Consumer<CgArgBuilder> options) {
            return $_arg("refNot", options);
        }

        /**
         * Filter by one or many user Global IDs
         */
        public PipelinesArgs userId() {
            return $_arg("userId");
        }

        /**
         * Filter by one or many user Global IDs
         */
        public PipelinesArgs userId(Consumer<CgArgBuilder> options) {
            return $_arg("userId", options);
        }

        /**
         * Exclude one or many user Global IDs. Pipelines with no triggering user are excluded as well. Maximum is 100.
         */
        public PipelinesArgs userIdNot() {
            return $_arg("userIdNot");
        }

        /**
         * Exclude one or many user Global IDs. Pipelines with no triggering user are excluded as well. Maximum is 100.
         */
        public PipelinesArgs userIdNot(Consumer<CgArgBuilder> options) {
            return $_arg("userIdNot", options);
        }

        /**
         * Filter by pipeline start timestamp. Start of the range.
         */
        public PipelinesArgs startedAtFrom() {
            return $_arg("startedAtFrom");
        }

        /**
         * Filter by pipeline start timestamp. Start of the range.
         */
        public PipelinesArgs startedAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("startedAtFrom", options);
        }

        /**
         * Filter by pipeline start timestamp. End of the range.
         */
        public PipelinesArgs startedAtTo() {
            return $_arg("startedAtTo");
        }

        /**
         * Filter by pipeline start timestamp. End of the range.
         */
        public PipelinesArgs startedAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("startedAtTo", options);
        }

        /**
         * Filter by pipeline finish timestamp. Start of the range.
         */
        public PipelinesArgs finishedAtFrom() {
            return $_arg("finishedAtFrom");
        }

        /**
         * Filter by pipeline finish timestamp. Start of the range.
         */
        public PipelinesArgs finishedAtFrom(Consumer<CgArgBuilder> options) {
            return $_arg("finishedAtFrom", options);
        }

        /**
         * Filter by pipeline finish timestamp. End of the range.
         */
        public PipelinesArgs finishedAtTo() {
            return $_arg("finishedAtTo");
        }

        /**
         * Filter by pipeline finish timestamp. End of the range.
         */
        public PipelinesArgs finishedAtTo(Consumer<CgArgBuilder> options) {
            return $_arg("finishedAtTo", options);
        }
    }
}
