package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Number of indexed items of a group or project in Orbit.
 */
public class OrbitItemCountsCgBuilder extends CgTypeBuilder<OrbitItemCountsCgBuilder> {

    public OrbitItemCountsCgBuilder() {
        super("OrbitItemCounts");
    }

    /**
     * Number of indexed items in each area. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitItemCountsCgBuilder areas(Consumer<OrbitItemCountAreaCgBuilder> selection) {
        return $_field("areas", new OrbitItemCountAreaCgBuilder(), selection);
    }

    /**
     * Number of indexed items in each area. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitItemCountsCgBuilder areas(OrbitItemCountAreaCgBuilder selection) {
        return $_field("areas", selection);
    }

    /**
     * Number of indexed items in each area. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitItemCountsCgBuilder areas(Consumer<OrbitItemCountAreaCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("areas", new OrbitItemCountAreaCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexed items in each area. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitItemCountsCgBuilder areas(OrbitItemCountAreaCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("areas", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexed items in each domain.
     */
    public OrbitItemCountsCgBuilder domains(Consumer<OrbitItemCountDomainCgBuilder> selection) {
        return $_field("domains", new OrbitItemCountDomainCgBuilder(), selection);
    }

    /**
     * Number of indexed items in each domain.
     */
    public OrbitItemCountsCgBuilder domains(OrbitItemCountDomainCgBuilder selection) {
        return $_field("domains", selection);
    }

    /**
     * Number of indexed items in each domain.
     */
    public OrbitItemCountsCgBuilder domains(Consumer<OrbitItemCountDomainCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("domains", new OrbitItemCountDomainCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexed items in each domain.
     */
    public OrbitItemCountsCgBuilder domains(OrbitItemCountDomainCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("domains", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
