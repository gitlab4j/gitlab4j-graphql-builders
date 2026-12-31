package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A triage and remediation capability and its coverage state for a project.
 */
public class TriageAndRemediationCapabilityCgBuilder extends CgTypeBuilder<TriageAndRemediationCapabilityCgBuilder> {

    public TriageAndRemediationCapabilityCgBuilder() {
        super("TriageAndRemediationCapability");
    }

    /**
     * Indicates the capability is attached to the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCapabilityCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates the capability is attached to the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCapabilityCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Run mode for the capability. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCapabilityCgBuilder runMode() {
        return $_field("runMode");
    }

    /**
     * Run mode for the capability. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCapabilityCgBuilder runMode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runMode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger type the capability applies to. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCapabilityCgBuilder triggerType() {
        return $_field("triggerType");
    }

    /**
     * Trigger type the capability applies to. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCapabilityCgBuilder triggerType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
