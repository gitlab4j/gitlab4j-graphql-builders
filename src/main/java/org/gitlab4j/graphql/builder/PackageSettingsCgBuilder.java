package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Namespace-level Package Registry settings
 */
public class PackageSettingsCgBuilder extends CgTypeBuilder<PackageSettingsCgBuilder> {

    public PackageSettingsCgBuilder() {
        super("PackageSettings");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageSettingsCgBuilder $_addAllFields() {
        $_field("auditEventsEnabled");
        $_field("genericDuplicateExceptionRegex");
        $_field("genericDuplicatesAllowed");
        $_field("lockMavenPackageRequestsForwarding");
        $_field("lockNpmPackageRequestsForwarding");
        $_field("lockPypiPackageRequestsForwarding");
        $_field("lockRubygemsPackageRequestsForwarding");
        $_field("mavenDuplicateExceptionRegex");
        $_field("mavenDuplicatesAllowed");
        $_field("mavenPackageRequestsForwarding");
        $_field("mavenPackageRequestsForwardingLocked");
        $_field("npmPackageRequestsForwarding");
        $_field("npmPackageRequestsForwardingLocked");
        $_field("nugetDuplicateExceptionRegex");
        $_field("nugetDuplicatesAllowed");
        $_field("nugetSymbolServerEnabled");
        $_field("pypiPackageRequestsForwarding");
        $_field("pypiPackageRequestsForwardingLocked");
        $_field("rubygemsPackageRequestsForwarding");
        $_field("rubygemsPackageRequestsForwardingLocked");
        $_field("terraformModuleDuplicateExceptionRegex");
        $_field("terraformModuleDuplicatesAllowed");
        return this;
    }

    /**
     * Indicates whether audit events are created when publishing or deleting a package in the namespace (Premium and Ultimate only).
     */
    public PackageSettingsCgBuilder auditEventsEnabled() {
        return $_field("auditEventsEnabled");
    }

    /**
     * Indicates whether audit events are created when publishing or deleting a package in the namespace (Premium and Ultimate only).
     */
    public PackageSettingsCgBuilder auditEventsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("auditEventsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When generic_duplicates_allowed is false, you can publish duplicate packages with names or versions that match this regex. When generic_duplicates_allowed is true, duplicate packages with names or versions that match this regex are rejected.
     */
    public PackageSettingsCgBuilder genericDuplicateExceptionRegex() {
        return $_field("genericDuplicateExceptionRegex");
    }

    /**
     * When generic_duplicates_allowed is false, you can publish duplicate packages with names or versions that match this regex. When generic_duplicates_allowed is true, duplicate packages with names or versions that match this regex are rejected.
     */
    public PackageSettingsCgBuilder genericDuplicateExceptionRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("genericDuplicateExceptionRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether duplicate generic packages are allowed for the namespace.
     */
    public PackageSettingsCgBuilder genericDuplicatesAllowed() {
        return $_field("genericDuplicatesAllowed");
    }

    /**
     * Indicates whether duplicate generic packages are allowed for the namespace.
     */
    public PackageSettingsCgBuilder genericDuplicatesAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("genericDuplicatesAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Maven package forwarding is locked for all descendent namespaces.
     */
    public PackageSettingsCgBuilder lockMavenPackageRequestsForwarding() {
        return $_field("lockMavenPackageRequestsForwarding");
    }

    /**
     * Indicates whether Maven package forwarding is locked for all descendent namespaces.
     */
    public PackageSettingsCgBuilder lockMavenPackageRequestsForwarding(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockMavenPackageRequestsForwarding", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether npm package forwarding is locked for all descendent namespaces.
     */
    public PackageSettingsCgBuilder lockNpmPackageRequestsForwarding() {
        return $_field("lockNpmPackageRequestsForwarding");
    }

    /**
     * Indicates whether npm package forwarding is locked for all descendent namespaces.
     */
    public PackageSettingsCgBuilder lockNpmPackageRequestsForwarding(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockNpmPackageRequestsForwarding", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether PyPI package forwarding is locked for all descendent namespaces.
     */
    public PackageSettingsCgBuilder lockPypiPackageRequestsForwarding() {
        return $_field("lockPypiPackageRequestsForwarding");
    }

    /**
     * Indicates whether PyPI package forwarding is locked for all descendent namespaces.
     */
    public PackageSettingsCgBuilder lockPypiPackageRequestsForwarding(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockPypiPackageRequestsForwarding", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether RubyGems package forwarding is locked for all descendent namespaces.
     */
    public PackageSettingsCgBuilder lockRubygemsPackageRequestsForwarding() {
        return $_field("lockRubygemsPackageRequestsForwarding");
    }

    /**
     * Indicates whether RubyGems package forwarding is locked for all descendent namespaces.
     */
    public PackageSettingsCgBuilder lockRubygemsPackageRequestsForwarding(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockRubygemsPackageRequestsForwarding", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When maven_duplicates_allowed is false, you can publish duplicate packages with names or versions that match this regex. When maven_duplicates_allowed is true, duplicate packages with names or versions that match this regex are rejected.
     */
    public PackageSettingsCgBuilder mavenDuplicateExceptionRegex() {
        return $_field("mavenDuplicateExceptionRegex");
    }

    /**
     * When maven_duplicates_allowed is false, you can publish duplicate packages with names or versions that match this regex. When maven_duplicates_allowed is true, duplicate packages with names or versions that match this regex are rejected.
     */
    public PackageSettingsCgBuilder mavenDuplicateExceptionRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenDuplicateExceptionRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether duplicate Maven packages are allowed for the namespace.
     */
    public PackageSettingsCgBuilder mavenDuplicatesAllowed() {
        return $_field("mavenDuplicatesAllowed");
    }

    /**
     * Indicates whether duplicate Maven packages are allowed for the namespace.
     */
    public PackageSettingsCgBuilder mavenDuplicatesAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenDuplicatesAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Maven package forwarding is allowed for the namespace.
     */
    public PackageSettingsCgBuilder mavenPackageRequestsForwarding() {
        return $_field("mavenPackageRequestsForwarding");
    }

    /**
     * Indicates whether Maven package forwarding is allowed for the namespace.
     */
    public PackageSettingsCgBuilder mavenPackageRequestsForwarding(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenPackageRequestsForwarding", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Maven package forwarding settings are locked by a parent namespace.
     */
    public PackageSettingsCgBuilder mavenPackageRequestsForwardingLocked() {
        return $_field("mavenPackageRequestsForwardingLocked");
    }

    /**
     * Indicates whether Maven package forwarding settings are locked by a parent namespace.
     */
    public PackageSettingsCgBuilder mavenPackageRequestsForwardingLocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenPackageRequestsForwardingLocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether npm package forwarding is allowed for the namespace.
     */
    public PackageSettingsCgBuilder npmPackageRequestsForwarding() {
        return $_field("npmPackageRequestsForwarding");
    }

    /**
     * Indicates whether npm package forwarding is allowed for the namespace.
     */
    public PackageSettingsCgBuilder npmPackageRequestsForwarding(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("npmPackageRequestsForwarding", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether npm package forwarding settings are locked by a parent namespace.
     */
    public PackageSettingsCgBuilder npmPackageRequestsForwardingLocked() {
        return $_field("npmPackageRequestsForwardingLocked");
    }

    /**
     * Indicates whether npm package forwarding settings are locked by a parent namespace.
     */
    public PackageSettingsCgBuilder npmPackageRequestsForwardingLocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("npmPackageRequestsForwardingLocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When nuget_duplicates_allowed is false, you can publish duplicate packages with names or versions that match this regex. When nuget_duplicates_allowed is true, duplicate packages with names or versions that match this regex are rejected.
     */
    public PackageSettingsCgBuilder nugetDuplicateExceptionRegex() {
        return $_field("nugetDuplicateExceptionRegex");
    }

    /**
     * When nuget_duplicates_allowed is false, you can publish duplicate packages with names or versions that match this regex. When nuget_duplicates_allowed is true, duplicate packages with names or versions that match this regex are rejected.
     */
    public PackageSettingsCgBuilder nugetDuplicateExceptionRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nugetDuplicateExceptionRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether duplicate NuGet packages are allowed for the namespace.
     */
    public PackageSettingsCgBuilder nugetDuplicatesAllowed() {
        return $_field("nugetDuplicatesAllowed");
    }

    /**
     * Indicates whether duplicate NuGet packages are allowed for the namespace.
     */
    public PackageSettingsCgBuilder nugetDuplicatesAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nugetDuplicatesAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the NuGet symbol server is enabled for the namespace.
     */
    public PackageSettingsCgBuilder nugetSymbolServerEnabled() {
        return $_field("nugetSymbolServerEnabled");
    }

    /**
     * Indicates whether the NuGet symbol server is enabled for the namespace.
     */
    public PackageSettingsCgBuilder nugetSymbolServerEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nugetSymbolServerEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether PyPI package forwarding is allowed for the namespace.
     */
    public PackageSettingsCgBuilder pypiPackageRequestsForwarding() {
        return $_field("pypiPackageRequestsForwarding");
    }

    /**
     * Indicates whether PyPI package forwarding is allowed for the namespace.
     */
    public PackageSettingsCgBuilder pypiPackageRequestsForwarding(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pypiPackageRequestsForwarding", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether PyPI package forwarding settings are locked by a parent namespace.
     */
    public PackageSettingsCgBuilder pypiPackageRequestsForwardingLocked() {
        return $_field("pypiPackageRequestsForwardingLocked");
    }

    /**
     * Indicates whether PyPI package forwarding settings are locked by a parent namespace.
     */
    public PackageSettingsCgBuilder pypiPackageRequestsForwardingLocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pypiPackageRequestsForwardingLocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether RubyGems package forwarding is allowed for the namespace.
     */
    public PackageSettingsCgBuilder rubygemsPackageRequestsForwarding() {
        return $_field("rubygemsPackageRequestsForwarding");
    }

    /**
     * Indicates whether RubyGems package forwarding is allowed for the namespace.
     */
    public PackageSettingsCgBuilder rubygemsPackageRequestsForwarding(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rubygemsPackageRequestsForwarding", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether RubyGems package forwarding settings are locked by a parent namespace.
     */
    public PackageSettingsCgBuilder rubygemsPackageRequestsForwardingLocked() {
        return $_field("rubygemsPackageRequestsForwardingLocked");
    }

    /**
     * Indicates whether RubyGems package forwarding settings are locked by a parent namespace.
     */
    public PackageSettingsCgBuilder rubygemsPackageRequestsForwardingLocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rubygemsPackageRequestsForwardingLocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When terraform_module_duplicates_allowed is false, you can publish duplicate packages with names that match this regex. When terraform_module_duplicates_allowed is true, duplicate packages with names that match this regex are rejected.
     */
    public PackageSettingsCgBuilder terraformModuleDuplicateExceptionRegex() {
        return $_field("terraformModuleDuplicateExceptionRegex");
    }

    /**
     * When terraform_module_duplicates_allowed is false, you can publish duplicate packages with names that match this regex. When terraform_module_duplicates_allowed is true, duplicate packages with names that match this regex are rejected.
     */
    public PackageSettingsCgBuilder terraformModuleDuplicateExceptionRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("terraformModuleDuplicateExceptionRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether duplicate Terraform packages are allowed for the namespace.
     */
    public PackageSettingsCgBuilder terraformModuleDuplicatesAllowed() {
        return $_field("terraformModuleDuplicatesAllowed");
    }

    /**
     * Indicates whether duplicate Terraform packages are allowed for the namespace.
     */
    public PackageSettingsCgBuilder terraformModuleDuplicatesAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("terraformModuleDuplicatesAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }
}
