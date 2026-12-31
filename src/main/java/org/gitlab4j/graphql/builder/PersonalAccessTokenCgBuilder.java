package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Personal access token.
 */
public class PersonalAccessTokenCgBuilder extends CgTypeBuilder<PersonalAccessTokenCgBuilder> {

    public PersonalAccessTokenCgBuilder() {
        super("PersonalAccessToken");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PersonalAccessTokenCgBuilder $_addAllFields() {
        $_field("active");
        $_field("createdAt");
        $_field("description");
        $_field("expiresAt");
        $_field("granular");
        $_field("id");
        $_field("lastUsedAt");
        $_field("lastUsedIps");
        $_field("name");
        $_field("revoked");
        $_field("sudo");
        return this;
    }

    /**
     * Whether the personal access token is active.
     */
    public PersonalAccessTokenCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the personal access token is active.
     */
    public PersonalAccessTokenCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the personal access token was created.
     */
    public PersonalAccessTokenCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the personal access token was created.
     */
    public PersonalAccessTokenCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the personal access token.
     */
    public PersonalAccessTokenCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the personal access token.
     */
    public PersonalAccessTokenCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of when the personal access token expires.
     */
    public PersonalAccessTokenCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Date of when the personal access token expires.
     */
    public PersonalAccessTokenCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the personal access token is granular.
     */
    public PersonalAccessTokenCgBuilder granular() {
        return $_field("granular");
    }

    /**
     * Whether the personal access token is granular.
     */
    public PersonalAccessTokenCgBuilder granular(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("granular", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the personal access token.
     */
    public PersonalAccessTokenCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the personal access token.
     */
    public PersonalAccessTokenCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the personal access token was last used.
     */
    public PersonalAccessTokenCgBuilder lastUsedAt() {
        return $_field("lastUsedAt");
    }

    /**
     * Timestamp of when the personal access token was last used.
     */
    public PersonalAccessTokenCgBuilder lastUsedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUsedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Five most recent unique IP addresses that authenticated with the personal access token.
     */
    public PersonalAccessTokenCgBuilder lastUsedIps() {
        return $_field("lastUsedIps");
    }

    /**
     * Five most recent unique IP addresses that authenticated with the personal access token.
     */
    public PersonalAccessTokenCgBuilder lastUsedIps(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUsedIps", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the personal access token.
     */
    public PersonalAccessTokenCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the personal access token.
     */
    public PersonalAccessTokenCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the personal access token has been revoked.
     */
    public PersonalAccessTokenCgBuilder revoked() {
        return $_field("revoked");
    }

    /**
     * Whether the personal access token has been revoked.
     */
    public PersonalAccessTokenCgBuilder revoked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revoked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of scopes applied to a personal access token.
     */
    public PersonalAccessTokenCgBuilder scopes(Consumer<PersonalAccessTokenScopeCgBuilder> selection) {
        return $_field("scopes", new PersonalAccessTokenScopeCgBuilder(), selection);
    }

    /**
     * List of scopes applied to a personal access token.
     */
    public PersonalAccessTokenCgBuilder scopes(PersonalAccessTokenScopeCgBuilder selection) {
        return $_field("scopes", selection);
    }

    /**
     * List of scopes applied to a personal access token.
     */
    public PersonalAccessTokenCgBuilder scopes(Consumer<PersonalAccessTokenScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scopes", new PersonalAccessTokenScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of scopes applied to a personal access token.
     */
    public PersonalAccessTokenCgBuilder scopes(PersonalAccessTokenScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scopes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the personal access token can impersonate other users with sudo.
     */
    public PersonalAccessTokenCgBuilder sudo() {
        return $_field("sudo");
    }

    /**
     * Whether the personal access token can impersonate other users with sudo.
     */
    public PersonalAccessTokenCgBuilder sudo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sudo", new CgFieldBuilder.WithoutArgs(), options);
    }
}
