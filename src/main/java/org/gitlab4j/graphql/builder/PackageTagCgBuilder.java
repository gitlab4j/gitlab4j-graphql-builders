package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a package tag
 */
public class PackageTagCgBuilder extends CgTypeBuilder<PackageTagCgBuilder> {

    public PackageTagCgBuilder() {
        super("PackageTag");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageTagCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Created date.
     */
    public PackageTagCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Created date.
     */
    public PackageTagCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the tag.
     */
    public PackageTagCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the tag.
     */
    public PackageTagCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the tag.
     */
    public PackageTagCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the tag.
     */
    public PackageTagCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Updated date.
     */
    public PackageTagCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Updated date.
     */
    public PackageTagCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
