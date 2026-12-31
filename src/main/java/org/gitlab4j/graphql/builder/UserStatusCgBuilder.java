package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UserStatusCgBuilder extends CgTypeBuilder<UserStatusCgBuilder> {

    public UserStatusCgBuilder() {
        super("UserStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserStatusCgBuilder $_addAllFields() {
        $_field("availability");
        $_field("clearStatusAt");
        $_field("disabledForDuoUsage");
        $_field("disabledForDuoUsageReason");
        $_field("emoji");
        $_field("message");
        $_field("messageHtml");
        return this;
    }

    /**
     * User availability status.
     */
    public UserStatusCgBuilder availability() {
        return $_field("availability");
    }

    /**
     * User availability status.
     */
    public UserStatusCgBuilder availability(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availability", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the status should be automatically cleared.
     */
    public UserStatusCgBuilder clearStatusAt() {
        return $_field("clearStatusAt");
    }

    /**
     * Timestamp when the status should be automatically cleared.
     */
    public UserStatusCgBuilder clearStatusAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clearStatusAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the user is disabled for assignment in Duo features.
     */
    public UserStatusCgBuilder disabledForDuoUsage() {
        return $_field("disabledForDuoUsage");
    }

    /**
     * Indicates if the user is disabled for assignment in Duo features.
     */
    public UserStatusCgBuilder disabledForDuoUsage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("disabledForDuoUsage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason why the user is disabled for assignment in Duo features.
     */
    public UserStatusCgBuilder disabledForDuoUsageReason() {
        return $_field("disabledForDuoUsageReason");
    }

    /**
     * Reason why the user is disabled for assignment in Duo features.
     */
    public UserStatusCgBuilder disabledForDuoUsageReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("disabledForDuoUsageReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * String representation of emoji.
     */
    public UserStatusCgBuilder emoji() {
        return $_field("emoji");
    }

    /**
     * String representation of emoji.
     */
    public UserStatusCgBuilder emoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User status message.
     */
    public UserStatusCgBuilder message() {
        return $_field("message");
    }

    /**
     * User status message.
     */
    public UserStatusCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML of the user status message
     */
    public UserStatusCgBuilder messageHtml() {
        return $_field("messageHtml");
    }

    /**
     * HTML of the user status message
     */
    public UserStatusCgBuilder messageHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("messageHtml", new CgFieldBuilder.WithoutArgs(), options);
    }
}
