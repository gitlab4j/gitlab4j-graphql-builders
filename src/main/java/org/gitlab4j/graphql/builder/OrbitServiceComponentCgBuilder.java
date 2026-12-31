package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Health of one component of the Orbit service.
 */
public class OrbitServiceComponentCgBuilder extends CgTypeBuilder<OrbitServiceComponentCgBuilder> {

    public OrbitServiceComponentCgBuilder() {
        super("OrbitServiceComponent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitServiceComponentCgBuilder $_addAllFields() {
        $_field("name");
        $_field("state");
        return this;
    }

    /**
     * Name of the component, for example `clickhouse`.
     */
    public OrbitServiceComponentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the component, for example `clickhouse`.
     */
    public OrbitServiceComponentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Health state of the component.
     */
    public OrbitServiceComponentCgBuilder state() {
        return $_field("state");
    }

    /**
     * Health state of the component.
     */
    public OrbitServiceComponentCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }
}
