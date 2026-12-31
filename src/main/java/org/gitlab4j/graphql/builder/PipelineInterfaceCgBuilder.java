package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineInterfaceCgBuilder extends CgTypeBuilder<PipelineInterfaceCgBuilder> {

    public PipelineInterfaceCgBuilder() {
        super("PipelineInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineInterfaceCgBuilder $_addAllFields() {
        $_field("id");
        $_field("iid");
        $_field("path");
        return this;
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineInterfaceCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineInterfaceCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineInterfaceCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineInterfaceCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the pipeline.
     */
    public PipelineInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the pipeline.
     */
    public PipelineInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the pipeline.
     */
    public PipelineInterfaceCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the pipeline.
     */
    public PipelineInterfaceCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative path to the pipeline's page.
     */
    public PipelineInterfaceCgBuilder path() {
        return $_field("path");
    }

    /**
     * Relative path to the pipeline's page.
     */
    public PipelineInterfaceCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineInterfaceCgBuilder project(Consumer<ProjectInterfaceCgBuilder> selection) {
        return $_field("project", new ProjectInterfaceCgBuilder(), selection);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineInterfaceCgBuilder project(ProjectInterfaceCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineInterfaceCgBuilder project(Consumer<ProjectInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineInterfaceCgBuilder project(ProjectInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline user.
     */
    public PipelineInterfaceCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Pipeline user.
     */
    public PipelineInterfaceCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Pipeline user.
     */
    public PipelineInterfaceCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline user.
     */
    public PipelineInterfaceCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public PipelineInterfaceCgBuilder $_onPipeline(Consumer<PipelineCgBuilder> selection) {
        return $_on(new PipelineCgBuilder(), selection);
    }

    public PipelineInterfaceCgBuilder $_onPipeline(PipelineCgBuilder selection) {
        return $_on(selection);
    }

    public PipelineInterfaceCgBuilder $_onPipelineMinimalAccess(Consumer<PipelineMinimalAccessCgBuilder> selection) {
        return $_on(new PipelineMinimalAccessCgBuilder(), selection);
    }

    public PipelineInterfaceCgBuilder $_onPipelineMinimalAccess(PipelineMinimalAccessCgBuilder selection) {
        return $_on(selection);
    }
}
