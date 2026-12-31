package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input type for DastSiteProfile authentication
 */
public class DastSiteProfileAuthInputCgBuilder extends CgInputBuilder<DastSiteProfileAuthInputCgBuilder> {

    public DastSiteProfileAuthInputCgBuilder() {
        super("DastSiteProfileAuthInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DastSiteProfileAuthInputCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("url");
        $_field("usernameField");
        $_field("passwordField");
        $_field("username");
        $_field("password");
        $_field("submitField");
        return this;
    }

    /**
     * Indicates whether authentication is enabled.
     */
    public DastSiteProfileAuthInputCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether authentication is enabled.
     */
    public DastSiteProfileAuthInputCgBuilder enabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("enabled", options);
    }

    /**
     * The URL of the page containing the sign-in HTML form on the target website.
     */
    public DastSiteProfileAuthInputCgBuilder url() {
        return $_field("url");
    }

    /**
     * The URL of the page containing the sign-in HTML form on the target website.
     */
    public DastSiteProfileAuthInputCgBuilder url(Consumer<CgInputFieldBuilder> options) {
        return $_field("url", options);
    }

    /**
     * Name of username field at the sign-in HTML form.
     */
    public DastSiteProfileAuthInputCgBuilder usernameField() {
        return $_field("usernameField");
    }

    /**
     * Name of username field at the sign-in HTML form.
     */
    public DastSiteProfileAuthInputCgBuilder usernameField(Consumer<CgInputFieldBuilder> options) {
        return $_field("usernameField", options);
    }

    /**
     * Name of password field at the sign-in HTML form.
     */
    public DastSiteProfileAuthInputCgBuilder passwordField() {
        return $_field("passwordField");
    }

    /**
     * Name of password field at the sign-in HTML form.
     */
    public DastSiteProfileAuthInputCgBuilder passwordField(Consumer<CgInputFieldBuilder> options) {
        return $_field("passwordField", options);
    }

    /**
     * Username to authenticate with on the target.
     */
    public DastSiteProfileAuthInputCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username to authenticate with on the target.
     */
    public DastSiteProfileAuthInputCgBuilder username(Consumer<CgInputFieldBuilder> options) {
        return $_field("username", options);
    }

    /**
     * Password to authenticate with on the target.
     */
    public DastSiteProfileAuthInputCgBuilder password() {
        return $_field("password");
    }

    /**
     * Password to authenticate with on the target.
     */
    public DastSiteProfileAuthInputCgBuilder password(Consumer<CgInputFieldBuilder> options) {
        return $_field("password", options);
    }

    /**
     * Name or ID of sign-in submit button at the sign-in HTML form.
     */
    public DastSiteProfileAuthInputCgBuilder submitField() {
        return $_field("submitField");
    }

    /**
     * Name or ID of sign-in submit button at the sign-in HTML form.
     */
    public DastSiteProfileAuthInputCgBuilder submitField(Consumer<CgInputFieldBuilder> options) {
        return $_field("submitField", options);
    }
}
