package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiSubscriptionsProjectDetailsCgBuilder extends CgTypeBuilder<CiSubscriptionsProjectDetailsCgBuilder> {

    public CiSubscriptionsProjectDetailsCgBuilder() {
        super("CiSubscriptionsProjectDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiSubscriptionsProjectDetailsCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("webUrl");
        return this;
    }

    /**
     * ID of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Full path of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder namespace(Consumer<CiSubscriptionsProjectNamespaceDetailsCgBuilder> selection) {
        return $_field("namespace", new CiSubscriptionsProjectNamespaceDetailsCgBuilder(), selection);
    }

    /**
     * Namespace of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder namespace(CiSubscriptionsProjectNamespaceDetailsCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder namespace(Consumer<CiSubscriptionsProjectNamespaceDetailsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new CiSubscriptionsProjectNamespaceDetailsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder namespace(CiSubscriptionsProjectNamespaceDetailsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the project.
     */
    public CiSubscriptionsProjectDetailsCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
