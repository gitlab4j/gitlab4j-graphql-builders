package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a vulnerability asset type.
 */
public class AssetTypeCgBuilder extends CgTypeBuilder<AssetTypeCgBuilder> {

    public AssetTypeCgBuilder() {
        super("AssetType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AssetTypeCgBuilder $_addAllFields() {
        $_field("name");
        $_field("type");
        $_field("url");
        return this;
    }

    /**
     * Name of the asset.
     */
    public AssetTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the asset.
     */
    public AssetTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the asset.
     */
    public AssetTypeCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the asset.
     */
    public AssetTypeCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the asset.
     */
    public AssetTypeCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the asset.
     */
    public AssetTypeCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
