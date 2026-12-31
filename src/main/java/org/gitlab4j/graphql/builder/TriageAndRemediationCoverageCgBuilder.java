package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Triage and remediation capability coverage for a project.
 */
public class TriageAndRemediationCoverageCgBuilder extends CgTypeBuilder<TriageAndRemediationCoverageCgBuilder> {

    public TriageAndRemediationCoverageCgBuilder() {
        super("TriageAndRemediationCoverage");
    }

    /**
     * Triage and remediation capabilities and their coverage state, one entry per trigger type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCoverageCgBuilder capabilities(Consumer<TriageAndRemediationCapabilityCgBuilder> selection) {
        return $_field("capabilities", new TriageAndRemediationCapabilityCgBuilder(), selection);
    }

    /**
     * Triage and remediation capabilities and their coverage state, one entry per trigger type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCoverageCgBuilder capabilities(TriageAndRemediationCapabilityCgBuilder selection) {
        return $_field("capabilities", selection);
    }

    /**
     * Triage and remediation capabilities and their coverage state, one entry per trigger type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCoverageCgBuilder capabilities(Consumer<TriageAndRemediationCapabilityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("capabilities", new TriageAndRemediationCapabilityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Triage and remediation capabilities and their coverage state, one entry per trigger type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public TriageAndRemediationCoverageCgBuilder capabilities(TriageAndRemediationCapabilityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("capabilities", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
