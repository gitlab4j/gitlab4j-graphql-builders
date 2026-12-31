package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class JobPermissionsCgBuilder extends CgTypeBuilder<JobPermissionsCgBuilder> {

    public JobPermissionsCgBuilder() {
        super("JobPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JobPermissionsCgBuilder $_addAllFields() {
        $_field("cancelBuild");
        $_field("readBuild");
        $_field("readJobArtifacts");
        $_field("updateBuild");
        return this;
    }

    /**
     * If `true`, the user can perform `cancel_build` on this resource
     */
    public JobPermissionsCgBuilder cancelBuild() {
        return $_field("cancelBuild");
    }

    /**
     * If `true`, the user can perform `cancel_build` on this resource
     */
    public JobPermissionsCgBuilder cancelBuild(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cancelBuild", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_build` on this resource
     */
    public JobPermissionsCgBuilder readBuild() {
        return $_field("readBuild");
    }

    /**
     * If `true`, the user can perform `read_build` on this resource
     */
    public JobPermissionsCgBuilder readBuild(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readBuild", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_job_artifacts` on this resource
     */
    public JobPermissionsCgBuilder readJobArtifacts() {
        return $_field("readJobArtifacts");
    }

    /**
     * If `true`, the user can perform `read_job_artifacts` on this resource
     */
    public JobPermissionsCgBuilder readJobArtifacts(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readJobArtifacts", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_build` on this resource
     */
    public JobPermissionsCgBuilder updateBuild() {
        return $_field("updateBuild");
    }

    /**
     * If `true`, the user can perform `update_build` on this resource
     */
    public JobPermissionsCgBuilder updateBuild(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateBuild", new CgFieldBuilder.WithoutArgs(), options);
    }
}
