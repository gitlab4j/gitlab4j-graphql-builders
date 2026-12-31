package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Number of indexed items in one Orbit domain.
 */
public class OrbitItemCountDomainCgBuilder extends CgTypeBuilder<OrbitItemCountDomainCgBuilder> {

    public OrbitItemCountDomainCgBuilder() {
        super("OrbitItemCountDomain");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitItemCountDomainCgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    /**
     * Number of indexed items of each entity in the domain.
     */
    public OrbitItemCountDomainCgBuilder entities(Consumer<OrbitItemCountEntityCgBuilder> selection) {
        return $_field("entities", new OrbitItemCountEntityCgBuilder(), selection);
    }

    /**
     * Number of indexed items of each entity in the domain.
     */
    public OrbitItemCountDomainCgBuilder entities(OrbitItemCountEntityCgBuilder selection) {
        return $_field("entities", selection);
    }

    /**
     * Number of indexed items of each entity in the domain.
     */
    public OrbitItemCountDomainCgBuilder entities(Consumer<OrbitItemCountEntityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("entities", new OrbitItemCountEntityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexed items of each entity in the domain.
     */
    public OrbitItemCountDomainCgBuilder entities(OrbitItemCountEntityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("entities", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the domain.
     */
    public OrbitItemCountDomainCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the domain.
     */
    public OrbitItemCountDomainCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
