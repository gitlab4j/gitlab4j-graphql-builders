package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response of security policy creation.
 */
public class PolicyProjectCreatedCgBuilder extends CgTypeBuilder<PolicyProjectCreatedCgBuilder> {

    public PolicyProjectCreatedCgBuilder() {
        super("PolicyProjectCreated");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyProjectCreatedCgBuilder $_addAllFields() {
        $_field("errors");
        $_field("status");
        return this;
    }

    /**
     * Error messages in case status is :error. Deprecated in GitLab 17.5: Use errors instead.
     *
     * @deprecated Use errors instead. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public PolicyProjectCreatedCgBuilder errorMessage() {
        return $_field("errorMessage");
    }

    /**
     * Error messages in case status is :error. Deprecated in GitLab 17.5: Use errors instead.
     *
     * @deprecated Use errors instead. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public PolicyProjectCreatedCgBuilder errorMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errorMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error messages in case status is :error.
     */
    public PolicyProjectCreatedCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Error messages in case status is :error.
     */
    public PolicyProjectCreatedCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security Policy Project that was created.
     */
    public PolicyProjectCreatedCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Security Policy Project that was created.
     */
    public PolicyProjectCreatedCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Security Policy Project that was created.
     */
    public PolicyProjectCreatedCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security Policy Project that was created.
     */
    public PolicyProjectCreatedCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the creation of the security policy project.
     */
    public PolicyProjectCreatedCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the creation of the security policy project.
     */
    public PolicyProjectCreatedCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
