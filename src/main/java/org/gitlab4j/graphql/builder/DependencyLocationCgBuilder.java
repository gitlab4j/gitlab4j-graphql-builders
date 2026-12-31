package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Location of a software dependency within a project.
 */
public class DependencyLocationCgBuilder extends CgTypeBuilder<DependencyLocationCgBuilder> {

    public DependencyLocationCgBuilder() {
        super("DependencyLocation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyLocationCgBuilder $_addAllFields() {
        $_field("hasDependencyPaths");
        $_field("occurrenceId");
        return this;
    }

    /**
     * Indicates whether the dependency has any dependency paths.
     */
    public DependencyLocationCgBuilder hasDependencyPaths() {
        return $_field("hasDependencyPaths");
    }

    /**
     * Indicates whether the dependency has any dependency paths.
     */
    public DependencyLocationCgBuilder hasDependencyPaths(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasDependencyPaths", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyLocationCgBuilder location(Consumer<LocationCgBuilder> selection) {
        return $_field("location", new LocationCgBuilder(), selection);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyLocationCgBuilder location(LocationCgBuilder selection) {
        return $_field("location", selection);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyLocationCgBuilder location(Consumer<LocationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new LocationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about where the dependency is located.
     */
    public DependencyLocationCgBuilder location(LocationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the SBOM occurrence.
     */
    public DependencyLocationCgBuilder occurrenceId() {
        return $_field("occurrenceId");
    }

    /**
     * Global ID of the SBOM occurrence.
     */
    public DependencyLocationCgBuilder occurrenceId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("occurrenceId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project containing the dependency.
     */
    public DependencyLocationCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project containing the dependency.
     */
    public DependencyLocationCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project containing the dependency.
     */
    public DependencyLocationCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project containing the dependency.
     */
    public DependencyLocationCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
