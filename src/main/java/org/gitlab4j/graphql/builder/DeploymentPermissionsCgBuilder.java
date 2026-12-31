package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DeploymentPermissionsCgBuilder extends CgTypeBuilder<DeploymentPermissionsCgBuilder> {

    public DeploymentPermissionsCgBuilder() {
        super("DeploymentPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentPermissionsCgBuilder $_addAllFields() {
        $_field("approveDeployment");
        $_field("destroyDeployment");
        $_field("updateDeployment");
        return this;
    }

    /**
     * Indicates the user can perform `approve_deployment` on this resource. This field can only be resolved for one environment in any single request.
     */
    public DeploymentPermissionsCgBuilder approveDeployment() {
        return $_field("approveDeployment");
    }

    /**
     * Indicates the user can perform `approve_deployment` on this resource. This field can only be resolved for one environment in any single request.
     */
    public DeploymentPermissionsCgBuilder approveDeployment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approveDeployment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `destroy_deployment` on this resource
     */
    public DeploymentPermissionsCgBuilder destroyDeployment() {
        return $_field("destroyDeployment");
    }

    /**
     * If `true`, the user can perform `destroy_deployment` on this resource
     */
    public DeploymentPermissionsCgBuilder destroyDeployment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyDeployment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_deployment` on this resource
     */
    public DeploymentPermissionsCgBuilder updateDeployment() {
        return $_field("updateDeployment");
    }

    /**
     * If `true`, the user can perform `update_deployment` on this resource
     */
    public DeploymentPermissionsCgBuilder updateDeployment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateDeployment", new CgFieldBuilder.WithoutArgs(), options);
    }
}
