package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Helm file metadata
 */
public class HelmFileMetadataCgBuilder extends CgTypeBuilder<HelmFileMetadataCgBuilder> {

    public HelmFileMetadataCgBuilder() {
        super("HelmFileMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public HelmFileMetadataCgBuilder $_addAllFields() {
        $_field("channel");
        $_field("createdAt");
        $_field("updatedAt");
        return this;
    }

    /**
     * Channel of the Helm chart.
     */
    public HelmFileMetadataCgBuilder channel() {
        return $_field("channel");
    }

    /**
     * Channel of the Helm chart.
     */
    public HelmFileMetadataCgBuilder channel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("channel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of creation.
     */
    public HelmFileMetadataCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public HelmFileMetadataCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata of the Helm chart.
     */
    public HelmFileMetadataCgBuilder metadata(Consumer<PackageHelmMetadataTypeCgBuilder> selection) {
        return $_field("metadata", new PackageHelmMetadataTypeCgBuilder(), selection);
    }

    /**
     * Metadata of the Helm chart.
     */
    public HelmFileMetadataCgBuilder metadata(PackageHelmMetadataTypeCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Metadata of the Helm chart.
     */
    public HelmFileMetadataCgBuilder metadata(Consumer<PackageHelmMetadataTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new PackageHelmMetadataTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata of the Helm chart.
     */
    public HelmFileMetadataCgBuilder metadata(PackageHelmMetadataTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public HelmFileMetadataCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public HelmFileMetadataCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
