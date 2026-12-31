package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Property of a node kind in the Orbit schema.
 */
public class OrbitSchemaPropertyCgBuilder extends CgTypeBuilder<OrbitSchemaPropertyCgBuilder> {

    public OrbitSchemaPropertyCgBuilder() {
        super("OrbitSchemaProperty");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitSchemaPropertyCgBuilder $_addAllFields() {
        $_field("dataType");
        $_field("enumValues");
        $_field("name");
        $_field("nullable");
        return this;
    }

    /**
     * Data type of the property, for example `string` or `int64`.
     */
    public OrbitSchemaPropertyCgBuilder dataType() {
        return $_field("dataType");
    }

    /**
     * Data type of the property, for example `string` or `int64`.
     */
    public OrbitSchemaPropertyCgBuilder dataType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dataType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allowed values of an enum property. Empty for other properties.
     */
    public OrbitSchemaPropertyCgBuilder enumValues() {
        return $_field("enumValues");
    }

    /**
     * Allowed values of an enum property. Empty for other properties.
     */
    public OrbitSchemaPropertyCgBuilder enumValues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enumValues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the property.
     */
    public OrbitSchemaPropertyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the property.
     */
    public OrbitSchemaPropertyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the property can be empty.
     */
    public OrbitSchemaPropertyCgBuilder nullable() {
        return $_field("nullable");
    }

    /**
     * Indicates whether the property can be empty.
     */
    public OrbitSchemaPropertyCgBuilder nullable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nullable", new CgFieldBuilder.WithoutArgs(), options);
    }
}
