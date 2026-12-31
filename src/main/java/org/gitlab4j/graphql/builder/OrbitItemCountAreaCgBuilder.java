package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Number of indexed items in one Orbit area.
 */
public class OrbitItemCountAreaCgBuilder extends CgTypeBuilder<OrbitItemCountAreaCgBuilder> {

    public OrbitItemCountAreaCgBuilder() {
        super("OrbitItemCountArea");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitItemCountAreaCgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    /**
     * Number of indexed items of each item type in the area.
     */
    public OrbitItemCountAreaCgBuilder itemTypes(Consumer<OrbitItemTypeCountCgBuilder> selection) {
        return $_field("itemTypes", new OrbitItemTypeCountCgBuilder(), selection);
    }

    /**
     * Number of indexed items of each item type in the area.
     */
    public OrbitItemCountAreaCgBuilder itemTypes(OrbitItemTypeCountCgBuilder selection) {
        return $_field("itemTypes", selection);
    }

    /**
     * Number of indexed items of each item type in the area.
     */
    public OrbitItemCountAreaCgBuilder itemTypes(Consumer<OrbitItemTypeCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("itemTypes", new OrbitItemTypeCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexed items of each item type in the area.
     */
    public OrbitItemCountAreaCgBuilder itemTypes(OrbitItemTypeCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("itemTypes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the area.
     */
    public OrbitItemCountAreaCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the area.
     */
    public OrbitItemCountAreaCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
