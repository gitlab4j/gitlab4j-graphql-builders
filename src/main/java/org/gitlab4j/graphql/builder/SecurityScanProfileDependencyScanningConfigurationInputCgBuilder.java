package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Configuration for a dependency scanning scan profile.
 */
public class SecurityScanProfileDependencyScanningConfigurationInputCgBuilder extends CgInputBuilder<SecurityScanProfileDependencyScanningConfigurationInputCgBuilder> {

    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder() {
        super("SecurityScanProfileDependencyScanningConfigurationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder $_addAllFields() {
        $_field("secureAnalyzersPrefix");
        $_field("additionalCaCertBundle");
        $_field("secureLogLevel");
        $_field("excludedPaths");
        $_field("includeDevDependencies");
        $_field("maxDepth");
        $_field("pipDependencyPath");
        $_field("staticReachabilityEnabled");
        $_field("enableManifestFallback");
        $_field("pipcompileLockfileFileNamePattern");
        $_field("pipManifestFileNamePattern");
        $_field("enableVulnerabilityScan");
        $_field("apiTimeout");
        $_field("apiScanDownloadDelay");
        $_field("mavenDependencyPluginVersion");
        $_field("mavenArgs");
        $_field("gradleCliOpts");
        $_field("disabledResolutionJobs");
        $_field("mavenResolutionImage");
        $_field("gradleResolutionImage");
        $_field("pythonResolutionImage");
        $_field("pipIndexUrl");
        $_field("pipExtraIndexUrl");
        $_field("searchIgnoreHiddenDirs");
        return this;
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder secureAnalyzersPrefix() {
        return $_field("secureAnalyzersPrefix");
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder secureAnalyzersPrefix(Consumer<CgInputFieldBuilder> options) {
        return $_field("secureAnalyzersPrefix", options);
    }

    /**
     * CA certificate bundle to trust. The bundle is added to the system's certificates and used by other tools during the scan. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder additionalCaCertBundle() {
        return $_field("additionalCaCertBundle");
    }

    /**
     * CA certificate bundle to trust. The bundle is added to the system's certificates and used by other tools during the scan. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder additionalCaCertBundle(Consumer<CgInputFieldBuilder> options) {
        return $_field("additionalCaCertBundle", options);
    }

    /**
     * Logging level used by the analyzer. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder secureLogLevel() {
        return $_field("secureLogLevel");
    }

    /**
     * Logging level used by the analyzer. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder secureLogLevel(Consumer<CgInputFieldBuilder> options) {
        return $_field("secureLogLevel", options);
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder excludedPaths() {
        return $_field("excludedPaths");
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder excludedPaths(Consumer<CgInputFieldBuilder> options) {
        return $_field("excludedPaths", options);
    }

    /**
     * Include development and test dependencies when scanning a supported file. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder includeDevDependencies() {
        return $_field("includeDevDependencies");
    }

    /**
     * Include development and test dependencies when scanning a supported file. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder includeDevDependencies(Consumer<CgInputFieldBuilder> options) {
        return $_field("includeDevDependencies", options);
    }

    /**
     * Specifies the directory depth the analyzer should scan. A value of -1 scans all directories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder maxDepth() {
        return $_field("maxDepth");
    }

    /**
     * Specifies the directory depth the analyzer should scan. A value of -1 scans all directories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder maxDepth(Consumer<CgInputFieldBuilder> options) {
        return $_field("maxDepth", options);
    }

    /**
     * Path to install Python packages for analysis. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipDependencyPath() {
        return $_field("pipDependencyPath");
    }

    /**
     * Path to install Python packages for analysis. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipDependencyPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("pipDependencyPath", options);
    }

    /**
     * Enable static reachability. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder staticReachabilityEnabled() {
        return $_field("staticReachabilityEnabled");
    }

    /**
     * Enable static reachability. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder staticReachabilityEnabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("staticReachabilityEnabled", options);
    }

    /**
     * Enable manifest fallback for dependency scanning. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder enableManifestFallback() {
        return $_field("enableManifestFallback");
    }

    /**
     * Enable manifest fallback for dependency scanning. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder enableManifestFallback(Consumer<CgInputFieldBuilder> options) {
        return $_field("enableManifestFallback", options);
    }

    /**
     * Custom pipcompile lockfile file name pattern to use when analyzing. The pattern matches file names only, not directory paths. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipcompileLockfileFileNamePattern() {
        return $_field("pipcompileLockfileFileNamePattern");
    }

    /**
     * Custom pipcompile lockfile file name pattern to use when analyzing. The pattern matches file names only, not directory paths. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipcompileLockfileFileNamePattern(Consumer<CgInputFieldBuilder> options) {
        return $_field("pipcompileLockfileFileNamePattern", options);
    }

    /**
     * Custom pip manifest file name pattern to use for dependency resolution and manifest scanning. The pattern matches file names only, not directory paths. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipManifestFileNamePattern() {
        return $_field("pipManifestFileNamePattern");
    }

    /**
     * Custom pip manifest file name pattern to use for dependency resolution and manifest scanning. The pattern matches file names only, not directory paths. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipManifestFileNamePattern(Consumer<CgInputFieldBuilder> options) {
        return $_field("pipManifestFileNamePattern", options);
    }

    /**
     * Enable the vulnerability analysis of generated SBOMs. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder enableVulnerabilityScan() {
        return $_field("enableVulnerabilityScan");
    }

    /**
     * Enable the vulnerability analysis of generated SBOMs. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder enableVulnerabilityScan(Consumer<CgInputFieldBuilder> options) {
        return $_field("enableVulnerabilityScan", options);
    }

    /**
     * Vulnerability scanning API request timeout in seconds, from 5 to 300. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder apiTimeout() {
        return $_field("apiTimeout");
    }

    /**
     * Vulnerability scanning API request timeout in seconds, from 5 to 300. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder apiTimeout(Consumer<CgInputFieldBuilder> options) {
        return $_field("apiTimeout", options);
    }

    /**
     * Vulnerability scanning API initial delay in seconds before downloading scan results, from 1 to 120. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder apiScanDownloadDelay() {
        return $_field("apiScanDownloadDelay");
    }

    /**
     * Vulnerability scanning API initial delay in seconds before downloading scan results, from 1 to 120. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder apiScanDownloadDelay(Consumer<CgInputFieldBuilder> options) {
        return $_field("apiScanDownloadDelay", options);
    }

    /**
     * Version of maven-dependency-plugin used during resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder mavenDependencyPluginVersion() {
        return $_field("mavenDependencyPluginVersion");
    }

    /**
     * Version of maven-dependency-plugin used during resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder mavenDependencyPluginVersion(Consumer<CgInputFieldBuilder> options) {
        return $_field("mavenDependencyPluginVersion", options);
    }

    /**
     * Additional arguments passed to Maven during dependency resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder mavenArgs() {
        return $_field("mavenArgs");
    }

    /**
     * Additional arguments passed to Maven during dependency resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder mavenArgs(Consumer<CgInputFieldBuilder> options) {
        return $_field("mavenArgs", options);
    }

    /**
     * Additional command-line options passed to Gradle during dependency resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder gradleCliOpts() {
        return $_field("gradleCliOpts");
    }

    /**
     * Additional command-line options passed to Gradle during dependency resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder gradleCliOpts(Consumer<CgInputFieldBuilder> options) {
        return $_field("gradleCliOpts", options);
    }

    /**
     * Resolution jobs to disable. By default, all available resolution jobs are enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder disabledResolutionJobs() {
        return $_field("disabledResolutionJobs");
    }

    /**
     * Resolution jobs to disable. By default, all available resolution jobs are enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder disabledResolutionJobs(Consumer<CgInputFieldBuilder> options) {
        return $_field("disabledResolutionJobs", options);
    }

    /**
     * Image used by the Maven dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder mavenResolutionImage() {
        return $_field("mavenResolutionImage");
    }

    /**
     * Image used by the Maven dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder mavenResolutionImage(Consumer<CgInputFieldBuilder> options) {
        return $_field("mavenResolutionImage", options);
    }

    /**
     * Image used by the Gradle dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder gradleResolutionImage() {
        return $_field("gradleResolutionImage");
    }

    /**
     * Image used by the Gradle dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder gradleResolutionImage(Consumer<CgInputFieldBuilder> options) {
        return $_field("gradleResolutionImage", options);
    }

    /**
     * Image used by the Python dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pythonResolutionImage() {
        return $_field("pythonResolutionImage");
    }

    /**
     * Image used by the Python dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pythonResolutionImage(Consumer<CgInputFieldBuilder> options) {
        return $_field("pythonResolutionImage", options);
    }

    /**
     * Base URL of the Python Package Index. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipIndexUrl() {
        return $_field("pipIndexUrl");
    }

    /**
     * Base URL of the Python Package Index. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipIndexUrl(Consumer<CgInputFieldBuilder> options) {
        return $_field("pipIndexUrl", options);
    }

    /**
     * Additional URLs of Python package indexes to use in addition to pipIndexUrl. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipExtraIndexUrl() {
        return $_field("pipExtraIndexUrl");
    }

    /**
     * Additional URLs of Python package indexes to use in addition to pipIndexUrl. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder pipExtraIndexUrl(Consumer<CgInputFieldBuilder> options) {
        return $_field("pipExtraIndexUrl", options);
    }

    /**
     * Ignore hidden directories when searching for supported files. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder searchIgnoreHiddenDirs() {
        return $_field("searchIgnoreHiddenDirs");
    }

    /**
     * Ignore hidden directories when searching for supported files. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileDependencyScanningConfigurationInputCgBuilder searchIgnoreHiddenDirs(Consumer<CgInputFieldBuilder> options) {
        return $_field("searchIgnoreHiddenDirs", options);
    }
}
