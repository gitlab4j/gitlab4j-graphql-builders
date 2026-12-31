package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Conan metadata
 */
public class ConanMetadataCgBuilder extends CgTypeBuilder<ConanMetadataCgBuilder> {

    public ConanMetadataCgBuilder() {
        super("ConanMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ConanMetadataCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("packageChannel");
        $_field("packageUsername");
        $_field("recipe");
        $_field("recipePath");
        $_field("updatedAt");
        return this;
    }

    /**
     * Date of creation.
     */
    public ConanMetadataCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public ConanMetadataCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the metadatum.
     */
    public ConanMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metadatum.
     */
    public ConanMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Channel of the Conan package.
     */
    public ConanMetadataCgBuilder packageChannel() {
        return $_field("packageChannel");
    }

    /**
     * Channel of the Conan package.
     */
    public ConanMetadataCgBuilder packageChannel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageChannel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username of the Conan package.
     */
    public ConanMetadataCgBuilder packageUsername() {
        return $_field("packageUsername");
    }

    /**
     * Username of the Conan package.
     */
    public ConanMetadataCgBuilder packageUsername(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageUsername", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Recipe of the Conan package.
     */
    public ConanMetadataCgBuilder recipe() {
        return $_field("recipe");
    }

    /**
     * Recipe of the Conan package.
     */
    public ConanMetadataCgBuilder recipe(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recipe", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Recipe path of the Conan package.
     */
    public ConanMetadataCgBuilder recipePath() {
        return $_field("recipePath");
    }

    /**
     * Recipe path of the Conan package.
     */
    public ConanMetadataCgBuilder recipePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recipePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public ConanMetadataCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public ConanMetadataCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
