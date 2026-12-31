package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents signing information for a commit
 */
public class CommitSignatureCgBuilder extends CgTypeBuilder<CommitSignatureCgBuilder> {

    public CommitSignatureCgBuilder() {
        super("CommitSignature");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CommitSignatureCgBuilder $_addAllFields() {
        $_field("commitSha");
        $_field("verificationStatus");
        return this;
    }

    /**
     * SHA of the associated commit.
     */
    public CommitSignatureCgBuilder commitSha() {
        return $_field("commitSha");
    }

    /**
     * SHA of the associated commit.
     */
    public CommitSignatureCgBuilder commitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the associated commit.
     */
    public CommitSignatureCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the associated commit.
     */
    public CommitSignatureCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the associated commit.
     */
    public CommitSignatureCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the associated commit.
     */
    public CommitSignatureCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates verification status of the associated key or certificate.
     */
    public CommitSignatureCgBuilder verificationStatus() {
        return $_field("verificationStatus");
    }

    /**
     * Indicates verification status of the associated key or certificate.
     */
    public CommitSignatureCgBuilder verificationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CommitSignatureCgBuilder $_onGpgSignature(Consumer<GpgSignatureCgBuilder> selection) {
        return $_on(new GpgSignatureCgBuilder(), selection);
    }

    public CommitSignatureCgBuilder $_onGpgSignature(GpgSignatureCgBuilder selection) {
        return $_on(selection);
    }

    public CommitSignatureCgBuilder $_onSshSignature(Consumer<SshSignatureCgBuilder> selection) {
        return $_on(new SshSignatureCgBuilder(), selection);
    }

    public CommitSignatureCgBuilder $_onSshSignature(SshSignatureCgBuilder selection) {
        return $_on(selection);
    }

    public CommitSignatureCgBuilder $_onX509Signature(Consumer<X509SignatureCgBuilder> selection) {
        return $_on(new X509SignatureCgBuilder(), selection);
    }

    public CommitSignatureCgBuilder $_onX509Signature(X509SignatureCgBuilder selection) {
        return $_on(selection);
    }
}
