package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Conan file metadata
 */
public class ConanFileMetadataCgBuilder extends CgTypeBuilder<ConanFileMetadataCgBuilder> {

    public ConanFileMetadataCgBuilder() {
        super("ConanFileMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ConanFileMetadataCgBuilder $_addAllFields() {
        $_field("conanFileType");
        $_field("conanPackageReference");
        $_field("createdAt");
        $_field("id");
        $_field("packageRevision");
        $_field("recipeRevision");
        $_field("updatedAt");
        return this;
    }

    /**
     * Type of the Conan file.
     */
    public ConanFileMetadataCgBuilder conanFileType() {
        return $_field("conanFileType");
    }

    /**
     * Type of the Conan file.
     */
    public ConanFileMetadataCgBuilder conanFileType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conanFileType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference of the Conan package.
     */
    public ConanFileMetadataCgBuilder conanPackageReference() {
        return $_field("conanPackageReference");
    }

    /**
     * Reference of the Conan package.
     */
    public ConanFileMetadataCgBuilder conanPackageReference(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conanPackageReference", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of creation.
     */
    public ConanFileMetadataCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public ConanFileMetadataCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the metadatum.
     */
    public ConanFileMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metadatum.
     */
    public ConanFileMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Revision of the package.
     */
    public ConanFileMetadataCgBuilder packageRevision() {
        return $_field("packageRevision");
    }

    /**
     * Revision of the package.
     */
    public ConanFileMetadataCgBuilder packageRevision(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageRevision", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Revision of the Conan recipe.
     */
    public ConanFileMetadataCgBuilder recipeRevision() {
        return $_field("recipeRevision");
    }

    /**
     * Revision of the Conan recipe.
     */
    public ConanFileMetadataCgBuilder recipeRevision(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recipeRevision", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public ConanFileMetadataCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public ConanFileMetadataCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
