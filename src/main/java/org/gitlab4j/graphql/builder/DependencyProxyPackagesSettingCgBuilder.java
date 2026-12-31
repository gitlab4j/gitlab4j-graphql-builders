package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Project-level Dependency Proxy for packages settings
 */
public class DependencyProxyPackagesSettingCgBuilder extends CgTypeBuilder<DependencyProxyPackagesSettingCgBuilder> {

    public DependencyProxyPackagesSettingCgBuilder() {
        super("DependencyProxyPackagesSetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyProxyPackagesSettingCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("mavenExternalRegistryUrl");
        $_field("mavenExternalRegistryUsername");
        return this;
    }

    /**
     * Indicates whether the dependency proxy for packages is enabled for the project.
     */
    public DependencyProxyPackagesSettingCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the dependency proxy for packages is enabled for the project.
     */
    public DependencyProxyPackagesSettingCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL for the external Maven packages registry.
     */
    public DependencyProxyPackagesSettingCgBuilder mavenExternalRegistryUrl() {
        return $_field("mavenExternalRegistryUrl");
    }

    /**
     * URL for the external Maven packages registry.
     */
    public DependencyProxyPackagesSettingCgBuilder mavenExternalRegistryUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenExternalRegistryUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username for the external Maven packages registry.
     */
    public DependencyProxyPackagesSettingCgBuilder mavenExternalRegistryUsername() {
        return $_field("mavenExternalRegistryUsername");
    }

    /**
     * Username for the external Maven packages registry.
     */
    public DependencyProxyPackagesSettingCgBuilder mavenExternalRegistryUsername(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mavenExternalRegistryUsername", new CgFieldBuilder.WithoutArgs(), options);
    }
}
