package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiRunner.
 */
public class CiRunnerConnectionCgBuilder extends CgTypeBuilder<CiRunnerConnectionCgBuilder> {

    public CiRunnerConnectionCgBuilder() {
        super("CiRunnerConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public CiRunnerConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public CiRunnerConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiRunnerConnectionCgBuilder edges(Consumer<CiRunnerEdgeCgBuilder> selection) {
        return $_field("edges", new CiRunnerEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiRunnerConnectionCgBuilder edges(CiRunnerEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiRunnerConnectionCgBuilder edges(Consumer<CiRunnerEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiRunnerEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiRunnerConnectionCgBuilder edges(CiRunnerEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs statistics for jobs executed by a collection of runners. Available only to admins.
     */
    public CiRunnerConnectionCgBuilder jobsStatistics(Consumer<CiJobsStatisticsCgBuilder> selection) {
        return $_field("jobsStatistics", new CiJobsStatisticsCgBuilder(), selection);
    }

    /**
     * Jobs statistics for jobs executed by a collection of runners. Available only to admins.
     */
    public CiRunnerConnectionCgBuilder jobsStatistics(CiJobsStatisticsCgBuilder selection) {
        return $_field("jobsStatistics", selection);
    }

    /**
     * Jobs statistics for jobs executed by a collection of runners. Available only to admins.
     */
    public CiRunnerConnectionCgBuilder jobsStatistics(Consumer<CiJobsStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobsStatistics", new CiJobsStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs statistics for jobs executed by a collection of runners. Available only to admins.
     */
    public CiRunnerConnectionCgBuilder jobsStatistics(CiJobsStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobsStatistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiRunnerConnectionCgBuilder nodes(Consumer<CiRunnerCgBuilder> selection) {
        return $_field("nodes", new CiRunnerCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiRunnerConnectionCgBuilder nodes(CiRunnerCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiRunnerConnectionCgBuilder nodes(Consumer<CiRunnerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiRunnerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiRunnerConnectionCgBuilder nodes(CiRunnerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiRunnerConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiRunnerConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiRunnerConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiRunnerConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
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
