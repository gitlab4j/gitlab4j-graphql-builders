package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the source of a security policy belonging to a project
 */
public class ProjectSecurityPolicySourceCgBuilder extends CgTypeBuilder<ProjectSecurityPolicySourceCgBuilder> {

    public ProjectSecurityPolicySourceCgBuilder() {
        super("ProjectSecurityPolicySource");
    }

    /**
     * Project the policy is associated with.
     */
    public ProjectSecurityPolicySourceCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the policy is associated with.
     */
    public ProjectSecurityPolicySourceCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the policy is associated with.
     */
    public ProjectSecurityPolicySourceCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the policy is associated with.
     */
    public ProjectSecurityPolicySourceCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
