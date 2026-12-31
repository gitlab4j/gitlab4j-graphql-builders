package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineMinimalAccessCgBuilder extends CgTypeBuilder<PipelineMinimalAccessCgBuilder> {

    public PipelineMinimalAccessCgBuilder() {
        super("PipelineMinimalAccess");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineMinimalAccessCgBuilder $_addAllFields() {
        $_field("id");
        $_field("iid");
        $_field("path");
        return this;
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineMinimalAccessCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineMinimalAccessCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineMinimalAccessCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineMinimalAccessCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the pipeline.
     */
    public PipelineMinimalAccessCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the pipeline.
     */
    public PipelineMinimalAccessCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the pipeline.
     */
    public PipelineMinimalAccessCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the pipeline.
     */
    public PipelineMinimalAccessCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative path to the pipeline's page.
     */
    public PipelineMinimalAccessCgBuilder path() {
        return $_field("path");
    }

    /**
     * Relative path to the pipeline's page.
     */
    public PipelineMinimalAccessCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineMinimalAccessCgBuilder project(Consumer<ProjectInterfaceCgBuilder> selection) {
        return $_field("project", new ProjectInterfaceCgBuilder(), selection);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineMinimalAccessCgBuilder project(ProjectInterfaceCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineMinimalAccessCgBuilder project(Consumer<ProjectInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineMinimalAccessCgBuilder project(ProjectInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline user.
     */
    public PipelineMinimalAccessCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Pipeline user.
     */
    public PipelineMinimalAccessCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Pipeline user.
     */
    public PipelineMinimalAccessCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline user.
     */
    public PipelineMinimalAccessCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
