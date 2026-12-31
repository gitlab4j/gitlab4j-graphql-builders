package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a package dependency link
 */
public class PackageDependencyLinkCgBuilder extends CgTypeBuilder<PackageDependencyLinkCgBuilder> {

    public PackageDependencyLinkCgBuilder() {
        super("PackageDependencyLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageDependencyLinkCgBuilder $_addAllFields() {
        $_field("dependencyType");
        $_field("id");
        return this;
    }

    /**
     * Dependency.
     */
    public PackageDependencyLinkCgBuilder dependency(Consumer<PackageDependencyCgBuilder> selection) {
        return $_field("dependency", new PackageDependencyCgBuilder(), selection);
    }

    /**
     * Dependency.
     */
    public PackageDependencyLinkCgBuilder dependency(PackageDependencyCgBuilder selection) {
        return $_field("dependency", selection);
    }

    /**
     * Dependency.
     */
    public PackageDependencyLinkCgBuilder dependency(Consumer<PackageDependencyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependency", new PackageDependencyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency.
     */
    public PackageDependencyLinkCgBuilder dependency(PackageDependencyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependency", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency type.
     */
    public PackageDependencyLinkCgBuilder dependencyType() {
        return $_field("dependencyType");
    }

    /**
     * Dependency type.
     */
    public PackageDependencyLinkCgBuilder dependencyType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the dependency link.
     */
    public PackageDependencyLinkCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the dependency link.
     */
    public PackageDependencyLinkCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency link metadata.
     */
    public PackageDependencyLinkCgBuilder metadata(Consumer<DependencyLinkMetadataCgBuilder> selection) {
        return $_field("metadata", new DependencyLinkMetadataCgBuilder(), selection);
    }

    /**
     * Dependency link metadata.
     */
    public PackageDependencyLinkCgBuilder metadata(DependencyLinkMetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Dependency link metadata.
     */
    public PackageDependencyLinkCgBuilder metadata(Consumer<DependencyLinkMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new DependencyLinkMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency link metadata.
     */
    public PackageDependencyLinkCgBuilder metadata(DependencyLinkMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
