package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamStageCgBuilder extends CgTypeBuilder<ValueStreamStageCgBuilder> {

    public ValueStreamStageCgBuilder() {
        super("ValueStreamStage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ValueStreamStageCgBuilder $_addAllFields() {
        $_field("custom");
        $_field("endEventHtmlDescription");
        $_field("endEventIdentifier");
        $_field("hidden");
        $_field("id");
        $_field("name");
        $_field("startEventHtmlDescription");
        $_field("startEventIdentifier");
        return this;
    }

    /**
     * Whether the stage is customized.
     */
    public ValueStreamStageCgBuilder custom() {
        return $_field("custom");
    }

    /**
     * Whether the stage is customized.
     */
    public ValueStreamStageCgBuilder custom(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("custom", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML description of the end event.
     */
    public ValueStreamStageCgBuilder endEventHtmlDescription() {
        return $_field("endEventHtmlDescription");
    }

    /**
     * HTML description of the end event.
     */
    public ValueStreamStageCgBuilder endEventHtmlDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endEventHtmlDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * End event identifier.
     */
    public ValueStreamStageCgBuilder endEventIdentifier() {
        return $_field("endEventIdentifier");
    }

    /**
     * End event identifier.
     */
    public ValueStreamStageCgBuilder endEventIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endEventIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label associated with end event.
     */
    public ValueStreamStageCgBuilder endEventLabel(Consumer<LabelCgBuilder> selection) {
        return $_field("endEventLabel", new LabelCgBuilder(), selection);
    }

    /**
     * Label associated with end event.
     */
    public ValueStreamStageCgBuilder endEventLabel(LabelCgBuilder selection) {
        return $_field("endEventLabel", selection);
    }

    /**
     * Label associated with end event.
     */
    public ValueStreamStageCgBuilder endEventLabel(Consumer<LabelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endEventLabel", new LabelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label associated with end event.
     */
    public ValueStreamStageCgBuilder endEventLabel(LabelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endEventLabel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the stage is hidden.
     */
    public ValueStreamStageCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Whether the stage is hidden.
     */
    public ValueStreamStageCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the value stream.
     */
    public ValueStreamStageCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the value stream.
     */
    public ValueStreamStageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated metrics for the given stage
     */
    public ValueStreamStageCgBuilder metrics(Consumer<ValueStreamStageMetricsCgBuilder> selection) {
        return $_field("metrics", new ValueStreamStageMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated metrics for the given stage
     */
    public ValueStreamStageCgBuilder metrics(ValueStreamStageMetricsCgBuilder selection) {
        return $_field("metrics", selection);
    }

    /**
     * Aggregated metrics for the given stage
     */
    public ValueStreamStageCgBuilder metrics(Consumer<ValueStreamStageMetricsCgBuilder> selection, Consumer<MetricsArgs> options) {
        return $_field("metrics", new ValueStreamStageMetricsCgBuilder(), selection, new MetricsArgs(), options);
    }

    /**
     * Aggregated metrics for the given stage
     */
    public ValueStreamStageCgBuilder metrics(ValueStreamStageMetricsCgBuilder selection, Consumer<MetricsArgs> options) {
        return $_field("metrics", selection, new MetricsArgs(), options);
    }

    /**
     * Name of the stage.
     */
    public ValueStreamStageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the stage.
     */
    public ValueStreamStageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML description of the start event.
     */
    public ValueStreamStageCgBuilder startEventHtmlDescription() {
        return $_field("startEventHtmlDescription");
    }

    /**
     * HTML description of the start event.
     */
    public ValueStreamStageCgBuilder startEventHtmlDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startEventHtmlDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start event identifier.
     */
    public ValueStreamStageCgBuilder startEventIdentifier() {
        return $_field("startEventIdentifier");
    }

    /**
     * Start event identifier.
     */
    public ValueStreamStageCgBuilder startEventIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startEventIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label associated with start event.
     */
    public ValueStreamStageCgBuilder startEventLabel(Consumer<LabelCgBuilder> selection) {
        return $_field("startEventLabel", new LabelCgBuilder(), selection);
    }

    /**
     * Label associated with start event.
     */
    public ValueStreamStageCgBuilder startEventLabel(LabelCgBuilder selection) {
        return $_field("startEventLabel", selection);
    }

    /**
     * Label associated with start event.
     */
    public ValueStreamStageCgBuilder startEventLabel(Consumer<LabelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startEventLabel", new LabelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label associated with start event.
     */
    public ValueStreamStageCgBuilder startEventLabel(LabelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startEventLabel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>metrics</code>. The required ones are always parameters of the method.
     */
    public static class MetricsArgs extends CgFieldBuilder<MetricsArgs> {

        public MetricsArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("assigneeUsernames");
            $_arg("authorUsername");
            $_arg("milestoneTitle");
            $_arg("labelNames");
            $_arg("epicId");
            $_arg("iterationId");
            $_arg("weight");
            $_arg("myReactionEmoji");
            $_arg("not");
            $_arg("projectIds");
            return this;
        }

        /**
         * Aggregation timeframe. Filters the issue or the merge request creation time for FOSS projects, and the end event timestamp for licensed projects or groups.
         */
        public MetricsArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * Aggregation timeframe. Filters the issue or the merge request creation time for FOSS projects, and the end event timestamp for licensed projects or groups.
         */
        public MetricsArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * Aggregation timeframe. Filters the issue or the merge request creation time for FOSS projects, and the end event timestamp for licensed projects or groups.
         */
        public MetricsArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
        }

        /**
         * Usernames of users assigned to the issue or the merge request.
         */
        public MetricsArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the issue or the merge request.
         */
        public MetricsArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Username of the author of the issue or the merge request.
         */
        public MetricsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the issue or the merge request.
         */
        public MetricsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Milestone applied to the issue or the merge request.
         */
        public MetricsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the issue or the merge request.
         */
        public MetricsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Labels applied to the issue or the merge request.
         */
        public MetricsArgs labelNames() {
            return $_arg("labelNames");
        }

        /**
         * Labels applied to the issue or the merge request.
         */
        public MetricsArgs labelNames(Consumer<CgArgBuilder> options) {
            return $_arg("labelNames", options);
        }

        /**
         * ID of an epic associated with the issues.               Using the filter is not supported for stages based on merge requests.
         */
        public MetricsArgs epicId() {
            return $_arg("epicId");
        }

        /**
         * ID of an epic associated with the issues.               Using the filter is not supported for stages based on merge requests.
         */
        public MetricsArgs epicId(Consumer<CgArgBuilder> options) {
            return $_arg("epicId", options);
        }

        /**
         * ID of an iteration associated with the issues.               Using the filter is not supported for stages based on merge requests.
         */
        public MetricsArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * ID of an iteration associated with the issues.               Using the filter is not supported for stages based on merge requests.
         */
        public MetricsArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Weight applied to the issue.               Using the filter is not supported for stages based on merge requests.
         */
        public MetricsArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the issue.               Using the filter is not supported for stages based on merge requests.
         */
        public MetricsArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public MetricsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public MetricsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Argument used for adding negated filters.
         */
        public MetricsArgs not() {
            return $_arg("not");
        }

        /**
         * Argument used for adding negated filters.
         */
        public MetricsArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection);
        }

        /**
         * Argument used for adding negated filters.
         */
        public MetricsArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter for projects. Only available for group value streams.
         */
        public MetricsArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Filter for projects. Only available for group value streams.
         */
        public MetricsArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }
    }
}
