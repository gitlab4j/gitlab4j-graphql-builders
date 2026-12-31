package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiInputsField.
 */
public class CiInputsFieldConnectionCgBuilder extends CgTypeBuilder<CiInputsFieldConnectionCgBuilder> {

    public CiInputsFieldConnectionCgBuilder() {
        super("CiInputsFieldConnection");
    }

    /**
     * A list of edges.
     */
    public CiInputsFieldConnectionCgBuilder edges(Consumer<CiInputsFieldEdgeCgBuilder> selection) {
        return $_field("edges", new CiInputsFieldEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiInputsFieldConnectionCgBuilder edges(CiInputsFieldEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiInputsFieldConnectionCgBuilder edges(Consumer<CiInputsFieldEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiInputsFieldEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiInputsFieldConnectionCgBuilder edges(CiInputsFieldEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiInputsFieldConnectionCgBuilder nodes(Consumer<CiInputsFieldCgBuilder> selection) {
        return $_field("nodes", new CiInputsFieldCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiInputsFieldConnectionCgBuilder nodes(CiInputsFieldCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiInputsFieldConnectionCgBuilder nodes(Consumer<CiInputsFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiInputsFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiInputsFieldConnectionCgBuilder nodes(CiInputsFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiInputsFieldConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiInputsFieldConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiInputsFieldConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiInputsFieldConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
