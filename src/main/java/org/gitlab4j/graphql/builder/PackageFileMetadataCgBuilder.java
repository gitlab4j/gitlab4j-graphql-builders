package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents metadata associated with a Package file
 */
public class PackageFileMetadataCgBuilder extends CgTypeBuilder<PackageFileMetadataCgBuilder> {

    public PackageFileMetadataCgBuilder() {
        super("PackageFileMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageFileMetadataCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("updatedAt");
        return this;
    }

    /**
     * Date of creation.
     */
    public PackageFileMetadataCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public PackageFileMetadataCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public PackageFileMetadataCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public PackageFileMetadataCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    public PackageFileMetadataCgBuilder $_onConanFileMetadata(Consumer<ConanFileMetadataCgBuilder> selection) {
        return $_on(new ConanFileMetadataCgBuilder(), selection);
    }

    public PackageFileMetadataCgBuilder $_onConanFileMetadata(ConanFileMetadataCgBuilder selection) {
        return $_on(selection);
    }

    public PackageFileMetadataCgBuilder $_onHelmFileMetadata(Consumer<HelmFileMetadataCgBuilder> selection) {
        return $_on(new HelmFileMetadataCgBuilder(), selection);
    }

    public PackageFileMetadataCgBuilder $_onHelmFileMetadata(HelmFileMetadataCgBuilder selection) {
        return $_on(selection);
    }
}
