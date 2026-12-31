package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Maven metadata
 */
public class MavenMetadataCgBuilder extends CgTypeBuilder<MavenMetadataCgBuilder> {

    public MavenMetadataCgBuilder() {
        super("MavenMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MavenMetadataCgBuilder $_addAllFields() {
        $_field("appGroup");
        $_field("appName");
        $_field("appVersion");
        $_field("createdAt");
        $_field("id");
        $_field("path");
        $_field("updatedAt");
        return this;
    }

    /**
     * App group of the Maven package.
     */
    public MavenMetadataCgBuilder appGroup() {
        return $_field("appGroup");
    }

    /**
     * App group of the Maven package.
     */
    public MavenMetadataCgBuilder appGroup(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("appGroup", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * App name of the Maven package.
     */
    public MavenMetadataCgBuilder appName() {
        return $_field("appName");
    }

    /**
     * App name of the Maven package.
     */
    public MavenMetadataCgBuilder appName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("appName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * App version of the Maven package.
     */
    public MavenMetadataCgBuilder appVersion() {
        return $_field("appVersion");
    }

    /**
     * App version of the Maven package.
     */
    public MavenMetadataCgBuilder appVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("appVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of creation.
     */
    public MavenMetadataCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public MavenMetadataCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the metadatum.
     */
    public MavenMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the metadatum.
     */
    public MavenMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the Maven package.
     */
    public MavenMetadataCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the Maven package.
     */
    public MavenMetadataCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public MavenMetadataCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public MavenMetadataCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
