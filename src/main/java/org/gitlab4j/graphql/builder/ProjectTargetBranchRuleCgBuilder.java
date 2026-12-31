package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectTargetBranchRuleCgBuilder extends CgTypeBuilder<ProjectTargetBranchRuleCgBuilder> {

    public ProjectTargetBranchRuleCgBuilder() {
        super("ProjectTargetBranchRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectTargetBranchRuleCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("name");
        $_field("targetBranch");
        return this;
    }

    /**
     * Timestamp of when the target branch rule was created.
     */
    public ProjectTargetBranchRuleCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the target branch rule was created.
     */
    public ProjectTargetBranchRuleCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the target branch rule.
     */
    public ProjectTargetBranchRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the target branch rule.
     */
    public ProjectTargetBranchRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the target branch rule.
     */
    public ProjectTargetBranchRuleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the target branch rule.
     */
    public ProjectTargetBranchRuleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target branch for the target branch rule.
     */
    public ProjectTargetBranchRuleCgBuilder targetBranch() {
        return $_field("targetBranch");
    }

    /**
     * Target branch for the target branch rule.
     */
    public ProjectTargetBranchRuleCgBuilder targetBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetBranch", new CgFieldBuilder.WithoutArgs(), options);
    }
}
