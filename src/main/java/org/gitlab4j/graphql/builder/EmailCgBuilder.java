package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class EmailCgBuilder extends CgTypeBuilder<EmailCgBuilder> {

    public EmailCgBuilder() {
        super("Email");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EmailCgBuilder $_addAllFields() {
        $_field("confirmedAt");
        $_field("createdAt");
        $_field("email");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp the email was confirmed.
     */
    public EmailCgBuilder confirmedAt() {
        return $_field("confirmedAt");
    }

    /**
     * Timestamp the email was confirmed.
     */
    public EmailCgBuilder confirmedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confirmedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the email was created.
     */
    public EmailCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the email was created.
     */
    public EmailCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email address.
     */
    public EmailCgBuilder email() {
        return $_field("email");
    }

    /**
     * Email address.
     */
    public EmailCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the email.
     */
    public EmailCgBuilder id() {
        return $_field("id");
    }

    /**
     * Internal ID of the email.
     */
    public EmailCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the email was last updated.
     */
    public EmailCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the email was last updated.
     */
    public EmailCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
