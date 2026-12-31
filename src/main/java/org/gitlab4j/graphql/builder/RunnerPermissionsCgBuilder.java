package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RunnerPermissionsCgBuilder extends CgTypeBuilder<RunnerPermissionsCgBuilder> {

    public RunnerPermissionsCgBuilder() {
        super("RunnerPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RunnerPermissionsCgBuilder $_addAllFields() {
        $_field("assignRunner");
        $_field("deleteRunner");
        $_field("readRunner");
        $_field("updateRunner");
        return this;
    }

    /**
     * If `true`, the user can perform `assign_runner` on this resource
     */
    public RunnerPermissionsCgBuilder assignRunner() {
        return $_field("assignRunner");
    }

    /**
     * If `true`, the user can perform `assign_runner` on this resource
     */
    public RunnerPermissionsCgBuilder assignRunner(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignRunner", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `delete_runner` on this resource
     */
    public RunnerPermissionsCgBuilder deleteRunner() {
        return $_field("deleteRunner");
    }

    /**
     * If `true`, the user can perform `delete_runner` on this resource
     */
    public RunnerPermissionsCgBuilder deleteRunner(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteRunner", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_runner` on this resource
     */
    public RunnerPermissionsCgBuilder readRunner() {
        return $_field("readRunner");
    }

    /**
     * If `true`, the user can perform `read_runner` on this resource
     */
    public RunnerPermissionsCgBuilder readRunner(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readRunner", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_runner` on this resource
     */
    public RunnerPermissionsCgBuilder updateRunner() {
        return $_field("updateRunner");
    }

    /**
     * If `true`, the user can perform `update_runner` on this resource
     */
    public RunnerPermissionsCgBuilder updateRunner(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateRunner", new CgFieldBuilder.WithoutArgs(), options);
    }
}
