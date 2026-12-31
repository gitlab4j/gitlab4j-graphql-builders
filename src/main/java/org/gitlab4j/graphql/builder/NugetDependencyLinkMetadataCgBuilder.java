package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Nuget dependency link metadata
 */
public class NugetDependencyLinkMetadataCgBuilder extends CgTypeBuilder<NugetDependencyLinkMetadataCgBuilder> {

    public NugetDependencyLinkMetadataCgBuilder() {
        super("NugetDependencyLinkMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NugetDependencyLinkMetadataCgBuilder $_addAllFields() {
        $_field("id");
        $_field("targetFramework");
        return this;
    }

    /**
     * ID of the metadatum.
     */
    public NugetDependencyLinkMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metadatum.
     */
    public NugetDependencyLinkMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target framework of the dependency link package.
     */
    public NugetDependencyLinkMetadataCgBuilder targetFramework() {
        return $_field("targetFramework");
    }

    /**
     * Target framework of the dependency link package.
     */
    public NugetDependencyLinkMetadataCgBuilder targetFramework(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetFramework", new CgFieldBuilder.WithoutArgs(), options);
    }
}
