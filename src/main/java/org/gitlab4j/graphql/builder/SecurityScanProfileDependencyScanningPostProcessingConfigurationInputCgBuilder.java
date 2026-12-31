package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Configuration for a dependency scanning post-processing scan profile.
 */
public class SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder extends CgInputBuilder<SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder> {

    public SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder() {
        super("SecurityScanProfileDependencyScanningPostProcessingConfigurationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder $_addAllFields() {
        $_field("autoRemediation");
        return this;
    }

    /**
     * Auto-remediation configuration. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder autoRemediation() {
        return $_field("autoRemediation");
    }

    /**
     * Auto-remediation configuration. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder autoRemediation(Consumer<SecurityScanProfileAutoRemediationInputCgBuilder> selection) {
        return $_field("autoRemediation", new SecurityScanProfileAutoRemediationInputCgBuilder(), selection);
    }

    /**
     * Auto-remediation configuration. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder autoRemediation(Consumer<SecurityScanProfileAutoRemediationInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("autoRemediation", new SecurityScanProfileAutoRemediationInputCgBuilder(), selection, options);
    }
}
