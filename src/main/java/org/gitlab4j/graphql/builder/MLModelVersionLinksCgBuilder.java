package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents links to perform actions on the model version
 */
public class MLModelVersionLinksCgBuilder extends CgTypeBuilder<MLModelVersionLinksCgBuilder> {

    public MLModelVersionLinksCgBuilder() {
        super("MLModelVersionLinks");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MLModelVersionLinksCgBuilder $_addAllFields() {
        $_field("importPath");
        $_field("packagePath");
        $_field("showPath");
        return this;
    }

    /**
     * File upload path for the machine learning model.
     */
    public MLModelVersionLinksCgBuilder importPath() {
        return $_field("importPath");
    }

    /**
     * File upload path for the machine learning model.
     */
    public MLModelVersionLinksCgBuilder importPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the package of the model version.
     */
    public MLModelVersionLinksCgBuilder packagePath() {
        return $_field("packagePath");
    }

    /**
     * Path to the package of the model version.
     */
    public MLModelVersionLinksCgBuilder packagePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the details page of the model version.
     */
    public MLModelVersionLinksCgBuilder showPath() {
        return $_field("showPath");
    }

    /**
     * Path to the details page of the model version.
     */
    public MLModelVersionLinksCgBuilder showPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
