package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Configuration for the SAST false positive detection trigger of a triage and remediation scan profile.
 */
public class SecurityScanProfileSastFalsePositiveInputCgBuilder extends CgInputBuilder<SecurityScanProfileSastFalsePositiveInputCgBuilder> {

    public SecurityScanProfileSastFalsePositiveInputCgBuilder() {
        super("SecurityScanProfileSastFalsePositiveInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileSastFalsePositiveInputCgBuilder $_addAllFields() {
        $_field("severityLevel");
        $_field("cweClasses");
        $_field("runMode");
        return this;
    }

    /**
     * Minimum vulnerability severity that triggers false positive detection. Findings below this threshold are skipped. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastFalsePositiveInputCgBuilder severityLevel() {
        return $_field("severityLevel");
    }

    /**
     * Minimum vulnerability severity that triggers false positive detection. Findings below this threshold are skipped. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastFalsePositiveInputCgBuilder severityLevel(Consumer<CgInputFieldBuilder> options) {
        return $_field("severityLevel", options);
    }

    /**
     * CWE identifiers to restrict false positive detection to. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastFalsePositiveInputCgBuilder cweClasses() {
        return $_field("cweClasses");
    }

    /**
     * CWE identifiers to restrict false positive detection to. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastFalsePositiveInputCgBuilder cweClasses(Consumer<CgInputFieldBuilder> options) {
        return $_field("cweClasses", options);
    }

    /**
     * Whether false positive detection runs automatically or only when triggered by a user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastFalsePositiveInputCgBuilder runMode() {
        return $_field("runMode");
    }

    /**
     * Whether false positive detection runs automatically or only when triggered by a user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastFalsePositiveInputCgBuilder runMode(Consumer<CgInputFieldBuilder> options) {
        return $_field("runMode", options);
    }
}
