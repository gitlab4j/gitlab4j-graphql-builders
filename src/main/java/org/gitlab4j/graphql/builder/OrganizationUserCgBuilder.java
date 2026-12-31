package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A user with access to the organization.
 */
public class OrganizationUserCgBuilder extends CgTypeBuilder<OrganizationUserCgBuilder> {

    public OrganizationUserCgBuilder() {
        super("OrganizationUser");
    }

    /**
     * Access level of the user in the organization. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserCgBuilder accessLevel(Consumer<OrganizationUserAccessCgBuilder> selection) {
        return $_field("accessLevel", new OrganizationUserAccessCgBuilder(), selection);
    }

    /**
     * Access level of the user in the organization. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserCgBuilder accessLevel(OrganizationUserAccessCgBuilder selection) {
        return $_field("accessLevel", selection);
    }

    /**
     * Access level of the user in the organization. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserCgBuilder accessLevel(Consumer<OrganizationUserAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new OrganizationUserAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Access level of the user in the organization. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserCgBuilder accessLevel(OrganizationUserAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Badges describing the user within the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder badges(Consumer<OrganizationUserBadgeCgBuilder> selection) {
        return $_field("badges", new OrganizationUserBadgeCgBuilder(), selection);
    }

    /**
     * Badges describing the user within the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder badges(OrganizationUserBadgeCgBuilder selection) {
        return $_field("badges", selection);
    }

    /**
     * Badges describing the user within the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder badges(Consumer<OrganizationUserBadgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("badges", new OrganizationUserBadgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Badges describing the user within the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder badges(OrganizationUserBadgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("badges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the organization user. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the organization user. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the user is the last owner of the organization. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserCgBuilder isLastOwner() {
        return $_field("isLastOwner");
    }

    /**
     * Whether the user is the last owner of the organization. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserCgBuilder isLastOwner(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isLastOwner", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that is associated with the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that is associated with the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationUserCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public OrganizationUserCgBuilder userPermissions(Consumer<OrganizationUserPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new OrganizationUserPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public OrganizationUserCgBuilder userPermissions(OrganizationUserPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public OrganizationUserCgBuilder userPermissions(Consumer<OrganizationUserPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new OrganizationUserPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public OrganizationUserCgBuilder userPermissions(OrganizationUserPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
