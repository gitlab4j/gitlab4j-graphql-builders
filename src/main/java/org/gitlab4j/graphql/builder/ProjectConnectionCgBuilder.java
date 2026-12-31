package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Project.
 */
public class ProjectConnectionCgBuilder extends CgTypeBuilder<ProjectConnectionCgBuilder> {

    public ProjectConnectionCgBuilder() {
        super("ProjectConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public ProjectConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public ProjectConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProjectConnectionCgBuilder edges(Consumer<ProjectEdgeCgBuilder> selection) {
        return $_field("edges", new ProjectEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProjectConnectionCgBuilder edges(ProjectEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProjectConnectionCgBuilder edges(Consumer<ProjectEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProjectEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProjectConnectionCgBuilder edges(ProjectEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectConnectionCgBuilder nodes(Consumer<ProjectCgBuilder> selection) {
        return $_field("nodes", new ProjectCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectConnectionCgBuilder nodes(ProjectCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectConnectionCgBuilder nodes(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectConnectionCgBuilder nodes(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>count</code>. The required ones are always parameters of the method.
     */
    public static class CountArgs extends CgFieldBuilder<CountArgs> {

        public CountArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}
