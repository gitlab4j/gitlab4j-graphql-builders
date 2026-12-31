package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Group-level Dependency Proxy settings
 */
public class DependencyProxySettingCgBuilder extends CgTypeBuilder<DependencyProxySettingCgBuilder> {

    public DependencyProxySettingCgBuilder() {
        super("DependencyProxySetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyProxySettingCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("identity");
        return this;
    }

    /**
     * Indicates whether the dependency proxy is enabled for the group.
     */
    public DependencyProxySettingCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the dependency proxy is enabled for the group.
     */
    public DependencyProxySettingCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identity credential used to authenticate with Docker Hub when pulling images. Can be a username (for password or personal access token (PAT)) or organization name (for organization access token (OAT)).
     */
    public DependencyProxySettingCgBuilder identity() {
        return $_field("identity");
    }

    /**
     * Identity credential used to authenticate with Docker Hub when pulling images. Can be a username (for password or personal access token (PAT)) or organization name (for organization access token (OAT)).
     */
    public DependencyProxySettingCgBuilder identity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identity", new CgFieldBuilder.WithoutArgs(), options);
    }
}
