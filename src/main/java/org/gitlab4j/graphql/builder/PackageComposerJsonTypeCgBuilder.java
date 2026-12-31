package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a composer JSON file
 */
public class PackageComposerJsonTypeCgBuilder extends CgTypeBuilder<PackageComposerJsonTypeCgBuilder> {

    public PackageComposerJsonTypeCgBuilder() {
        super("PackageComposerJsonType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageComposerJsonTypeCgBuilder $_addAllFields() {
        $_field("license");
        $_field("name");
        $_field("type");
        $_field("version");
        return this;
    }

    /**
     * License set in the Composer JSON file.
     */
    public PackageComposerJsonTypeCgBuilder license() {
        return $_field("license");
    }

    /**
     * License set in the Composer JSON file.
     */
    public PackageComposerJsonTypeCgBuilder license(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("license", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name set in the Composer JSON file.
     */
    public PackageComposerJsonTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name set in the Composer JSON file.
     */
    public PackageComposerJsonTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type set in the Composer JSON file.
     */
    public PackageComposerJsonTypeCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type set in the Composer JSON file.
     */
    public PackageComposerJsonTypeCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version set in the Composer JSON file.
     */
    public PackageComposerJsonTypeCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version set in the Composer JSON file.
     */
    public PackageComposerJsonTypeCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
