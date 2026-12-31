package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a member role
 */
public class MemberRoleCgBuilder extends CgTypeBuilder<MemberRoleCgBuilder> {

    public MemberRoleCgBuilder() {
        super("MemberRole");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MemberRoleCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Base access level for the custom role. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MemberRoleCgBuilder baseAccessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("baseAccessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * Base access level for the custom role. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MemberRoleCgBuilder baseAccessLevel(AccessLevelCgBuilder selection) {
        return $_field("baseAccessLevel", selection);
    }

    /**
     * Base access level for the custom role. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MemberRoleCgBuilder baseAccessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseAccessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Base access level for the custom role. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MemberRoleCgBuilder baseAccessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the member role was created.
     */
    public MemberRoleCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the member role was created.
     */
    public MemberRoleCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of security policies dependent on the custom role.
     */
    public MemberRoleCgBuilder dependentSecurityPolicies(Consumer<ApprovalPolicyCgBuilder> selection) {
        return $_field("dependentSecurityPolicies", new ApprovalPolicyCgBuilder(), selection);
    }

    /**
     * Array of security policies dependent on the custom role.
     */
    public MemberRoleCgBuilder dependentSecurityPolicies(ApprovalPolicyCgBuilder selection) {
        return $_field("dependentSecurityPolicies", selection);
    }

    /**
     * Array of security policies dependent on the custom role.
     */
    public MemberRoleCgBuilder dependentSecurityPolicies(Consumer<ApprovalPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependentSecurityPolicies", new ApprovalPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of security policies dependent on the custom role.
     */
    public MemberRoleCgBuilder dependentSecurityPolicies(ApprovalPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependentSecurityPolicies", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role description.
     */
    public MemberRoleCgBuilder description() {
        return $_field("description");
    }

    /**
     * Role description.
     */
    public MemberRoleCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL path to the role details webpage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public MemberRoleCgBuilder detailsPath() {
        return $_field("detailsPath");
    }

    /**
     * URL path to the role details webpage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public MemberRoleCgBuilder detailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web UI path to edit the custom role. Introduced in GitLab 16.11: Status: Experiment.
     */
    public MemberRoleCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Web UI path to edit the custom role. Introduced in GitLab 16.11: Status: Experiment.
     */
    public MemberRoleCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of all permissions enabled for the custom role. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MemberRoleCgBuilder enabledPermissions(Consumer<CustomizableStandardPermissionConnectionCgBuilder> selection) {
        return $_field("enabledPermissions", new CustomizableStandardPermissionConnectionCgBuilder(), selection);
    }

    /**
     * Array of all permissions enabled for the custom role. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MemberRoleCgBuilder enabledPermissions(CustomizableStandardPermissionConnectionCgBuilder selection) {
        return $_field("enabledPermissions", selection);
    }

    /**
     * Array of all permissions enabled for the custom role. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MemberRoleCgBuilder enabledPermissions(Consumer<CustomizableStandardPermissionConnectionCgBuilder> selection, Consumer<EnabledPermissionsArgs> options) {
        return $_field("enabledPermissions", new CustomizableStandardPermissionConnectionCgBuilder(), selection, new EnabledPermissionsArgs(), options);
    }

    /**
     * Array of all permissions enabled for the custom role. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MemberRoleCgBuilder enabledPermissions(CustomizableStandardPermissionConnectionCgBuilder selection, Consumer<EnabledPermissionsArgs> options) {
        return $_field("enabledPermissions", selection, new EnabledPermissionsArgs(), options);
    }

    /**
     * Role ID.
     */
    public MemberRoleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Role ID.
     */
    public MemberRoleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of times the role has been directly assigned to a group or project member. Introduced in GitLab 17.3: Status: Experiment.
     */
    public MemberRoleCgBuilder membersCount() {
        return $_field("membersCount");
    }

    /**
     * Number of times the role has been directly assigned to a group or project member. Introduced in GitLab 17.3: Status: Experiment.
     */
    public MemberRoleCgBuilder membersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("membersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role name.
     */
    public MemberRoleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Role name.
     */
    public MemberRoleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of users who have been directly assigned the role in at least one group or project. Introduced in GitLab 17.5: Status: Experiment.
     */
    public MemberRoleCgBuilder usersCount() {
        return $_field("usersCount");
    }

    /**
     * Number of users who have been directly assigned the role in at least one group or project. Introduced in GitLab 17.5: Status: Experiment.
     */
    public MemberRoleCgBuilder usersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>enabledPermissions</code>. The required ones are always parameters of the method.
     */
    public static class EnabledPermissionsArgs extends CgFieldBuilder<EnabledPermissionsArgs> {

        public EnabledPermissionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnabledPermissionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnabledPermissionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnabledPermissionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnabledPermissionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnabledPermissionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnabledPermissionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnabledPermissionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnabledPermissionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
