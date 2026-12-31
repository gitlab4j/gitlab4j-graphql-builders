package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents links to perform actions on the package
 */
public class PackageLinksCgBuilder extends CgTypeBuilder<PackageLinksCgBuilder> {

    public PackageLinksCgBuilder() {
        super("PackageLinks");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageLinksCgBuilder $_addAllFields() {
        $_field("webPath");
        return this;
    }

    /**
     * Path to the package details page.
     */
    public PackageLinksCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Path to the package details page.
     */
    public PackageLinksCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
