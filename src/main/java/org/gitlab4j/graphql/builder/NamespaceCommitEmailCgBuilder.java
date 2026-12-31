package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceCommitEmailCgBuilder extends CgTypeBuilder<NamespaceCommitEmailCgBuilder> {

    public NamespaceCommitEmailCgBuilder() {
        super("NamespaceCommitEmail");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceCommitEmailCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp the namespace commit email was created.
     */
    public NamespaceCommitEmailCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the namespace commit email was created.
     */
    public NamespaceCommitEmailCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email.
     */
    public NamespaceCommitEmailCgBuilder email(Consumer<EmailCgBuilder> selection) {
        return $_field("email", new EmailCgBuilder(), selection);
    }

    /**
     * Email.
     */
    public NamespaceCommitEmailCgBuilder email(EmailCgBuilder selection) {
        return $_field("email", selection);
    }

    /**
     * Email.
     */
    public NamespaceCommitEmailCgBuilder email(Consumer<EmailCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new EmailCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email.
     */
    public NamespaceCommitEmailCgBuilder email(EmailCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the namespace commit email.
     */
    public NamespaceCommitEmailCgBuilder id() {
        return $_field("id");
    }

    /**
     * Internal ID of the namespace commit email.
     */
    public NamespaceCommitEmailCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace.
     */
    public NamespaceCommitEmailCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace.
     */
    public NamespaceCommitEmailCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace.
     */
    public NamespaceCommitEmailCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace.
     */
    public NamespaceCommitEmailCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the namespace commit email was last updated.
     */
    public NamespaceCommitEmailCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the namespace commit email was last updated.
     */
    public NamespaceCommitEmailCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
