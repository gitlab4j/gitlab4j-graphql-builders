package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents links to perform actions on the model
 */
public class MLModelLinksCgBuilder extends CgTypeBuilder<MLModelLinksCgBuilder> {

    public MLModelLinksCgBuilder() {
        super("MLModelLinks");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MLModelLinksCgBuilder $_addAllFields() {
        $_field("showPath");
        return this;
    }

    /**
     * Path to the details page of the model.
     */
    public MLModelLinksCgBuilder showPath() {
        return $_field("showPath");
    }

    /**
     * Path to the details page of the model.
     */
    public MLModelLinksCgBuilder showPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
