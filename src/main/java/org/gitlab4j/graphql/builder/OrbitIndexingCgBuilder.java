package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Indexing state of a group or project in Orbit.
 */
public class OrbitIndexingCgBuilder extends CgTypeBuilder<OrbitIndexingCgBuilder> {

    public OrbitIndexingCgBuilder() {
        super("OrbitIndexing");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitIndexingCgBuilder $_addAllFields() {
        $_field("state");
        return this;
    }

    /**
     * Indexing state of each area.
     */
    public OrbitIndexingCgBuilder areas(Consumer<OrbitIndexingAreaCgBuilder> selection) {
        return $_field("areas", new OrbitIndexingAreaCgBuilder(), selection);
    }

    /**
     * Indexing state of each area.
     */
    public OrbitIndexingCgBuilder areas(OrbitIndexingAreaCgBuilder selection) {
        return $_field("areas", selection);
    }

    /**
     * Indexing state of each area.
     */
    public OrbitIndexingCgBuilder areas(Consumer<OrbitIndexingAreaCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("areas", new OrbitIndexingAreaCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing state of each area.
     */
    public OrbitIndexingCgBuilder areas(OrbitIndexingAreaCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("areas", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when Orbit last completed indexing of the group or project. Null until the first indexing run completes, and when Orbit is not available to the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitIndexingCgBuilder lastCompletedAt() {
        return $_field("lastCompletedAt");
    }

    /**
     * Timestamp when Orbit last completed indexing of the group or project. Null until the first indexing run completes, and when Orbit is not available to the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitIndexingCgBuilder lastCompletedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastCompletedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing progress of the projects in the group or project.
     */
    public OrbitIndexingCgBuilder projects(Consumer<OrbitIndexingProjectsCgBuilder> selection) {
        return $_field("projects", new OrbitIndexingProjectsCgBuilder(), selection);
    }

    /**
     * Indexing progress of the projects in the group or project.
     */
    public OrbitIndexingCgBuilder projects(OrbitIndexingProjectsCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Indexing progress of the projects in the group or project.
     */
    public OrbitIndexingCgBuilder projects(Consumer<OrbitIndexingProjectsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projects", new OrbitIndexingProjectsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing progress of the projects in the group or project.
     */
    public OrbitIndexingCgBuilder projects(OrbitIndexingProjectsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projects", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing state of the group or project.
     */
    public OrbitIndexingCgBuilder state() {
        return $_field("state");
    }

    /**
     * Indexing state of the group or project.
     */
    public OrbitIndexingCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }
}
