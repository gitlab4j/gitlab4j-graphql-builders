package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Indexing status of one Orbit domain.
 */
public class OrbitIndexingDomainCgBuilder extends CgTypeBuilder<OrbitIndexingDomainCgBuilder> {

    public OrbitIndexingDomainCgBuilder() {
        super("OrbitIndexingDomain");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitIndexingDomainCgBuilder $_addAllFields() {
        $_field("name");
        $_field("phase");
        return this;
    }

    /**
     * Name of the domain.
     */
    public OrbitIndexingDomainCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the domain.
     */
    public OrbitIndexingDomainCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing phase of the domain.
     */
    public OrbitIndexingDomainCgBuilder phase() {
        return $_field("phase");
    }

    /**
     * Indexing phase of the domain.
     */
    public OrbitIndexingDomainCgBuilder phase(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("phase", new CgFieldBuilder.WithoutArgs(), options);
    }
}
