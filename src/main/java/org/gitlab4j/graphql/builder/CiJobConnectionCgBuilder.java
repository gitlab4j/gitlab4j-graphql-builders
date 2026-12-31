package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiJob.
 */
public class CiJobConnectionCgBuilder extends CgTypeBuilder<CiJobConnectionCgBuilder> {

    public CiJobConnectionCgBuilder() {
        super("CiJobConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Returns the number of items in the connection up to a limit. If the number is greater than the limit, returns `limit + 1`.
     */
    public CiJobConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Returns the number of items in the connection up to a limit. If the number is greater than the limit, returns `limit + 1`.
     */
    public CiJobConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiJobConnectionCgBuilder edges(Consumer<CiJobEdgeCgBuilder> selection) {
        return $_field("edges", new CiJobEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiJobConnectionCgBuilder edges(CiJobEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiJobConnectionCgBuilder edges(Consumer<CiJobEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiJobEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiJobConnectionCgBuilder edges(CiJobEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobConnectionCgBuilder nodes(Consumer<CiJobCgBuilder> selection) {
        return $_field("nodes", new CiJobCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobConnectionCgBuilder nodes(CiJobCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobConnectionCgBuilder nodes(Consumer<CiJobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiJobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobConnectionCgBuilder nodes(CiJobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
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
         * Limit value to be applied to the count query. Default is 1000.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit value to be applied to the count query. Default is 1000.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}
