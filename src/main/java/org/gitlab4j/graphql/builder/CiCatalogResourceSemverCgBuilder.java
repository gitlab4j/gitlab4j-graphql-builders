package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Semantic version information for a catalog resource version
 */
public class CiCatalogResourceSemverCgBuilder extends CgTypeBuilder<CiCatalogResourceSemverCgBuilder> {

    public CiCatalogResourceSemverCgBuilder() {
        super("CiCatalogResourceSemver");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceSemverCgBuilder $_addAllFields() {
        $_field("major");
        $_field("minor");
        $_field("patch");
        return this;
    }

    /**
     * Major version number.
     */
    public CiCatalogResourceSemverCgBuilder major() {
        return $_field("major");
    }

    /**
     * Major version number.
     */
    public CiCatalogResourceSemverCgBuilder major(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("major", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minor version number.
     */
    public CiCatalogResourceSemverCgBuilder minor() {
        return $_field("minor");
    }

    /**
     * Minor version number.
     */
    public CiCatalogResourceSemverCgBuilder minor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Patch version number.
     */
    public CiCatalogResourceSemverCgBuilder patch() {
        return $_field("patch");
    }

    /**
     * Patch version number.
     */
    public CiCatalogResourceSemverCgBuilder patch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("patch", new CgFieldBuilder.WithoutArgs(), options);
    }
}
