package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Helm maintainer
 */
public class PackageHelmMaintainerTypeCgBuilder extends CgTypeBuilder<PackageHelmMaintainerTypeCgBuilder> {

    public PackageHelmMaintainerTypeCgBuilder() {
        super("PackageHelmMaintainerType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageHelmMaintainerTypeCgBuilder $_addAllFields() {
        $_field("email");
        $_field("name");
        $_field("url");
        return this;
    }

    /**
     * Email of the maintainer.
     */
    public PackageHelmMaintainerTypeCgBuilder email() {
        return $_field("email");
    }

    /**
     * Email of the maintainer.
     */
    public PackageHelmMaintainerTypeCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the maintainer.
     */
    public PackageHelmMaintainerTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the maintainer.
     */
    public PackageHelmMaintainerTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the maintainer.
     */
    public PackageHelmMaintainerTypeCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the maintainer.
     */
    public PackageHelmMaintainerTypeCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
