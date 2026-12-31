package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamStageMetricsCgBuilder extends CgTypeBuilder<ValueStreamStageMetricsCgBuilder> {

    public ValueStreamStageMetricsCgBuilder() {
        super("ValueStreamStageMetrics");
    }

    /**
     * Average duration in seconds.
     */
    public ValueStreamStageMetricsCgBuilder average(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("average", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Average duration in seconds.
     */
    public ValueStreamStageMetricsCgBuilder average(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("average", selection);
    }

    /**
     * Average duration in seconds.
     */
    public ValueStreamStageMetricsCgBuilder average(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("average", new ValueStreamAnalyticsMetricCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Average duration in seconds.
     */
    public ValueStreamStageMetricsCgBuilder average(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("average", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Limited item count. The backend counts maximum 1000 items, for free projects, and maximum 10,000 items for licensed projects or licensed groups.
     */
    public ValueStreamStageMetricsCgBuilder count(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("count", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Limited item count. The backend counts maximum 1000 items, for free projects, and maximum 10,000 items for licensed projects or licensed groups.
     */
    public ValueStreamStageMetricsCgBuilder count(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("count", selection);
    }

    /**
     * Limited item count. The backend counts maximum 1000 items, for free projects, and maximum 10,000 items for licensed projects or licensed groups.
     */
    public ValueStreamStageMetricsCgBuilder count(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new ValueStreamAnalyticsMetricCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Limited item count. The backend counts maximum 1000 items, for free projects, and maximum 10,000 items for licensed projects or licensed groups.
     */
    public ValueStreamStageMetricsCgBuilder count(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Items in the stage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ValueStreamStageMetricsCgBuilder items(Consumer<ValueStreamStageItemsConnectionCgBuilder> selection) {
        return $_field("items", new ValueStreamStageItemsConnectionCgBuilder(), selection);
    }

    /**
     * Items in the stage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ValueStreamStageMetricsCgBuilder items(ValueStreamStageItemsConnectionCgBuilder selection) {
        return $_field("items", selection);
    }

    /**
     * Items in the stage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ValueStreamStageMetricsCgBuilder items(Consumer<ValueStreamStageItemsConnectionCgBuilder> selection, Consumer<ItemsArgs> options) {
        return $_field("items", new ValueStreamStageItemsConnectionCgBuilder(), selection, new ItemsArgs(), options);
    }

    /**
     * Items in the stage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ValueStreamStageMetricsCgBuilder items(ValueStreamStageItemsConnectionCgBuilder selection, Consumer<ItemsArgs> options) {
        return $_field("items", selection, new ItemsArgs(), options);
    }

    /**
     * Median duration in seconds.
     */
    public ValueStreamStageMetricsCgBuilder median(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("median", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Median duration in seconds.
     */
    public ValueStreamStageMetricsCgBuilder median(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("median", selection);
    }

    /**
     * Median duration in seconds.
     */
    public ValueStreamStageMetricsCgBuilder median(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("median", new ValueStreamAnalyticsMetricCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Median duration in seconds.
     */
    public ValueStreamStageMetricsCgBuilder median(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("median", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data series in the value stream stage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ValueStreamStageMetricsCgBuilder series(Consumer<ValueStreamStageSeriesCgBuilder> selection) {
        return $_field("series", new ValueStreamStageSeriesCgBuilder(), selection);
    }

    /**
     * Data series in the value stream stage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ValueStreamStageMetricsCgBuilder series(ValueStreamStageSeriesCgBuilder selection) {
        return $_field("series", selection);
    }

    /**
     * Data series in the value stream stage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ValueStreamStageMetricsCgBuilder series(Consumer<ValueStreamStageSeriesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("series", new ValueStreamStageSeriesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data series in the value stream stage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ValueStreamStageMetricsCgBuilder series(ValueStreamStageSeriesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("series", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>items</code>. The required ones are always parameters of the method.
     */
    public static class ItemsArgs extends CgFieldBuilder<ItemsArgs> {

        public ItemsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort stage items by criteria.
         */
        public ItemsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort stage items by criteria.
         */
        public ItemsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ItemsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
