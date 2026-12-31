package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * A trigger, with optional configuration, for a scan profile.
 */
public class SecurityScanProfileTriggerInputCgBuilder extends CgInputBuilder<SecurityScanProfileTriggerInputCgBuilder> {

    public SecurityScanProfileTriggerInputCgBuilder() {
        super("SecurityScanProfileTriggerInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileTriggerInputCgBuilder $_addAllFields() {
        $_field("triggerType");
        $_field("configuration");
        return this;
    }

    /**
     * Type of the trigger.
     */
    public SecurityScanProfileTriggerInputCgBuilder triggerType() {
        return $_field("triggerType");
    }

    /**
     * Type of the trigger.
     */
    public SecurityScanProfileTriggerInputCgBuilder triggerType(Consumer<CgInputFieldBuilder> options) {
        return $_field("triggerType", options);
    }

    /**
     * Configuration attached to the trigger. When set, exactly one member must be present and it must match the scan profile type. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileTriggerInputCgBuilder configuration() {
        return $_field("configuration");
    }

    /**
     * Configuration attached to the trigger. When set, exactly one member must be present and it must match the scan profile type. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileTriggerInputCgBuilder configuration(Consumer<SecurityScanProfileConfigurationInputCgBuilder> selection) {
        return $_field("configuration", new SecurityScanProfileConfigurationInputCgBuilder(), selection);
    }

    /**
     * Configuration attached to the trigger. When set, exactly one member must be present and it must match the scan profile type. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileTriggerInputCgBuilder configuration(Consumer<SecurityScanProfileConfigurationInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("configuration", new SecurityScanProfileConfigurationInputCgBuilder(), selection, options);
    }
}
