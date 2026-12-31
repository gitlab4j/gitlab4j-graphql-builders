package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated security posture counters for a namespace.
 */
public class SecurityPostureCountersCgBuilder extends CgTypeBuilder<SecurityPostureCountersCgBuilder> {

    public SecurityPostureCountersCgBuilder() {
        super("SecurityPostureCounters");
    }

    /**
     * Total number of unarchived projects in the namespace. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder total() {
        return $_field("total");
    }

    /**
     * Total number of unarchived projects in the namespace. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder total(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unarchived projects with at least one failed scan. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder withFailures() {
        return $_field("withFailures");
    }

    /**
     * Number of unarchived projects with at least one failed scan. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder withFailures(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("withFailures", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unarchived projects with at least one security scanner configured. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder withScanners() {
        return $_field("withScanners");
    }

    /**
     * Number of unarchived projects with at least one security scanner configured. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder withScanners(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("withScanners", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unarchived projects with at least one stale scan. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder withStale() {
        return $_field("withStale");
    }

    /**
     * Number of unarchived projects with at least one stale scan. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder withStale(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("withStale", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of unarchived projects in the group with at least one triage and remediation trigger enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder withTriageCoverage() {
        return $_field("withTriageCoverage");
    }

    /**
     * Count of unarchived projects in the group with at least one triage and remediation trigger enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityPostureCountersCgBuilder withTriageCoverage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("withTriageCoverage", new CgFieldBuilder.WithoutArgs(), options);
    }
}
