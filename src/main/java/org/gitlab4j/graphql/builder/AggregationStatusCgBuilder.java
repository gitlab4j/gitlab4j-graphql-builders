package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AggregationStatusCgBuilder extends CgTypeBuilder<AggregationStatusCgBuilder> {

    public AggregationStatusCgBuilder() {
        super("AggregationStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AggregationStatusCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("estimatedNextUpdateAt");
        $_field("lastUpdateAt");
        return this;
    }

    /**
     * Whether background aggregation is enabled or disabled. For downgraded, non-licensed groups and projects the field is `false`.
     */
    public AggregationStatusCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether background aggregation is enabled or disabled. For downgraded, non-licensed groups and projects the field is `false`.
     */
    public AggregationStatusCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Estimated time when the next incremental update will happen.
     */
    public AggregationStatusCgBuilder estimatedNextUpdateAt() {
        return $_field("estimatedNextUpdateAt");
    }

    /**
     * Estimated time when the next incremental update will happen.
     */
    public AggregationStatusCgBuilder estimatedNextUpdateAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("estimatedNextUpdateAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last incremental update time.
     */
    public AggregationStatusCgBuilder lastUpdateAt() {
        return $_field("lastUpdateAt");
    }

    /**
     * Last incremental update time.
     */
    public AggregationStatusCgBuilder lastUpdateAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdateAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
