package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the approval settings of merge request overridden by a policy.
 */
public class PolicyApprovalSettingsOverrideCgBuilder extends CgTypeBuilder<PolicyApprovalSettingsOverrideCgBuilder> {

    public PolicyApprovalSettingsOverrideCgBuilder() {
        super("PolicyApprovalSettingsOverride");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyApprovalSettingsOverrideCgBuilder $_addAllFields() {
        $_field("settings");
        return this;
    }

    /**
     * Path to edit the policy. Introduced in GitLab 17.8: Status: Experiment.
     */
    public PolicyApprovalSettingsOverrideCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Path to edit the policy. Introduced in GitLab 17.8: Status: Experiment.
     */
    public PolicyApprovalSettingsOverrideCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy name. Introduced in GitLab 17.8: Status: Experiment.
     */
    public PolicyApprovalSettingsOverrideCgBuilder name() {
        return $_field("name");
    }

    /**
     * Policy name. Introduced in GitLab 17.8: Status: Experiment.
     */
    public PolicyApprovalSettingsOverrideCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overridden project approval settings.
     */
    public PolicyApprovalSettingsOverrideCgBuilder settings() {
        return $_field("settings");
    }

    /**
     * Overridden project approval settings.
     */
    public PolicyApprovalSettingsOverrideCgBuilder settings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("settings", new CgFieldBuilder.WithoutArgs(), options);
    }
}
