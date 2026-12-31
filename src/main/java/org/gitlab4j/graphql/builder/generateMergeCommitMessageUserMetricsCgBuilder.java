package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Generate Merge Commit Message user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class generateMergeCommitMessageUserMetricsCgBuilder extends CgTypeBuilder<generateMergeCommitMessageUserMetricsCgBuilder> {

    public generateMergeCommitMessageUserMetricsCgBuilder() {
        super("generateMergeCommitMessageUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public generateMergeCommitMessageUserMetricsCgBuilder $_addAllFields() {
        $_field("generateMergeCommitMessageEventCount");
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Total count of `generate_merge_commit_message` event.
     */
    public generateMergeCommitMessageUserMetricsCgBuilder generateMergeCommitMessageEventCount() {
        return $_field("generateMergeCommitMessageEventCount");
    }

    /**
     * Total count of `generate_merge_commit_message` event.
     */
    public generateMergeCommitMessageUserMetricsCgBuilder generateMergeCommitMessageEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generateMergeCommitMessageEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Generate Merge Commit Message activity for the user.
     */
    public generateMergeCommitMessageUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Generate Merge Commit Message activity for the user.
     */
    public generateMergeCommitMessageUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Generate Merge Commit Message events for the user.
     */
    public generateMergeCommitMessageUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Generate Merge Commit Message events for the user.
     */
    public generateMergeCommitMessageUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
