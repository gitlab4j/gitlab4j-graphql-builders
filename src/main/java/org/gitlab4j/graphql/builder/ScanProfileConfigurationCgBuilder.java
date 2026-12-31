package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Effective configuration for a scan profile trigger, resolved by scan type, and by trigger type for triage and remediation profiles.
 */
public class ScanProfileConfigurationCgBuilder extends CgTypeBuilder<ScanProfileConfigurationCgBuilder> {

    public ScanProfileConfigurationCgBuilder() {
        super("ScanProfileConfiguration");
    }

    public ScanProfileConfigurationCgBuilder $_onAutoRemediationConfiguration(Consumer<AutoRemediationConfigurationCgBuilder> selection) {
        return $_on(new AutoRemediationConfigurationCgBuilder(), selection);
    }

    public ScanProfileConfigurationCgBuilder $_onAutoRemediationConfiguration(AutoRemediationConfigurationCgBuilder selection) {
        return $_on(selection);
    }

    public ScanProfileConfigurationCgBuilder $_onDependencyScanningConfiguration(Consumer<DependencyScanningConfigurationCgBuilder> selection) {
        return $_on(new DependencyScanningConfigurationCgBuilder(), selection);
    }

    public ScanProfileConfigurationCgBuilder $_onDependencyScanningConfiguration(DependencyScanningConfigurationCgBuilder selection) {
        return $_on(selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSastConfiguration(Consumer<SastConfigurationCgBuilder> selection) {
        return $_on(new SastConfigurationCgBuilder(), selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSastConfiguration(SastConfigurationCgBuilder selection) {
        return $_on(selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSastFalsePositiveConfiguration(Consumer<SastFalsePositiveConfigurationCgBuilder> selection) {
        return $_on(new SastFalsePositiveConfigurationCgBuilder(), selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSastFalsePositiveConfiguration(SastFalsePositiveConfigurationCgBuilder selection) {
        return $_on(selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSastVulnerabilityResolutionConfiguration(Consumer<SastVulnerabilityResolutionConfigurationCgBuilder> selection) {
        return $_on(new SastVulnerabilityResolutionConfigurationCgBuilder(), selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSastVulnerabilityResolutionConfiguration(SastVulnerabilityResolutionConfigurationCgBuilder selection) {
        return $_on(selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSecretDetectionConfiguration(Consumer<SecretDetectionConfigurationCgBuilder> selection) {
        return $_on(new SecretDetectionConfigurationCgBuilder(), selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSecretDetectionConfiguration(SecretDetectionConfigurationCgBuilder selection) {
        return $_on(selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSecretDetectionFalsePositiveConfiguration(Consumer<SecretDetectionFalsePositiveConfigurationCgBuilder> selection) {
        return $_on(new SecretDetectionFalsePositiveConfigurationCgBuilder(), selection);
    }

    public ScanProfileConfigurationCgBuilder $_onSecretDetectionFalsePositiveConfiguration(SecretDetectionFalsePositiveConfigurationCgBuilder selection) {
        return $_on(selection);
    }

    public ScanProfileConfigurationCgBuilder $_onVulnerabilityEnrichmentConfiguration(Consumer<VulnerabilityEnrichmentConfigurationCgBuilder> selection) {
        return $_on(new VulnerabilityEnrichmentConfigurationCgBuilder(), selection);
    }

    public ScanProfileConfigurationCgBuilder $_onVulnerabilityEnrichmentConfiguration(VulnerabilityEnrichmentConfigurationCgBuilder selection) {
        return $_on(selection);
    }
}
