package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a component usage in a project
 */
public class CiCatalogResourceComponentUsageCgBuilder extends CgTypeBuilder<CiCatalogResourceComponentUsageCgBuilder> {

    public CiCatalogResourceComponentUsageCgBuilder() {
        super("CiCatalogResourceComponentUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceComponentUsageCgBuilder $_addAllFields() {
        $_field("lastUsedDate");
        $_field("name");
        $_field("version");
        return this;
    }

    /**
     * When the component was last used.
     */
    public CiCatalogResourceComponentUsageCgBuilder lastUsedDate() {
        return $_field("lastUsedDate");
    }

    /**
     * When the component was last used.
     */
    public CiCatalogResourceComponentUsageCgBuilder lastUsedDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUsedDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the component.
     */
    public CiCatalogResourceComponentUsageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the component.
     */
    public CiCatalogResourceComponentUsageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the component.
     */
    public CiCatalogResourceComponentUsageCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the component.
     */
    public CiCatalogResourceComponentUsageCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
