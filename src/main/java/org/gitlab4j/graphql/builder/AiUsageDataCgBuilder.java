package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Usage data for events stored in either PostgreSQL (default) or ClickHouse (when configured). Data retention: three months in PostgreSQL, indefinite in ClickHouse. Requires a personal access token. Works only on top-level groups. Premium and Ultimate only.
 */
public class AiUsageDataCgBuilder extends CgTypeBuilder<AiUsageDataCgBuilder> {

    public AiUsageDataCgBuilder() {
        super("AiUsageData");
    }

    /**
     * All Duo usage events.
     */
    public AiUsageDataCgBuilder all(Consumer<AiUsageEventConnectionCgBuilder> selection) {
        return $_field("all", new AiUsageEventConnectionCgBuilder(), selection);
    }

    /**
     * All Duo usage events.
     */
    public AiUsageDataCgBuilder all(AiUsageEventConnectionCgBuilder selection) {
        return $_field("all", selection);
    }

    /**
     * All Duo usage events.
     */
    public AiUsageDataCgBuilder all(Consumer<AiUsageEventConnectionCgBuilder> selection, Consumer<AllArgs> options) {
        return $_field("all", new AiUsageEventConnectionCgBuilder(), selection, new AllArgs(), options);
    }

    /**
     * All Duo usage events.
     */
    public AiUsageDataCgBuilder all(AiUsageEventConnectionCgBuilder selection, Consumer<AllArgs> options) {
        return $_field("all", selection, new AllArgs(), options);
    }

    /**
     * Events related to code suggestions.
     */
    public AiUsageDataCgBuilder codeSuggestionEvents(Consumer<CodeSuggestionEventConnectionCgBuilder> selection) {
        return $_field("codeSuggestionEvents", new CodeSuggestionEventConnectionCgBuilder(), selection);
    }

    /**
     * Events related to code suggestions.
     */
    public AiUsageDataCgBuilder codeSuggestionEvents(CodeSuggestionEventConnectionCgBuilder selection) {
        return $_field("codeSuggestionEvents", selection);
    }

    /**
     * Events related to code suggestions.
     */
    public AiUsageDataCgBuilder codeSuggestionEvents(Consumer<CodeSuggestionEventConnectionCgBuilder> selection, Consumer<CodeSuggestionEventsArgs> options) {
        return $_field("codeSuggestionEvents", new CodeSuggestionEventConnectionCgBuilder(), selection, new CodeSuggestionEventsArgs(), options);
    }

    /**
     * Events related to code suggestions.
     */
    public AiUsageDataCgBuilder codeSuggestionEvents(CodeSuggestionEventConnectionCgBuilder selection, Consumer<CodeSuggestionEventsArgs> options) {
        return $_field("codeSuggestionEvents", selection, new CodeSuggestionEventsArgs(), options);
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

    /**
     * Arguments of <code>codeSuggestionEvents</code>. The required ones are always parameters of the method.
     */
    public static class CodeSuggestionEventsArgs extends CgFieldBuilder<CodeSuggestionEventsArgs> {

        public CodeSuggestionEventsArgs $_addAllArgs() {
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
        public CodeSuggestionEventsArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Start date for the date range. Default is 7 days before the current date.
         */
        public CodeSuggestionEventsArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * End date for the date range. Default is the current day.
         */
        public CodeSuggestionEventsArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * End date for the date range. Default is the current day.
         */
        public CodeSuggestionEventsArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Filters by events.
         */
        public CodeSuggestionEventsArgs events() {
            return $_arg("events");
        }

        /**
         * Filters by events.
         */
        public CodeSuggestionEventsArgs events(Consumer<CgArgBuilder> options) {
            return $_arg("events", options);
        }

        /**
         * Filters by users.
         */
        public CodeSuggestionEventsArgs userIds() {
            return $_arg("userIds");
        }

        /**
         * Filters by users.
         */
        public CodeSuggestionEventsArgs userIds(Consumer<CgArgBuilder> options) {
            return $_arg("userIds", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CodeSuggestionEventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CodeSuggestionEventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CodeSuggestionEventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CodeSuggestionEventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CodeSuggestionEventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CodeSuggestionEventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CodeSuggestionEventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CodeSuggestionEventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
