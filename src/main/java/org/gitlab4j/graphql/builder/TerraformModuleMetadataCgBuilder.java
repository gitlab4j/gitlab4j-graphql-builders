package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terraform module metadata
 */
public class TerraformModuleMetadataCgBuilder extends CgTypeBuilder<TerraformModuleMetadataCgBuilder> {

    public TerraformModuleMetadataCgBuilder() {
        super("TerraformModuleMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformModuleMetadataCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of when the metadata was created.
     */
    public TerraformModuleMetadataCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the metadata was created.
     */
    public TerraformModuleMetadataCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fields of the metadata.
     */
    public TerraformModuleMetadataCgBuilder fields(Consumer<TerraformModuleMetadataFieldsCgBuilder> selection) {
        return $_field("fields", new TerraformModuleMetadataFieldsCgBuilder(), selection);
    }

    /**
     * Fields of the metadata.
     */
    public TerraformModuleMetadataCgBuilder fields(TerraformModuleMetadataFieldsCgBuilder selection) {
        return $_field("fields", selection);
    }

    /**
     * Fields of the metadata.
     */
    public TerraformModuleMetadataCgBuilder fields(Consumer<TerraformModuleMetadataFieldsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fields", new TerraformModuleMetadataFieldsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fields of the metadata.
     */
    public TerraformModuleMetadataCgBuilder fields(TerraformModuleMetadataFieldsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fields", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the metadata.
     */
    public TerraformModuleMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metadata.
     */
    public TerraformModuleMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the metadata was last updated.
     */
    public TerraformModuleMetadataCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the metadata was last updated.
     */
    public TerraformModuleMetadataCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
