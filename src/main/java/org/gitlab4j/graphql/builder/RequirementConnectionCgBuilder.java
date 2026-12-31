package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Requirement.
 */
public class RequirementConnectionCgBuilder extends CgTypeBuilder<RequirementConnectionCgBuilder> {

    public RequirementConnectionCgBuilder() {
        super("RequirementConnection");
    }

    /**
     * A list of edges.
     */
    public RequirementConnectionCgBuilder edges(Consumer<RequirementEdgeCgBuilder> selection) {
        return $_field("edges", new RequirementEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public RequirementConnectionCgBuilder edges(RequirementEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public RequirementConnectionCgBuilder edges(Consumer<RequirementEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new RequirementEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public RequirementConnectionCgBuilder edges(RequirementEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RequirementConnectionCgBuilder nodes(Consumer<RequirementCgBuilder> selection) {
        return $_field("nodes", new RequirementCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public RequirementConnectionCgBuilder nodes(RequirementCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public RequirementConnectionCgBuilder nodes(Consumer<RequirementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new RequirementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RequirementConnectionCgBuilder nodes(RequirementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RequirementConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RequirementConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RequirementConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RequirementConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
