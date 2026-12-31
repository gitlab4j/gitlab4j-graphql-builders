package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiSubscriptionsProjectNamespaceDetailsCgBuilder extends CgTypeBuilder<CiSubscriptionsProjectNamespaceDetailsCgBuilder> {

    public CiSubscriptionsProjectNamespaceDetailsCgBuilder() {
        super("CiSubscriptionsProjectNamespaceDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiSubscriptionsProjectNamespaceDetailsCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * ID of the project.
     */
    public CiSubscriptionsProjectNamespaceDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the project.
     */
    public CiSubscriptionsProjectNamespaceDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the project.
     */
    public CiSubscriptionsProjectNamespaceDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Full path of the project.
     */
    public CiSubscriptionsProjectNamespaceDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
