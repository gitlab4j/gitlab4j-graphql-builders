package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the metrics of the last run virtual registry cleanup policy of an upstream
 */
public class CleanupPolicyLastRunUpstreamMetricsCgBuilder extends CgTypeBuilder<CleanupPolicyLastRunUpstreamMetricsCgBuilder> {

    public CleanupPolicyLastRunUpstreamMetricsCgBuilder() {
        super("CleanupPolicyLastRunUpstreamMetrics");
    }

    /**
     * Number of entries deleted. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunUpstreamMetricsCgBuilder deletedEntriesCount() {
        return $_field("deletedEntriesCount");
    }

    /**
     * Number of entries deleted. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunUpstreamMetricsCgBuilder deletedEntriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletedEntriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size in bytes of data deleted. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunUpstreamMetricsCgBuilder deletedSize() {
        return $_field("deletedSize");
    }

    /**
     * Size in bytes of data deleted. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunUpstreamMetricsCgBuilder deletedSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletedSize", new CgFieldBuilder.WithoutArgs(), options);
    }
}
