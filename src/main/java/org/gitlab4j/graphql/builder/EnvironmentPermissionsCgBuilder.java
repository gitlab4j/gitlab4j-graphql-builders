package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class EnvironmentPermissionsCgBuilder extends CgTypeBuilder<EnvironmentPermissionsCgBuilder> {

    public EnvironmentPermissionsCgBuilder() {
        super("EnvironmentPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EnvironmentPermissionsCgBuilder $_addAllFields() {
        $_field("destroyEnvironment");
        $_field("stopEnvironment");
        $_field("updateEnvironment");
        return this;
    }

    /**
     * If `true`, the user can perform `destroy_environment` on this resource
     */
    public EnvironmentPermissionsCgBuilder destroyEnvironment() {
        return $_field("destroyEnvironment");
    }

    /**
     * If `true`, the user can perform `destroy_environment` on this resource
     */
    public EnvironmentPermissionsCgBuilder destroyEnvironment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyEnvironment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `stop_environment` on this resource
     */
    public EnvironmentPermissionsCgBuilder stopEnvironment() {
        return $_field("stopEnvironment");
    }

    /**
     * If `true`, the user can perform `stop_environment` on this resource
     */
    public EnvironmentPermissionsCgBuilder stopEnvironment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stopEnvironment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_environment` on this resource
     */
    public EnvironmentPermissionsCgBuilder updateEnvironment() {
        return $_field("updateEnvironment");
    }

    /**
     * If `true`, the user can perform `update_environment` on this resource
     */
    public EnvironmentPermissionsCgBuilder updateEnvironment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateEnvironment", new CgFieldBuilder.WithoutArgs(), options);
    }
}
