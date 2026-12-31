package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Domain that groups related node kinds in the Orbit schema.
 */
public class OrbitSchemaDomainCgBuilder extends CgTypeBuilder<OrbitSchemaDomainCgBuilder> {

    public OrbitSchemaDomainCgBuilder() {
        super("OrbitSchemaDomain");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitSchemaDomainCgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    /**
     * Name of the domain.
     */
    public OrbitSchemaDomainCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the domain.
     */
    public OrbitSchemaDomainCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
