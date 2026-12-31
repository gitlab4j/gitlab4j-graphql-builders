package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiCatalogResourceComponentCgBuilder extends CgTypeBuilder<CiCatalogResourceComponentCgBuilder> {

    public CiCatalogResourceComponentCgBuilder() {
        super("CiCatalogResourceComponent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceComponentCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("includePath");
        $_field("last30DayUsageCount");
        $_field("name");
        return this;
    }

    /**
     * Description of the component.
     */
    public CiCatalogResourceComponentCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the component.
     */
    public CiCatalogResourceComponentCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the component.
     */
    public CiCatalogResourceComponentCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the component.
     */
    public CiCatalogResourceComponentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path used to include the component.
     */
    public CiCatalogResourceComponentCgBuilder includePath() {
        return $_field("includePath");
    }

    /**
     * Path used to include the component.
     */
    public CiCatalogResourceComponentCgBuilder includePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("includePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs for the component.
     */
    public CiCatalogResourceComponentCgBuilder inputs(Consumer<CiInputsSpecCgBuilder> selection) {
        return $_field("inputs", new CiInputsSpecCgBuilder(), selection);
    }

    /**
     * Inputs for the component.
     */
    public CiCatalogResourceComponentCgBuilder inputs(CiInputsSpecCgBuilder selection) {
        return $_field("inputs", selection);
    }

    /**
     * Inputs for the component.
     */
    public CiCatalogResourceComponentCgBuilder inputs(Consumer<CiInputsSpecCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", new CiInputsSpecCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs for the component.
     */
    public CiCatalogResourceComponentCgBuilder inputs(CiInputsSpecCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique projects that used this version of the component in a pipeline by using `include` in the last 30 days.
     */
    public CiCatalogResourceComponentCgBuilder last30DayUsageCount() {
        return $_field("last30DayUsageCount");
    }

    /**
     * Number of unique projects that used this version of the component in a pipeline by using `include` in the last 30 days.
     */
    public CiCatalogResourceComponentCgBuilder last30DayUsageCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("last30DayUsageCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the component.
     */
    public CiCatalogResourceComponentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the component.
     */
    public CiCatalogResourceComponentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
