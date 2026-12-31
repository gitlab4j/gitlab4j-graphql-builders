package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a package dependency.
 */
public class PackageDependencyCgBuilder extends CgTypeBuilder<PackageDependencyCgBuilder> {

    public PackageDependencyCgBuilder() {
        super("PackageDependency");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageDependencyCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("versionPattern");
        return this;
    }

    /**
     * ID of the dependency.
     */
    public PackageDependencyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the dependency.
     */
    public PackageDependencyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the dependency.
     */
    public PackageDependencyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the dependency.
     */
    public PackageDependencyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version pattern of the dependency.
     */
    public PackageDependencyCgBuilder versionPattern() {
        return $_field("versionPattern");
    }

    /**
     * Version pattern of the dependency.
     */
    public PackageDependencyCgBuilder versionPattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionPattern", new CgFieldBuilder.WithoutArgs(), options);
    }
}
