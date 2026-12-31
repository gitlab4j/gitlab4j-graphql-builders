package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Indexing progress of the projects in a group or project.
 */
public class OrbitIndexingProjectsCgBuilder extends CgTypeBuilder<OrbitIndexingProjectsCgBuilder> {

    public OrbitIndexingProjectsCgBuilder() {
        super("OrbitIndexingProjects");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitIndexingProjectsCgBuilder $_addAllFields() {
        $_field("gaps");
        $_field("indexed");
        $_field("totalKnown");
        return this;
    }

    /**
     * Number of projects that are not indexed.
     */
    public OrbitIndexingProjectsCgBuilder gaps() {
        return $_field("gaps");
    }

    /**
     * Number of projects that are not indexed.
     */
    public OrbitIndexingProjectsCgBuilder gaps(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gaps", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexed projects.
     */
    public OrbitIndexingProjectsCgBuilder indexed() {
        return $_field("indexed");
    }

    /**
     * Number of indexed projects.
     */
    public OrbitIndexingProjectsCgBuilder indexed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("indexed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects that are not indexed. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitIndexingProjectsCgBuilder notIndexed() {
        return $_field("notIndexed");
    }

    /**
     * Number of projects that are not indexed. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitIndexingProjectsCgBuilder notIndexed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notIndexed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects known to Orbit. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitIndexingProjectsCgBuilder total() {
        return $_field("total");
    }

    /**
     * Number of projects known to Orbit. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitIndexingProjectsCgBuilder total(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects known to Orbit.
     */
    public OrbitIndexingProjectsCgBuilder totalKnown() {
        return $_field("totalKnown");
    }

    /**
     * Number of projects known to Orbit.
     */
    public OrbitIndexingProjectsCgBuilder totalKnown(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalKnown", new CgFieldBuilder.WithoutArgs(), options);
    }
}
