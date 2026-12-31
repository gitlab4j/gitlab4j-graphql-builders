package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a requirement
 */
public class RequirementPermissionsCgBuilder extends CgTypeBuilder<RequirementPermissionsCgBuilder> {

    public RequirementPermissionsCgBuilder() {
        super("RequirementPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RequirementPermissionsCgBuilder $_addAllFields() {
        $_field("adminRequirement");
        $_field("createRequirement");
        $_field("destroyRequirement");
        $_field("readRequirement");
        $_field("updateRequirement");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder adminRequirement() {
        return $_field("adminRequirement");
    }

    /**
     * If `true`, the user can perform `admin_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder adminRequirement(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminRequirement", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder createRequirement() {
        return $_field("createRequirement");
    }

    /**
     * If `true`, the user can perform `create_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder createRequirement(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createRequirement", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `destroy_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder destroyRequirement() {
        return $_field("destroyRequirement");
    }

    /**
     * If `true`, the user can perform `destroy_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder destroyRequirement(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyRequirement", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder readRequirement() {
        return $_field("readRequirement");
    }

    /**
     * If `true`, the user can perform `read_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder readRequirement(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readRequirement", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder updateRequirement() {
        return $_field("updateRequirement");
    }

    /**
     * If `true`, the user can perform `update_requirement` on this resource
     */
    public RequirementPermissionsCgBuilder updateRequirement(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateRequirement", new CgFieldBuilder.WithoutArgs(), options);
    }
}
