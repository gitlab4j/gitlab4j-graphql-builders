package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Helm dependency
 */
public class PackageHelmDependencyTypeCgBuilder extends CgTypeBuilder<PackageHelmDependencyTypeCgBuilder> {

    public PackageHelmDependencyTypeCgBuilder() {
        super("PackageHelmDependencyType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageHelmDependencyTypeCgBuilder $_addAllFields() {
        $_field("alias");
        $_field("condition");
        $_field("enabled");
        $_field("importValues");
        $_field("name");
        $_field("repository");
        $_field("tags");
        $_field("version");
        return this;
    }

    /**
     * Alias of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder alias() {
        return $_field("alias");
    }

    /**
     * Alias of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder alias(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("alias", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Condition of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder condition() {
        return $_field("condition");
    }

    /**
     * Condition of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder condition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("condition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the dependency is enabled.
     */
    public PackageHelmDependencyTypeCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates the dependency is enabled.
     */
    public PackageHelmDependencyTypeCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Import-values of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder importValues() {
        return $_field("importValues");
    }

    /**
     * Import-values of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder importValues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importValues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Repository of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder repository() {
        return $_field("repository");
    }

    /**
     * Repository of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder repository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder tags() {
        return $_field("tags");
    }

    /**
     * Tags of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder tags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the dependency.
     */
    public PackageHelmDependencyTypeCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
