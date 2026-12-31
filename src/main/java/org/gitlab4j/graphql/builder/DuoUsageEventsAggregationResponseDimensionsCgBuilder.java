package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response dimensions for `DuoUsageEvents` aggregation engine
 */
public class DuoUsageEventsAggregationResponseDimensionsCgBuilder extends CgTypeBuilder<DuoUsageEventsAggregationResponseDimensionsCgBuilder> {

    public DuoUsageEventsAggregationResponseDimensionsCgBuilder() {
        super("DuoUsageEventsAggregationResponseDimensions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder $_addAllFields() {
        $_field("event");
        $_field("feature");
        $_field("flowType");
        $_field("timestamp");
        return this;
    }

    /**
     * Event identifier
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder event() {
        return $_field("event");
    }

    /**
     * Event identifier
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Feature identifier
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder feature() {
        return $_field("feature");
    }

    /**
     * Feature identifier
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder feature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("feature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Agent Platform flow type; NULL for non-DAP events
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder flowType() {
        return $_field("flowType");
    }

    /**
     * Duo Agent Platform flow type; NULL for non-DAP events
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder flowType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group at the requested depth of the hierarchy. NULL for events tracked above that depth. Events tracked in a project at that depth bucket by project namespace ID, which also resolves to NULL.
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group at the requested depth of the hierarchy. NULL for events tracked above that depth. Events tracked in a project at that depth bucket by project namespace ID, which also resolves to NULL.
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group at the requested depth of the hierarchy. NULL for events tracked above that depth. Events tracked in a project at that depth bucket by project namespace ID, which also resolves to NULL.
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<GroupArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new GroupArgs(), options);
    }

    /**
     * Group at the requested depth of the hierarchy. NULL for events tracked above that depth. Events tracked in a project at that depth bucket by project namespace ID, which also resolves to NULL.
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder group(GroupCgBuilder selection, Consumer<GroupArgs> options) {
        return $_field("group", selection, new GroupArgs(), options);
    }

    /**
     * Event date
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * Event date
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder timestamp(Consumer<TimestampArgs> options) {
        return $_field("timestamp", new TimestampArgs(), options);
    }

    /**
     * Event owner
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Event owner
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Event owner
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Event owner
     */
    public DuoUsageEventsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>group</code>. The required ones are always parameters of the method.
     */
    public static class GroupArgs extends CgFieldBuilder<GroupArgs> {

        public GroupArgs $_addAllArgs() {
            $_arg("depth");
            return this;
        }

        /**
         * Depth in the group hierarchy, counted from the top-level group. Defaults to 1.
         */
        public GroupArgs depth() {
            return $_arg("depth");
        }

        /**
         * Depth in the group hierarchy, counted from the top-level group. Defaults to 1.
         */
        public GroupArgs depth(Consumer<CgArgBuilder> options) {
            return $_arg("depth", options);
        }
    }

    /**
     * Arguments of <code>timestamp</code>. The required ones are always parameters of the method.
     */
    public static class TimestampArgs extends CgFieldBuilder<TimestampArgs> {

        public TimestampArgs $_addAllArgs() {
            $_arg("granularity");
            $_arg("origin");
            return this;
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public TimestampArgs granularity() {
            return $_arg("granularity");
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public TimestampArgs granularity(Consumer<CgArgBuilder> options) {
            return $_arg("granularity", options);
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public TimestampArgs origin() {
            return $_arg("origin");
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public TimestampArgs origin(Consumer<CgArgBuilder> options) {
            return $_arg("origin", options);
        }
    }
}
