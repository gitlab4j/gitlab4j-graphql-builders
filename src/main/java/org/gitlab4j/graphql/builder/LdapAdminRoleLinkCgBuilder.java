package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an instance-level LDAP link.
 */
public class LdapAdminRoleLinkCgBuilder extends CgTypeBuilder<LdapAdminRoleLinkCgBuilder> {

    public LdapAdminRoleLinkCgBuilder() {
        super("LdapAdminRoleLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LdapAdminRoleLinkCgBuilder $_addAllFields() {
        $_field("cn");
        $_field("createdAt");
        $_field("filter");
        $_field("id");
        $_field("lastSuccessfulSyncAt");
        $_field("syncEndedAt");
        $_field("syncError");
        $_field("syncStartedAt");
        $_field("syncStatus");
        return this;
    }

    /**
     * Custom admin member role.
     */
    public LdapAdminRoleLinkCgBuilder adminMemberRole(Consumer<AdminMemberRoleCgBuilder> selection) {
        return $_field("adminMemberRole", new AdminMemberRoleCgBuilder(), selection);
    }

    /**
     * Custom admin member role.
     */
    public LdapAdminRoleLinkCgBuilder adminMemberRole(AdminMemberRoleCgBuilder selection) {
        return $_field("adminMemberRole", selection);
    }

    /**
     * Custom admin member role.
     */
    public LdapAdminRoleLinkCgBuilder adminMemberRole(Consumer<AdminMemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminMemberRole", new AdminMemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom admin member role.
     */
    public LdapAdminRoleLinkCgBuilder adminMemberRole(AdminMemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminMemberRole", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Common Name (CN) of the LDAP group.
     */
    public LdapAdminRoleLinkCgBuilder cn() {
        return $_field("cn");
    }

    /**
     * Common Name (CN) of the LDAP group.
     */
    public LdapAdminRoleLinkCgBuilder cn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the role link was created.
     */
    public LdapAdminRoleLinkCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the role link was created.
     */
    public LdapAdminRoleLinkCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Search filter for the LDAP group.
     */
    public LdapAdminRoleLinkCgBuilder filter() {
        return $_field("filter");
    }

    /**
     * Search filter for the LDAP group.
     */
    public LdapAdminRoleLinkCgBuilder filter(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filter", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the LDAP link.
     */
    public LdapAdminRoleLinkCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the LDAP link.
     */
    public LdapAdminRoleLinkCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last successful sync.
     */
    public LdapAdminRoleLinkCgBuilder lastSuccessfulSyncAt() {
        return $_field("lastSuccessfulSyncAt");
    }

    /**
     * Timestamp of the last successful sync.
     */
    public LdapAdminRoleLinkCgBuilder lastSuccessfulSyncAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSuccessfulSyncAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LDAP provider for the LDAP link.
     */
    public LdapAdminRoleLinkCgBuilder provider(Consumer<LdapProviderCgBuilder> selection) {
        return $_field("provider", new LdapProviderCgBuilder(), selection);
    }

    /**
     * LDAP provider for the LDAP link.
     */
    public LdapAdminRoleLinkCgBuilder provider(LdapProviderCgBuilder selection) {
        return $_field("provider", selection);
    }

    /**
     * LDAP provider for the LDAP link.
     */
    public LdapAdminRoleLinkCgBuilder provider(Consumer<LdapProviderCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("provider", new LdapProviderCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LDAP provider for the LDAP link.
     */
    public LdapAdminRoleLinkCgBuilder provider(LdapProviderCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("provider", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the last sync ended.
     */
    public LdapAdminRoleLinkCgBuilder syncEndedAt() {
        return $_field("syncEndedAt");
    }

    /**
     * Timestamp of when the last sync ended.
     */
    public LdapAdminRoleLinkCgBuilder syncEndedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("syncEndedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message if the sync has failed.
     */
    public LdapAdminRoleLinkCgBuilder syncError() {
        return $_field("syncError");
    }

    /**
     * Error message if the sync has failed.
     */
    public LdapAdminRoleLinkCgBuilder syncError(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("syncError", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the last sync started.
     */
    public LdapAdminRoleLinkCgBuilder syncStartedAt() {
        return $_field("syncStartedAt");
    }

    /**
     * Timestamp of when the last sync started.
     */
    public LdapAdminRoleLinkCgBuilder syncStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("syncStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the last sync.
     */
    public LdapAdminRoleLinkCgBuilder syncStatus() {
        return $_field("syncStatus");
    }

    /**
     * Status of the last sync.
     */
    public LdapAdminRoleLinkCgBuilder syncStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("syncStatus", new CgFieldBuilder.WithoutArgs(), options);
    }
}
