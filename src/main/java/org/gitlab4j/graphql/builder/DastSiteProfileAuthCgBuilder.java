package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * DastSiteProfile authentication
 */
public class DastSiteProfileAuthCgBuilder extends CgTypeBuilder<DastSiteProfileAuthCgBuilder> {

    public DastSiteProfileAuthCgBuilder() {
        super("DastSiteProfileAuth");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastSiteProfileAuthCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("password");
        $_field("passwordField");
        $_field("submitField");
        $_field("url");
        $_field("username");
        $_field("usernameField");
        return this;
    }

    /**
     * Indicates whether authentication is enabled.
     */
    public DastSiteProfileAuthCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether authentication is enabled.
     */
    public DastSiteProfileAuthCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Redacted password to authenticate with on the target website.
     */
    public DastSiteProfileAuthCgBuilder password() {
        return $_field("password");
    }

    /**
     * Redacted password to authenticate with on the target website.
     */
    public DastSiteProfileAuthCgBuilder password(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("password", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of password field at the sign-in HTML form.
     */
    public DastSiteProfileAuthCgBuilder passwordField() {
        return $_field("passwordField");
    }

    /**
     * Name of password field at the sign-in HTML form.
     */
    public DastSiteProfileAuthCgBuilder passwordField(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("passwordField", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or ID of sign-in submit button at the sign-in HTML form.
     */
    public DastSiteProfileAuthCgBuilder submitField() {
        return $_field("submitField");
    }

    /**
     * Name or ID of sign-in submit button at the sign-in HTML form.
     */
    public DastSiteProfileAuthCgBuilder submitField(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("submitField", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The URL of the page containing the sign-in HTML form on the target website.
     */
    public DastSiteProfileAuthCgBuilder url() {
        return $_field("url");
    }

    /**
     * The URL of the page containing the sign-in HTML form on the target website.
     */
    public DastSiteProfileAuthCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username to authenticate with on the target website.
     */
    public DastSiteProfileAuthCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username to authenticate with on the target website.
     */
    public DastSiteProfileAuthCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of username field at the sign-in HTML form.
     */
    public DastSiteProfileAuthCgBuilder usernameField() {
        return $_field("usernameField");
    }

    /**
     * Name of username field at the sign-in HTML form.
     */
    public DastSiteProfileAuthCgBuilder usernameField(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usernameField", new CgFieldBuilder.WithoutArgs(), options);
    }
}
