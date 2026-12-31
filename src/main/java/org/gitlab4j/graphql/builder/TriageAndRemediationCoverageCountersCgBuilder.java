package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Triage and remediation coverage counters for a namespace, for a given trigger type.
 */
public class TriageAndRemediationCoverageCountersCgBuilder extends CgTypeBuilder<TriageAndRemediationCoverageCountersCgBuilder> {

    public TriageAndRemediationCoverageCountersCgBuilder() {
        super("TriageAndRemediationCoverageCounters");
    }

    /**
     * Count of unarchived projects in the group where the trigger type is attached and set to automatic. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCoverageCountersCgBuilder autoCount() {
        return $_field("autoCount");
    }

    /**
     * Count of unarchived projects in the group where the trigger type is attached and set to automatic. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCoverageCountersCgBuilder autoCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of unarchived projects in the group where the trigger type is attached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCoverageCountersCgBuilder enabledCount() {
        return $_field("enabledCount");
    }

    /**
     * Count of unarchived projects in the group where the trigger type is attached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCoverageCountersCgBuilder enabledCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
