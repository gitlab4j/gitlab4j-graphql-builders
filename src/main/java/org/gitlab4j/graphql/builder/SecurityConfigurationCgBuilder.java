package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Security configuration data for a project.
 */
public class SecurityConfigurationCgBuilder extends CgTypeBuilder<SecurityConfigurationCgBuilder> {

    public SecurityConfigurationCgBuilder() {
        super("SecurityConfiguration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityConfigurationCgBuilder $_addAllFields() {
        $_field("autoDevopsEnabled");
        $_field("autoDevopsHelpPagePath");
        $_field("autoDevopsPath");
        $_field("canApplyProfiles");
        $_field("canEnableAutoDevops");
        $_field("canManageAttributes");
        $_field("canReadAttributes");
        $_field("containerScanningForRegistryEnabled");
        $_field("gitlabCiHistoryPath");
        $_field("gitlabCiPresent");
        $_field("groupFullPath");
        $_field("groupManageAttributesPath");
        $_field("helpPagePath");
        $_field("latestPipelinePath");
        $_field("licenseConfigurationSource");
        $_field("licenseScanningForCyclonedxEnabled");
        $_field("maxTrackedRefs");
        $_field("secretDetectionConfigurationPath");
        $_field("secretPushProtectionAvailable");
        $_field("secretPushProtectionEnabled");
        $_field("secretPushProtectionEnforced");
        $_field("securityScanProfilesLicensed");
        $_field("securityTrainingEnabled");
        $_field("upgradePath");
        $_field("userIsProjectAdmin");
        $_field("validityChecksAvailable");
        $_field("validityChecksEnabled");
        $_field("vulnerabilityArchiveExportPath");
        $_field("vulnerabilityTrainingDocsPath");
        return this;
    }

    /**
     * Whether Auto DevOps is enabled for the project.
     */
    public SecurityConfigurationCgBuilder autoDevopsEnabled() {
        return $_field("autoDevopsEnabled");
    }

    /**
     * Whether Auto DevOps is enabled for the project.
     */
    public SecurityConfigurationCgBuilder autoDevopsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoDevopsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to Auto DevOps help documentation.
     */
    public SecurityConfigurationCgBuilder autoDevopsHelpPagePath() {
        return $_field("autoDevopsHelpPagePath");
    }

    /**
     * Path to Auto DevOps help documentation.
     */
    public SecurityConfigurationCgBuilder autoDevopsHelpPagePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoDevopsHelpPagePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to Auto DevOps settings.
     */
    public SecurityConfigurationCgBuilder autoDevopsPath() {
        return $_field("autoDevopsPath");
    }

    /**
     * Path to Auto DevOps settings.
     */
    public SecurityConfigurationCgBuilder autoDevopsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoDevopsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can apply security profiles.
     */
    public SecurityConfigurationCgBuilder canApplyProfiles() {
        return $_field("canApplyProfiles");
    }

    /**
     * Whether the current user can apply security profiles.
     */
    public SecurityConfigurationCgBuilder canApplyProfiles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canApplyProfiles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can enable Auto DevOps.
     */
    public SecurityConfigurationCgBuilder canEnableAutoDevops() {
        return $_field("canEnableAutoDevops");
    }

    /**
     * Whether the current user can enable Auto DevOps.
     */
    public SecurityConfigurationCgBuilder canEnableAutoDevops(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canEnableAutoDevops", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can enable secret push protection. Deprecated in GitLab 18.11: Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued.
     *
     * @deprecated Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public SecurityConfigurationCgBuilder canEnableSpp() {
        return $_field("canEnableSpp");
    }

    /**
     * Whether the current user can enable secret push protection. Deprecated in GitLab 18.11: Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued.
     *
     * @deprecated Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public SecurityConfigurationCgBuilder canEnableSpp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canEnableSpp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can manage security attributes.
     */
    public SecurityConfigurationCgBuilder canManageAttributes() {
        return $_field("canManageAttributes");
    }

    /**
     * Whether the current user can manage security attributes.
     */
    public SecurityConfigurationCgBuilder canManageAttributes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canManageAttributes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can read security attributes.
     */
    public SecurityConfigurationCgBuilder canReadAttributes() {
        return $_field("canReadAttributes");
    }

    /**
     * Whether the current user can read security attributes.
     */
    public SecurityConfigurationCgBuilder canReadAttributes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canReadAttributes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether container scanning for registry is enabled.
     */
    public SecurityConfigurationCgBuilder containerScanningForRegistryEnabled() {
        return $_field("containerScanningForRegistryEnabled");
    }

    /**
     * Whether container scanning for registry is enabled.
     */
    public SecurityConfigurationCgBuilder containerScanningForRegistryEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerScanningForRegistryEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of security scan features and their configuration status.
     */
    public SecurityConfigurationCgBuilder features(Consumer<SecurityScanFeatureCgBuilder> selection) {
        return $_field("features", new SecurityScanFeatureCgBuilder(), selection);
    }

    /**
     * List of security scan features and their configuration status.
     */
    public SecurityConfigurationCgBuilder features(SecurityScanFeatureCgBuilder selection) {
        return $_field("features", selection);
    }

    /**
     * List of security scan features and their configuration status.
     */
    public SecurityConfigurationCgBuilder features(Consumer<SecurityScanFeatureCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("features", new SecurityScanFeatureCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of security scan features and their configuration status.
     */
    public SecurityConfigurationCgBuilder features(SecurityScanFeatureCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("features", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the GitLab CI configuration file history.
     */
    public SecurityConfigurationCgBuilder gitlabCiHistoryPath() {
        return $_field("gitlabCiHistoryPath");
    }

    /**
     * Path to the GitLab CI configuration file history.
     */
    public SecurityConfigurationCgBuilder gitlabCiHistoryPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabCiHistoryPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether a GitLab CI configuration file exists in the project.
     */
    public SecurityConfigurationCgBuilder gitlabCiPresent() {
        return $_field("gitlabCiPresent");
    }

    /**
     * Whether a GitLab CI configuration file exists in the project.
     */
    public SecurityConfigurationCgBuilder gitlabCiPresent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabCiPresent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the root ancestor group.
     */
    public SecurityConfigurationCgBuilder groupFullPath() {
        return $_field("groupFullPath");
    }

    /**
     * Full path of the root ancestor group.
     */
    public SecurityConfigurationCgBuilder groupFullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupFullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to manage group security attributes.
     */
    public SecurityConfigurationCgBuilder groupManageAttributesPath() {
        return $_field("groupManageAttributesPath");
    }

    /**
     * Path to manage group security attributes.
     */
    public SecurityConfigurationCgBuilder groupManageAttributesPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupManageAttributesPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to application security help documentation.
     */
    public SecurityConfigurationCgBuilder helpPagePath() {
        return $_field("helpPagePath");
    }

    /**
     * Path to application security help documentation.
     */
    public SecurityConfigurationCgBuilder helpPagePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("helpPagePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the instance is GitLab.com. Deprecated in GitLab 18.11: Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued.
     *
     * @deprecated Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public SecurityConfigurationCgBuilder isGitlabCom() {
        return $_field("isGitlabCom");
    }

    /**
     * Whether the instance is GitLab.com. Deprecated in GitLab 18.11: Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued.
     *
     * @deprecated Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public SecurityConfigurationCgBuilder isGitlabCom(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isGitlabCom", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the latest pipeline on the default branch.
     */
    public SecurityConfigurationCgBuilder latestPipelinePath() {
        return $_field("latestPipelinePath");
    }

    /**
     * Path to the latest pipeline on the default branch.
     */
    public SecurityConfigurationCgBuilder latestPipelinePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestPipelinePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of license configuration.
     */
    public SecurityConfigurationCgBuilder licenseConfigurationSource() {
        return $_field("licenseConfigurationSource");
    }

    /**
     * Source of license configuration.
     */
    public SecurityConfigurationCgBuilder licenseConfigurationSource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenseConfigurationSource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether license scanning for CycloneDX SBOM files is enabled.
     */
    public SecurityConfigurationCgBuilder licenseScanningForCyclonedxEnabled() {
        return $_field("licenseScanningForCyclonedxEnabled");
    }

    /**
     * Whether license scanning for CycloneDX SBOM files is enabled.
     */
    public SecurityConfigurationCgBuilder licenseScanningForCyclonedxEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenseScanningForCyclonedxEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of refs that can be tracked for security scanning.
     */
    public SecurityConfigurationCgBuilder maxTrackedRefs() {
        return $_field("maxTrackedRefs");
    }

    /**
     * Maximum number of refs that can be tracked for security scanning.
     */
    public SecurityConfigurationCgBuilder maxTrackedRefs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxTrackedRefs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to secret detection configuration.
     */
    public SecurityConfigurationCgBuilder secretDetectionConfigurationPath() {
        return $_field("secretDetectionConfigurationPath");
    }

    /**
     * Path to secret detection configuration.
     */
    public SecurityConfigurationCgBuilder secretDetectionConfigurationPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretDetectionConfigurationPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether secret push protection is available for projects in the instance.
     */
    public SecurityConfigurationCgBuilder secretPushProtectionAvailable() {
        return $_field("secretPushProtectionAvailable");
    }

    /**
     * Whether secret push protection is available for projects in the instance.
     */
    public SecurityConfigurationCgBuilder secretPushProtectionAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretPushProtectionAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether secret push protection is enabled for the project.
     */
    public SecurityConfigurationCgBuilder secretPushProtectionEnabled() {
        return $_field("secretPushProtectionEnabled");
    }

    /**
     * Whether secret push protection is enabled for the project.
     */
    public SecurityConfigurationCgBuilder secretPushProtectionEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretPushProtectionEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether secret push protection is automatically enforced for all projects in the instance.
     */
    public SecurityConfigurationCgBuilder secretPushProtectionEnforced() {
        return $_field("secretPushProtectionEnforced");
    }

    /**
     * Whether secret push protection is automatically enforced for all projects in the instance.
     */
    public SecurityConfigurationCgBuilder secretPushProtectionEnforced(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretPushProtectionEnforced", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the project has a license for secret push protection. Deprecated in GitLab 18.11: Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued.
     *
     * @deprecated Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public SecurityConfigurationCgBuilder secretPushProtectionLicensed() {
        return $_field("secretPushProtectionLicensed");
    }

    /**
     * Whether the project has a license for secret push protection. Deprecated in GitLab 18.11: Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued.
     *
     * @deprecated Automatic enablement of Secret Push Protection for public GitLab.com projects has been discontinued. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public SecurityConfigurationCgBuilder secretPushProtectionLicensed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretPushProtectionLicensed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the project has a license for security scan profiles.
     */
    public SecurityConfigurationCgBuilder securityScanProfilesLicensed() {
        return $_field("securityScanProfilesLicensed");
    }

    /**
     * Whether the project has a license for security scan profiles.
     */
    public SecurityConfigurationCgBuilder securityScanProfilesLicensed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityScanProfilesLicensed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether security training is available for the project.
     */
    public SecurityConfigurationCgBuilder securityTrainingEnabled() {
        return $_field("securityTrainingEnabled");
    }

    /**
     * Whether security training is available for the project.
     */
    public SecurityConfigurationCgBuilder securityTrainingEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityTrainingEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to upgrade security features.
     */
    public SecurityConfigurationCgBuilder upgradePath() {
        return $_field("upgradePath");
    }

    /**
     * Path to upgrade security features.
     */
    public SecurityConfigurationCgBuilder upgradePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upgradePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user has admin permissions for security testing.
     */
    public SecurityConfigurationCgBuilder userIsProjectAdmin() {
        return $_field("userIsProjectAdmin");
    }

    /**
     * Whether the current user has admin permissions for security testing.
     */
    public SecurityConfigurationCgBuilder userIsProjectAdmin(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userIsProjectAdmin", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether secret detection validity checks are available.
     */
    public SecurityConfigurationCgBuilder validityChecksAvailable() {
        return $_field("validityChecksAvailable");
    }

    /**
     * Whether secret detection validity checks are available.
     */
    public SecurityConfigurationCgBuilder validityChecksAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validityChecksAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether secret detection validity checks are enabled.
     */
    public SecurityConfigurationCgBuilder validityChecksEnabled() {
        return $_field("validityChecksEnabled");
    }

    /**
     * Whether secret detection validity checks are enabled.
     */
    public SecurityConfigurationCgBuilder validityChecksEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validityChecksEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to export vulnerability archives via API.
     */
    public SecurityConfigurationCgBuilder vulnerabilityArchiveExportPath() {
        return $_field("vulnerabilityArchiveExportPath");
    }

    /**
     * Path to export vulnerability archives via API.
     */
    public SecurityConfigurationCgBuilder vulnerabilityArchiveExportPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityArchiveExportPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to vulnerability training documentation.
     */
    public SecurityConfigurationCgBuilder vulnerabilityTrainingDocsPath() {
        return $_field("vulnerabilityTrainingDocsPath");
    }

    /**
     * Path to vulnerability training documentation.
     */
    public SecurityConfigurationCgBuilder vulnerabilityTrainingDocsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityTrainingDocsPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
