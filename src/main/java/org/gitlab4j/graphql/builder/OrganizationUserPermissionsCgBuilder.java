package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class OrganizationUserPermissionsCgBuilder extends CgTypeBuilder<OrganizationUserPermissionsCgBuilder> {

    public OrganizationUserPermissionsCgBuilder() {
        super("OrganizationUserPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrganizationUserPermissionsCgBuilder $_addAllFields() {
        $_field("adminOrganization");
        $_field("deleteOrganizationUser");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_organization` on this resource
     */
    public OrganizationUserPermissionsCgBuilder adminOrganization() {
        return $_field("adminOrganization");
    }

    /**
     * If `true`, the user can perform `admin_organization` on this resource
     */
    public OrganizationUserPermissionsCgBuilder adminOrganization(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminOrganization", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `delete_organization_user` on this resource
     */
    public OrganizationUserPermissionsCgBuilder deleteOrganizationUser() {
        return $_field("deleteOrganizationUser");
    }

    /**
     * If `true`, the user can perform `delete_organization_user` on this resource
     */
    public OrganizationUserPermissionsCgBuilder deleteOrganizationUser(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteOrganizationUser", new CgFieldBuilder.WithoutArgs(), options);
    }
}
