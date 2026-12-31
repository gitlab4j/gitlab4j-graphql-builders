package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Indexing status of a group or project in Orbit.
 */
public class OrbitIndexingStatusCgBuilder extends CgTypeBuilder<OrbitIndexingStatusCgBuilder> {

    public OrbitIndexingStatusCgBuilder() {
        super("OrbitIndexingStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitIndexingStatusCgBuilder $_addAllFields() {
        $_field("phase");
        return this;
    }

    /**
     * Indexing status of each domain.
     */
    public OrbitIndexingStatusCgBuilder domains(Consumer<OrbitIndexingDomainCgBuilder> selection) {
        return $_field("domains", new OrbitIndexingDomainCgBuilder(), selection);
    }

    /**
     * Indexing status of each domain.
     */
    public OrbitIndexingStatusCgBuilder domains(OrbitIndexingDomainCgBuilder selection) {
        return $_field("domains", selection);
    }

    /**
     * Indexing status of each domain.
     */
    public OrbitIndexingStatusCgBuilder domains(Consumer<OrbitIndexingDomainCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("domains", new OrbitIndexingDomainCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing status of each domain.
     */
    public OrbitIndexingStatusCgBuilder domains(OrbitIndexingDomainCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("domains", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing phase of the group or project.
     */
    public OrbitIndexingStatusCgBuilder phase() {
        return $_field("phase");
    }

    /**
     * Indexing phase of the group or project.
     */
    public OrbitIndexingStatusCgBuilder phase(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("phase", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing progress of the projects in the group or project.
     */
    public OrbitIndexingStatusCgBuilder projects(Consumer<OrbitIndexingProjectsCgBuilder> selection) {
        return $_field("projects", new OrbitIndexingProjectsCgBuilder(), selection);
    }

    /**
     * Indexing progress of the projects in the group or project.
     */
    public OrbitIndexingStatusCgBuilder projects(OrbitIndexingProjectsCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Indexing progress of the projects in the group or project.
     */
    public OrbitIndexingStatusCgBuilder projects(Consumer<OrbitIndexingProjectsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projects", new OrbitIndexingProjectsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing progress of the projects in the group or project.
     */
    public OrbitIndexingStatusCgBuilder projects(OrbitIndexingProjectsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projects", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
