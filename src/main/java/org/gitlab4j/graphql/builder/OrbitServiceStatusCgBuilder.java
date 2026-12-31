package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Health of the Orbit service.
 */
public class OrbitServiceStatusCgBuilder extends CgTypeBuilder<OrbitServiceStatusCgBuilder> {

    public OrbitServiceStatusCgBuilder() {
        super("OrbitServiceStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitServiceStatusCgBuilder $_addAllFields() {
        $_field("state");
        $_field("version");
        return this;
    }

    /**
     * Health of each component of the Orbit service.
     */
    public OrbitServiceStatusCgBuilder components(Consumer<OrbitServiceComponentCgBuilder> selection) {
        return $_field("components", new OrbitServiceComponentCgBuilder(), selection);
    }

    /**
     * Health of each component of the Orbit service.
     */
    public OrbitServiceStatusCgBuilder components(OrbitServiceComponentCgBuilder selection) {
        return $_field("components", selection);
    }

    /**
     * Health of each component of the Orbit service.
     */
    public OrbitServiceStatusCgBuilder components(Consumer<OrbitServiceComponentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("components", new OrbitServiceComponentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Health of each component of the Orbit service.
     */
    public OrbitServiceStatusCgBuilder components(OrbitServiceComponentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("components", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overall health state of the Orbit service.
     */
    public OrbitServiceStatusCgBuilder state() {
        return $_field("state");
    }

    /**
     * Overall health state of the Orbit service.
     */
    public OrbitServiceStatusCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the Orbit service.
     */
    public OrbitServiceStatusCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the Orbit service.
     */
    public OrbitServiceStatusCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
