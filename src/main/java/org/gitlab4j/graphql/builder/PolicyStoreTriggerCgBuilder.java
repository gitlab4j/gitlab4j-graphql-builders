package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Trigger available when creating a policy in the policy store.
 */
public class PolicyStoreTriggerCgBuilder extends CgTypeBuilder<PolicyStoreTriggerCgBuilder> {

    public PolicyStoreTriggerCgBuilder() {
        super("PolicyStoreTrigger");
    }

    /**
     * Roles available for the trigger type. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreTriggerCgBuilder availableRoles(Consumer<PolicyStoreRoleCgBuilder> selection) {
        return $_field("availableRoles", new PolicyStoreRoleCgBuilder(), selection);
    }

    /**
     * Roles available for the trigger type. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreTriggerCgBuilder availableRoles(PolicyStoreRoleCgBuilder selection) {
        return $_field("availableRoles", selection);
    }

    /**
     * Roles available for the trigger type. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreTriggerCgBuilder availableRoles(Consumer<PolicyStoreRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableRoles", new PolicyStoreRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Roles available for the trigger type. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreTriggerCgBuilder availableRoles(PolicyStoreRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableRoles", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreTriggerCgBuilder id() {
        return $_field("id");
    }

    /**
     * Identifier of the trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreTriggerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreTriggerCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreTriggerCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
