package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an admin member role
 */
public class AdminMemberRoleCgBuilder extends CgTypeBuilder<AdminMemberRoleCgBuilder> {

    public AdminMemberRoleCgBuilder() {
        super("AdminMemberRole");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AdminMemberRoleCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Timestamp of when the member role was created.
     */
    public AdminMemberRoleCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the member role was created.
     */
    public AdminMemberRoleCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role description.
     */
    public AdminMemberRoleCgBuilder description() {
        return $_field("description");
    }

    /**
     * Role description.
     */
    public AdminMemberRoleCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL path to the role details webpage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder detailsPath() {
        return $_field("detailsPath");
    }

    /**
     * URL path to the role details webpage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder detailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web UI path to edit the custom role. Introduced in GitLab 16.11: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Web UI path to edit the custom role. Introduced in GitLab 16.11: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of all permissions enabled for the custom role. Introduced in GitLab 17.7: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder enabledPermissions(Consumer<CustomizableAdminPermissionConnectionCgBuilder> selection) {
        return $_field("enabledPermissions", new CustomizableAdminPermissionConnectionCgBuilder(), selection);
    }

    /**
     * Array of all permissions enabled for the custom role. Introduced in GitLab 17.7: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder enabledPermissions(CustomizableAdminPermissionConnectionCgBuilder selection) {
        return $_field("enabledPermissions", selection);
    }

    /**
     * Array of all permissions enabled for the custom role. Introduced in GitLab 17.7: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder enabledPermissions(Consumer<CustomizableAdminPermissionConnectionCgBuilder> selection, Consumer<EnabledPermissionsArgs> options) {
        return $_field("enabledPermissions", new CustomizableAdminPermissionConnectionCgBuilder(), selection, new EnabledPermissionsArgs(), options);
    }

    /**
     * Array of all permissions enabled for the custom role. Introduced in GitLab 17.7: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder enabledPermissions(CustomizableAdminPermissionConnectionCgBuilder selection, Consumer<EnabledPermissionsArgs> options) {
        return $_field("enabledPermissions", selection, new EnabledPermissionsArgs(), options);
    }

    /**
     * Role ID.
     */
    public AdminMemberRoleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Role ID.
     */
    public AdminMemberRoleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LDAP admin role sync configurations that will assign the admin member role. Introduced in GitLab 18.1: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder ldapAdminRoleLinks(Consumer<LdapAdminRoleLinkConnectionCgBuilder> selection) {
        return $_field("ldapAdminRoleLinks", new LdapAdminRoleLinkConnectionCgBuilder(), selection);
    }

    /**
     * LDAP admin role sync configurations that will assign the admin member role. Introduced in GitLab 18.1: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder ldapAdminRoleLinks(LdapAdminRoleLinkConnectionCgBuilder selection) {
        return $_field("ldapAdminRoleLinks", selection);
    }

    /**
     * LDAP admin role sync configurations that will assign the admin member role. Introduced in GitLab 18.1: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder ldapAdminRoleLinks(Consumer<LdapAdminRoleLinkConnectionCgBuilder> selection, Consumer<LdapAdminRoleLinksArgs> options) {
        return $_field("ldapAdminRoleLinks", new LdapAdminRoleLinkConnectionCgBuilder(), selection, new LdapAdminRoleLinksArgs(), options);
    }

    /**
     * LDAP admin role sync configurations that will assign the admin member role. Introduced in GitLab 18.1: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder ldapAdminRoleLinks(LdapAdminRoleLinkConnectionCgBuilder selection, Consumer<LdapAdminRoleLinksArgs> options) {
        return $_field("ldapAdminRoleLinks", selection, new LdapAdminRoleLinksArgs(), options);
    }

    /**
     * Role name.
     */
    public AdminMemberRoleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Role name.
     */
    public AdminMemberRoleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of users who have been directly assigned the admin member role. Introduced in GitLab 17.5: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder usersCount() {
        return $_field("usersCount");
    }

    /**
     * Number of users who have been directly assigned the admin member role. Introduced in GitLab 17.5: Status: Experiment.
     */
    public AdminMemberRoleCgBuilder usersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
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

    /**
     * Arguments of <code>ldapAdminRoleLinks</code>. The required ones are always parameters of the method.
     */
    public static class LdapAdminRoleLinksArgs extends CgFieldBuilder<LdapAdminRoleLinksArgs> {

        public LdapAdminRoleLinksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LdapAdminRoleLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LdapAdminRoleLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LdapAdminRoleLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LdapAdminRoleLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LdapAdminRoleLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LdapAdminRoleLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LdapAdminRoleLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LdapAdminRoleLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
