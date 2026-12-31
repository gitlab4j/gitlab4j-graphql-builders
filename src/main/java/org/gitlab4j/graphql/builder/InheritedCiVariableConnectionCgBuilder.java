package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for InheritedCiVariable.
 */
public class InheritedCiVariableConnectionCgBuilder extends CgTypeBuilder<InheritedCiVariableConnectionCgBuilder> {

    public InheritedCiVariableConnectionCgBuilder() {
        super("InheritedCiVariableConnection");
    }

    /**
     * A list of edges.
     */
    public InheritedCiVariableConnectionCgBuilder edges(Consumer<InheritedCiVariableEdgeCgBuilder> selection) {
        return $_field("edges", new InheritedCiVariableEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public InheritedCiVariableConnectionCgBuilder edges(InheritedCiVariableEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public InheritedCiVariableConnectionCgBuilder edges(Consumer<InheritedCiVariableEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new InheritedCiVariableEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public InheritedCiVariableConnectionCgBuilder edges(InheritedCiVariableEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public InheritedCiVariableConnectionCgBuilder nodes(Consumer<InheritedCiVariableCgBuilder> selection) {
        return $_field("nodes", new InheritedCiVariableCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public InheritedCiVariableConnectionCgBuilder nodes(InheritedCiVariableCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public InheritedCiVariableConnectionCgBuilder nodes(Consumer<InheritedCiVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new InheritedCiVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public InheritedCiVariableConnectionCgBuilder nodes(InheritedCiVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public InheritedCiVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public InheritedCiVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public InheritedCiVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public InheritedCiVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
