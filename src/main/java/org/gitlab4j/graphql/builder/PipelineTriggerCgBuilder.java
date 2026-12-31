package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineTriggerCgBuilder extends CgTypeBuilder<PipelineTriggerCgBuilder> {

    public PipelineTriggerCgBuilder() {
        super("PipelineTrigger");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineTriggerCgBuilder $_addAllFields() {
        $_field("canAccessProject");
        $_field("description");
        $_field("expiresAt");
        $_field("hasTokenExposed");
        $_field("id");
        $_field("lastUsed");
        $_field("token");
        return this;
    }

    /**
     * Indicates if the pipeline trigger token has access to the project.
     */
    public PipelineTriggerCgBuilder canAccessProject() {
        return $_field("canAccessProject");
    }

    /**
     * Indicates if the pipeline trigger token has access to the project.
     */
    public PipelineTriggerCgBuilder canAccessProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canAccessProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the pipeline trigger token expires.
     */
    public PipelineTriggerCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Timestamp of when the pipeline trigger token expires.
     */
    public PipelineTriggerCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the token is exposed.
     */
    public PipelineTriggerCgBuilder hasTokenExposed() {
        return $_field("hasTokenExposed");
    }

    /**
     * Indicates if the token is exposed.
     */
    public PipelineTriggerCgBuilder hasTokenExposed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasTokenExposed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last usage of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder lastUsed() {
        return $_field("lastUsed");
    }

    /**
     * Timestamp of the last usage of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder lastUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Owner of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder owner(Consumer<UserCoreCgBuilder> selection) {
        return $_field("owner", new UserCoreCgBuilder(), selection);
    }

    /**
     * Owner of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder owner(UserCoreCgBuilder selection) {
        return $_field("owner", selection);
    }

    /**
     * Owner of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder owner(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("owner", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Owner of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder owner(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("owner", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder token() {
        return $_field("token");
    }

    /**
     * Value of the pipeline trigger token.
     */
    public PipelineTriggerCgBuilder token(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("token", new CgFieldBuilder.WithoutArgs(), options);
    }
}
