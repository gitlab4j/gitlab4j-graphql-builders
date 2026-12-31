package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Secrets Manager entitlement for a top-level group, or for the instance on GitLab Self-Managed.
 */
public class SecretsManagerEntitlementCgBuilder extends CgTypeBuilder<SecretsManagerEntitlementCgBuilder> {

    public SecretsManagerEntitlementCgBuilder() {
        super("SecretsManagerEntitlement");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecretsManagerEntitlementCgBuilder $_addAllFields() {
        $_field("gracePeriodEndDate");
        return this;
    }

    /**
     * Indicates whether the free-beta program has ended for the namespace. Set only when state is TRIAL_ELIGIBLE; null otherwise. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder betaProgramEnded() {
        return $_field("betaProgramEnded");
    }

    /**
     * Indicates whether the free-beta program has ended for the namespace. Set only when state is TRIAL_ELIGIBLE; null otherwise. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder betaProgramEnded(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("betaProgramEnded", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the namespace joined Secrets Manager during the free beta and keeps beta access until the beta program ends. True only when state is TRIAL_ELIGIBLE or INELIGIBLE; false or null otherwise. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder betaWindowEligible() {
        return $_field("betaWindowEligible");
    }

    /**
     * Indicates whether the namespace joined Secrets Manager during the free beta and keeps beta access until the beta program ends. True only when state is TRIAL_ELIGIBLE or INELIGIBLE; false or null otherwise. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder betaWindowEligible(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("betaWindowEligible", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the entitlement is blocked; null when state is not BLOCKED. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder blockedReason() {
        return $_field("blockedReason");
    }

    /**
     * Reason the entitlement is blocked; null when state is not BLOCKED. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder blockedReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of trial credits remaining. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder creditsRemaining() {
        return $_field("creditsRemaining");
    }

    /**
     * Number of trial credits remaining. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder creditsRemaining(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsRemaining", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Initial trial credit allocation for the current trial period. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder creditsTotal() {
        return $_field("creditsTotal");
    }

    /**
     * Initial trial credit allocation for the current trial period. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder creditsTotal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsTotal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last day of the read-only grace period, inclusive. Set only when blockedReason is GRACE; null otherwise.
     */
    public SecretsManagerEntitlementCgBuilder gracePeriodEndDate() {
        return $_field("gracePeriodEndDate");
    }

    /**
     * Last day of the read-only grace period, inclusive. Set only when blockedReason is GRACE; null otherwise.
     */
    public SecretsManagerEntitlementCgBuilder gracePeriodEndDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gracePeriodEndDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the offline license is a GitLab Flex license, whose usage consumes GitLab Credits. Null unless state is OFFLINE_PAID. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder offlineFlexLicense() {
        return $_field("offlineFlexLicense");
    }

    /**
     * Indicates whether the offline license is a GitLab Flex license, whose usage consumes GitLab Credits. Null unless state is OFFLINE_PAID. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder offlineFlexLicense(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("offlineFlexLicense", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the instance license is not an online cloud license, so no Secrets Manager trial can be started. Null on GitLab.com. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder offlineLicense() {
        return $_field("offlineLicense");
    }

    /**
     * Indicates whether the instance license is not an online cloud license, so no Secrets Manager trial can be started. Null on GitLab.com. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder offlineLicense(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("offlineLicense", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether on-demand purchasing is enabled for the namespace. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder onDemandEnabled() {
        return $_field("onDemandEnabled");
    }

    /**
     * Indicates whether on-demand purchasing is enabled for the namespace. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder onDemandEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("onDemandEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resolved entitlement state. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder state() {
        return $_field("state");
    }

    /**
     * Resolved entitlement state. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the Secrets Manager trial expires. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder trialExpiresAt() {
        return $_field("trialExpiresAt");
    }

    /**
     * Timestamp when the Secrets Manager trial expires. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder trialExpiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trialExpiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the Secrets Manager trial started. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder trialStartedAt() {
        return $_field("trialStartedAt");
    }

    /**
     * Timestamp when the Secrets Manager trial started. Introduced in GitLab 19.2: Status: Experiment.
     */
    public SecretsManagerEntitlementCgBuilder trialStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trialStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
