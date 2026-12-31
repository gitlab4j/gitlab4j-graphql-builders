package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Configuration for a dependency scanning scan profile.
 */
public class DependencyScanningConfigurationCgBuilder extends CgTypeBuilder<DependencyScanningConfigurationCgBuilder> {

    public DependencyScanningConfigurationCgBuilder() {
        super("DependencyScanningConfiguration");
    }

    /**
     * CA certificate bundle to trust. The bundle is added to the system's certificates and used by other tools during the scan. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder additionalCaCertBundle() {
        return $_field("additionalCaCertBundle");
    }

    /**
     * CA certificate bundle to trust. The bundle is added to the system's certificates and used by other tools during the scan. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder additionalCaCertBundle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additionalCaCertBundle", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability scanning API initial delay in seconds before downloading scan results. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder apiScanDownloadDelay() {
        return $_field("apiScanDownloadDelay");
    }

    /**
     * Vulnerability scanning API initial delay in seconds before downloading scan results. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder apiScanDownloadDelay(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiScanDownloadDelay", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability scanning API request timeout in seconds. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder apiTimeout() {
        return $_field("apiTimeout");
    }

    /**
     * Vulnerability scanning API request timeout in seconds. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder apiTimeout(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiTimeout", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resolution jobs that are disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder disabledResolutionJobs() {
        return $_field("disabledResolutionJobs");
    }

    /**
     * Resolution jobs that are disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder disabledResolutionJobs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("disabledResolutionJobs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether manifest fallback for dependency scanning is enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder enableManifestFallback() {
        return $_field("enableManifestFallback");
    }

    /**
     * Whether manifest fallback for dependency scanning is enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder enableManifestFallback(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enableManifestFallback", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the vulnerability analysis of generated SBOMs is enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder enableVulnerabilityScan() {
        return $_field("enableVulnerabilityScan");
    }

    /**
     * Whether the vulnerability analysis of generated SBOMs is enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder enableVulnerabilityScan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enableVulnerabilityScan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder excludedPaths() {
        return $_field("excludedPaths");
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder excludedPaths(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("excludedPaths", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional command-line options passed to Gradle during dependency resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder gradleCliOpts() {
        return $_field("gradleCliOpts");
    }

    /**
     * Additional command-line options passed to Gradle during dependency resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder gradleCliOpts(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gradleCliOpts", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Image used by the Gradle dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder gradleResolutionImage() {
        return $_field("gradleResolutionImage");
    }

    /**
     * Image used by the Gradle dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder gradleResolutionImage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gradleResolutionImage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether development and test dependencies are included when scanning a supported file. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder includeDevDependencies() {
        return $_field("includeDevDependencies");
    }

    /**
     * Whether development and test dependencies are included when scanning a supported file. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder includeDevDependencies(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("includeDevDependencies", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional arguments passed to Maven during dependency resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder mavenArgs() {
        return $_field("mavenArgs");
    }

    /**
     * Additional arguments passed to Maven during dependency resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder mavenArgs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenArgs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of maven-dependency-plugin used during resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder mavenDependencyPluginVersion() {
        return $_field("mavenDependencyPluginVersion");
    }

    /**
     * Version of maven-dependency-plugin used during resolution. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder mavenDependencyPluginVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenDependencyPluginVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Image used by the Maven dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder mavenResolutionImage() {
        return $_field("mavenResolutionImage");
    }

    /**
     * Image used by the Maven dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder mavenResolutionImage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenResolutionImage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Specifies the directory depth the analyzer should scan. A value of -1 scans all directories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder maxDepth() {
        return $_field("maxDepth");
    }

    /**
     * Specifies the directory depth the analyzer should scan. A value of -1 scans all directories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder maxDepth(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxDepth", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to install Python packages for analysis. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipDependencyPath() {
        return $_field("pipDependencyPath");
    }

    /**
     * Path to install Python packages for analysis. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipDependencyPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipDependencyPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional URLs of Python package indexes used in addition to pipIndexUrl. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipExtraIndexUrl() {
        return $_field("pipExtraIndexUrl");
    }

    /**
     * Additional URLs of Python package indexes used in addition to pipIndexUrl. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipExtraIndexUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipExtraIndexUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Base URL of the Python Package Index. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipIndexUrl() {
        return $_field("pipIndexUrl");
    }

    /**
     * Base URL of the Python Package Index. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipIndexUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipIndexUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom pip manifest file name pattern to use for dependency resolution and manifest scanning. The pattern matches file names only, not directory paths. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipManifestFileNamePattern() {
        return $_field("pipManifestFileNamePattern");
    }

    /**
     * Custom pip manifest file name pattern to use for dependency resolution and manifest scanning. The pattern matches file names only, not directory paths. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipManifestFileNamePattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipManifestFileNamePattern", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom pipcompile lockfile file name pattern to use when analyzing. The pattern matches file names only, not directory paths. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipcompileLockfileFileNamePattern() {
        return $_field("pipcompileLockfileFileNamePattern");
    }

    /**
     * Custom pipcompile lockfile file name pattern to use when analyzing. The pattern matches file names only, not directory paths. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pipcompileLockfileFileNamePattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipcompileLockfileFileNamePattern", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Image used by the Python dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pythonResolutionImage() {
        return $_field("pythonResolutionImage");
    }

    /**
     * Image used by the Python dependency resolution job. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder pythonResolutionImage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pythonResolutionImage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether hidden directories are ignored when searching for supported files. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder searchIgnoreHiddenDirs() {
        return $_field("searchIgnoreHiddenDirs");
    }

    /**
     * Whether hidden directories are ignored when searching for supported files. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder searchIgnoreHiddenDirs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("searchIgnoreHiddenDirs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder secureAnalyzersPrefix() {
        return $_field("secureAnalyzersPrefix");
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder secureAnalyzersPrefix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secureAnalyzersPrefix", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Logging level used by the analyzer. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder secureLogLevel() {
        return $_field("secureLogLevel");
    }

    /**
     * Logging level used by the analyzer. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder secureLogLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secureLogLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether static reachability is enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder staticReachabilityEnabled() {
        return $_field("staticReachabilityEnabled");
    }

    /**
     * Whether static reachability is enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public DependencyScanningConfigurationCgBuilder staticReachabilityEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("staticReachabilityEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }
}
