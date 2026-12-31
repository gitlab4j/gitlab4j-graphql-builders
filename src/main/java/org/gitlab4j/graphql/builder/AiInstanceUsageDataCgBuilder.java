package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Instance wide usage data for events stored in either PostgreSQL (default) or ClickHouse (when configured). Data retention: three months in PostgreSQL, indefinite in ClickHouse. Premium and Ultimate only.
 */
public class AiInstanceUsageDataCgBuilder extends CgTypeBuilder<AiInstanceUsageDataCgBuilder> {

    public AiInstanceUsageDataCgBuilder() {
        super("AiInstanceUsageData");
    }

    /**
     * All Duo usage events.
     */
    public AiInstanceUsageDataCgBuilder all(Consumer<AiInstanceUsageEventConnectionCgBuilder> selection) {
        return $_field("all", new AiInstanceUsageEventConnectionCgBuilder(), selection);
    }

    /**
     * All Duo usage events.
     */
    public AiInstanceUsageDataCgBuilder all(AiInstanceUsageEventConnectionCgBuilder selection) {
        return $_field("all", selection);
    }

    /**
     * All Duo usage events.
     */
    public AiInstanceUsageDataCgBuilder all(Consumer<AiInstanceUsageEventConnectionCgBuilder> selection, Consumer<AllArgs> options) {
        return $_field("all", new AiInstanceUsageEventConnectionCgBuilder(), selection, new AllArgs(), options);
    }

    /**
     * All Duo usage events.
     */
    public AiInstanceUsageDataCgBuilder all(AiInstanceUsageEventConnectionCgBuilder selection, Consumer<AllArgs> options) {
        return $_field("all", selection, new AllArgs(), options);
    }

    /**
     * Arguments of <code>all</code>. The required ones are always parameters of the method.
     */
    public static class AllArgs extends CgFieldBuilder<AllArgs> {

        public AllArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("events");
            $_arg("userIds");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Start date for the date range. Default is 7 days before the current date.
         */
        public AllArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Start date for the date range. Default is 7 days before the current date.
         */
        public AllArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * End date for the date range. Default is the current day.
         */
        public AllArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * End date for the date range. Default is the current day.
         */
        public AllArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Filters by events.
         */
        public AllArgs events() {
            return $_arg("events");
        }

        /**
         * Filters by events.
         */
        public AllArgs events(Consumer<CgArgBuilder> options) {
            return $_arg("events", options);
        }

        /**
         * Filters by users.
         */
        public AllArgs userIds() {
            return $_arg("userIds");
        }

        /**
         * Filters by users.
         */
        public AllArgs userIds(Consumer<CgArgBuilder> options) {
            return $_arg("userIds", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AllArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AllArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AllArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AllArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AllArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AllArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AllArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AllArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
