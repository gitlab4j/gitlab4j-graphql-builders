package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectStatisticsRedirectCgBuilder extends CgTypeBuilder<ProjectStatisticsRedirectCgBuilder> {

    public ProjectStatisticsRedirectCgBuilder() {
        super("ProjectStatisticsRedirect");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectStatisticsRedirectCgBuilder $_addAllFields() {
        $_field("buildArtifacts");
        $_field("containerRegistry");
        $_field("packages");
        $_field("repository");
        $_field("snippets");
        $_field("wiki");
        return this;
    }

    /**
     * Redirection Route for job_artifacts.
     */
    public ProjectStatisticsRedirectCgBuilder buildArtifacts() {
        return $_field("buildArtifacts");
    }

    /**
     * Redirection Route for job_artifacts.
     */
    public ProjectStatisticsRedirectCgBuilder buildArtifacts(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buildArtifacts", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Redirection Route for container_registry.
     */
    public ProjectStatisticsRedirectCgBuilder containerRegistry() {
        return $_field("containerRegistry");
    }

    /**
     * Redirection Route for container_registry.
     */
    public ProjectStatisticsRedirectCgBuilder containerRegistry(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerRegistry", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Redirection Route for packages.
     */
    public ProjectStatisticsRedirectCgBuilder packages() {
        return $_field("packages");
    }

    /**
     * Redirection Route for packages.
     */
    public ProjectStatisticsRedirectCgBuilder packages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Redirection Route for repository.
     */
    public ProjectStatisticsRedirectCgBuilder repository() {
        return $_field("repository");
    }

    /**
     * Redirection Route for repository.
     */
    public ProjectStatisticsRedirectCgBuilder repository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Redirection Route for snippets.
     */
    public ProjectStatisticsRedirectCgBuilder snippets() {
        return $_field("snippets");
    }

    /**
     * Redirection Route for snippets.
     */
    public ProjectStatisticsRedirectCgBuilder snippets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snippets", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Redirection Route for wiki.
     */
    public ProjectStatisticsRedirectCgBuilder wiki() {
        return $_field("wiki");
    }

    /**
     * Redirection Route for wiki.
     */
    public ProjectStatisticsRedirectCgBuilder wiki(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("wiki", new CgFieldBuilder.WithoutArgs(), options);
    }
}
