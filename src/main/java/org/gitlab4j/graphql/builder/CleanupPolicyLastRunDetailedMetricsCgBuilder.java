package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the metrics of the last run virtual registry cleanup policy
 */
public class CleanupPolicyLastRunDetailedMetricsCgBuilder extends CgTypeBuilder<CleanupPolicyLastRunDetailedMetricsCgBuilder> {

    public CleanupPolicyLastRunDetailedMetricsCgBuilder() {
        super("CleanupPolicyLastRunDetailedMetrics");
    }

    /**
     * Last run detail metrics of container. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunDetailedMetricsCgBuilder container(Consumer<CleanupPolicyLastRunUpstreamMetricsCgBuilder> selection) {
        return $_field("container", new CleanupPolicyLastRunUpstreamMetricsCgBuilder(), selection);
    }

    /**
     * Last run detail metrics of container. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunDetailedMetricsCgBuilder container(CleanupPolicyLastRunUpstreamMetricsCgBuilder selection) {
        return $_field("container", selection);
    }

    /**
     * Last run detail metrics of container. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunDetailedMetricsCgBuilder container(Consumer<CleanupPolicyLastRunUpstreamMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("container", new CleanupPolicyLastRunUpstreamMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last run detail metrics of container. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunDetailedMetricsCgBuilder container(CleanupPolicyLastRunUpstreamMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("container", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last run detail metrics of maven. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunDetailedMetricsCgBuilder maven(Consumer<CleanupPolicyLastRunUpstreamMetricsCgBuilder> selection) {
        return $_field("maven", new CleanupPolicyLastRunUpstreamMetricsCgBuilder(), selection);
    }

    /**
     * Last run detail metrics of maven. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunDetailedMetricsCgBuilder maven(CleanupPolicyLastRunUpstreamMetricsCgBuilder selection) {
        return $_field("maven", selection);
    }

    /**
     * Last run detail metrics of maven. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunDetailedMetricsCgBuilder maven(Consumer<CleanupPolicyLastRunUpstreamMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maven", new CleanupPolicyLastRunUpstreamMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last run detail metrics of maven. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CleanupPolicyLastRunDetailedMetricsCgBuilder maven(CleanupPolicyLastRunUpstreamMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maven", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
