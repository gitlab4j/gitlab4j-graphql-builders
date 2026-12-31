package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Project Membership
 */
public class ProjectMemberCgBuilder extends CgTypeBuilder<ProjectMemberCgBuilder> {

    public ProjectMemberCgBuilder() {
        super("ProjectMember");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectMemberCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("expiresAt");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * GitLab::Access level.
     */
    public ProjectMemberCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * GitLab::Access level.
     */
    public ProjectMemberCgBuilder accessLevel(AccessLevelCgBuilder selection) {
        return $_field("accessLevel", selection);
    }

    /**
     * GitLab::Access level.
     */
    public ProjectMemberCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab::Access level.
     */
    public ProjectMemberCgBuilder accessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership was created.
     */
    public ProjectMemberCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date and time the membership was created.
     */
    public ProjectMemberCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that authorized membership.
     */
    public ProjectMemberCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that authorized membership.
     */
    public ProjectMemberCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that authorized membership.
     */
    public ProjectMemberCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that authorized membership.
     */
    public ProjectMemberCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership expires.
     */
    public ProjectMemberCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Date and time the membership expires.
     */
    public ProjectMemberCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the member.
     */
    public ProjectMemberCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the member.
     */
    public ProjectMemberCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public ProjectMemberCgBuilder mergeRequestInteraction(Consumer<UserMergeRequestInteractionCgBuilder> selection) {
        return $_field("mergeRequestInteraction", new UserMergeRequestInteractionCgBuilder(), selection);
    }

    /**
     * Find a merge request.
     */
    public ProjectMemberCgBuilder mergeRequestInteraction(UserMergeRequestInteractionCgBuilder selection) {
        return $_field("mergeRequestInteraction", selection);
    }

    /**
     * Find a merge request.
     */
    public ProjectMemberCgBuilder mergeRequestInteraction(Consumer<UserMergeRequestInteractionCgBuilder> selection, Consumer<MergeRequestInteractionArgs> options) {
        return $_field("mergeRequestInteraction", new UserMergeRequestInteractionCgBuilder(), selection, new MergeRequestInteractionArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public ProjectMemberCgBuilder mergeRequestInteraction(UserMergeRequestInteractionCgBuilder selection, Consumer<MergeRequestInteractionArgs> options) {
        return $_field("mergeRequestInteraction", selection, new MergeRequestInteractionArgs(), options);
    }

    /**
     * Project that User is a member of.
     */
    public ProjectMemberCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project that User is a member of.
     */
    public ProjectMemberCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project that User is a member of.
     */
    public ProjectMemberCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that User is a member of.
     */
    public ProjectMemberCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership was last updated.
     */
    public ProjectMemberCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date and time the membership was last updated.
     */
    public ProjectMemberCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member object.
     */
    public ProjectMemberCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that is associated with the member object.
     */
    public ProjectMemberCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that is associated with the member object.
     */
    public ProjectMemberCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member object.
     */
    public ProjectMemberCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectMemberCgBuilder userPermissions(Consumer<ProjectPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ProjectPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectMemberCgBuilder userPermissions(ProjectPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectMemberCgBuilder userPermissions(Consumer<ProjectPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ProjectPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectMemberCgBuilder userPermissions(ProjectPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>mergeRequestInteraction</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestInteractionArgs extends CgFieldBuilder<MergeRequestInteractionArgs> {

        public MergeRequestInteractionArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the merge request.
         */
        public MergeRequestInteractionArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the merge request.
         */
        public MergeRequestInteractionArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }
}
