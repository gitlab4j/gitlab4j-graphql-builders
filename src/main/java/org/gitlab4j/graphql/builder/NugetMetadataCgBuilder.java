package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Nuget metadata
 */
public class NugetMetadataCgBuilder extends CgTypeBuilder<NugetMetadataCgBuilder> {

    public NugetMetadataCgBuilder() {
        super("NugetMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NugetMetadataCgBuilder $_addAllFields() {
        $_field("iconUrl");
        $_field("id");
        $_field("licenseUrl");
        $_field("projectUrl");
        return this;
    }

    /**
     * Icon URL of the Nuget package.
     */
    public NugetMetadataCgBuilder iconUrl() {
        return $_field("iconUrl");
    }

    /**
     * Icon URL of the Nuget package.
     */
    public NugetMetadataCgBuilder iconUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iconUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the metadatum.
     */
    public NugetMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metadatum.
     */
    public NugetMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * License URL of the Nuget package.
     */
    public NugetMetadataCgBuilder licenseUrl() {
        return $_field("licenseUrl");
    }

    /**
     * License URL of the Nuget package.
     */
    public NugetMetadataCgBuilder licenseUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenseUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project URL of the Nuget package.
     */
    public NugetMetadataCgBuilder projectUrl() {
        return $_field("projectUrl");
    }

    /**
     * Project URL of the Nuget package.
     */
    public NugetMetadataCgBuilder projectUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
