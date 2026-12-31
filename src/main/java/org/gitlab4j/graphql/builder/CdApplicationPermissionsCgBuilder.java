package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a continuous deployment application.
 */
public class CdApplicationPermissionsCgBuilder extends CgTypeBuilder<CdApplicationPermissionsCgBuilder> {

    public CdApplicationPermissionsCgBuilder() {
        super("CdApplicationPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdApplicationPermissionsCgBuilder $_addAllFields() {
        $_field("createCdApplicationFlowDefinition");
        $_field("createCdApplicationLink");
        $_field("createCdRollout");
        $_field("createCdService");
        $_field("createCdVersionSet");
        $_field("readCdApplication");
        $_field("resolveCdRolloutGate");
        $_field("updateCdApplication");
        $_field("updateCdService");
        return this;
    }

    /**
     * If `true`, the user can perform `create_cd_application_flow_definition` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdApplicationFlowDefinition() {
        return $_field("createCdApplicationFlowDefinition");
    }

    /**
     * If `true`, the user can perform `create_cd_application_flow_definition` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdApplicationFlowDefinition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createCdApplicationFlowDefinition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_cd_application_link` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdApplicationLink() {
        return $_field("createCdApplicationLink");
    }

    /**
     * If `true`, the user can perform `create_cd_application_link` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdApplicationLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createCdApplicationLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_cd_rollout` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdRollout() {
        return $_field("createCdRollout");
    }

    /**
     * If `true`, the user can perform `create_cd_rollout` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdRollout(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createCdRollout", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_cd_service` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdService() {
        return $_field("createCdService");
    }

    /**
     * If `true`, the user can perform `create_cd_service` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdService(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createCdService", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_cd_version_set` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdVersionSet() {
        return $_field("createCdVersionSet");
    }

    /**
     * If `true`, the user can perform `create_cd_version_set` on this resource
     */
    public CdApplicationPermissionsCgBuilder createCdVersionSet(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createCdVersionSet", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_cd_application` on this resource
     */
    public CdApplicationPermissionsCgBuilder readCdApplication() {
        return $_field("readCdApplication");
    }

    /**
     * If `true`, the user can perform `read_cd_application` on this resource
     */
    public CdApplicationPermissionsCgBuilder readCdApplication(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCdApplication", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `resolve_cd_rollout_gate` on this resource
     */
    public CdApplicationPermissionsCgBuilder resolveCdRolloutGate() {
        return $_field("resolveCdRolloutGate");
    }

    /**
     * If `true`, the user can perform `resolve_cd_rollout_gate` on this resource
     */
    public CdApplicationPermissionsCgBuilder resolveCdRolloutGate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolveCdRolloutGate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_cd_application` on this resource
     */
    public CdApplicationPermissionsCgBuilder updateCdApplication() {
        return $_field("updateCdApplication");
    }

    /**
     * If `true`, the user can perform `update_cd_application` on this resource
     */
    public CdApplicationPermissionsCgBuilder updateCdApplication(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateCdApplication", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_cd_service` on this resource
     */
    public CdApplicationPermissionsCgBuilder updateCdService() {
        return $_field("updateCdService");
    }

    /**
     * If `true`, the user can perform `update_cd_service` on this resource
     */
    public CdApplicationPermissionsCgBuilder updateCdService(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateCdService", new CgFieldBuilder.WithoutArgs(), options);
    }
}
