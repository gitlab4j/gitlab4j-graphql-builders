package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Single bucket of an AI governance KPI trend series.
 */
public class AiGovernanceKpiTrendPointCgBuilder extends CgTypeBuilder<AiGovernanceKpiTrendPointCgBuilder> {

    public AiGovernanceKpiTrendPointCgBuilder() {
        super("AiGovernanceKpiTrendPoint");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceKpiTrendPointCgBuilder $_addAllFields() {
        $_field("bucketStart");
        $_field("count");
        return this;
    }

    /**
     * Timestamp of the start of the bucket.
     */
    public AiGovernanceKpiTrendPointCgBuilder bucketStart() {
        return $_field("bucketStart");
    }

    /**
     * Timestamp of the start of the bucket.
     */
    public AiGovernanceKpiTrendPointCgBuilder bucketStart(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bucketStart", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of items in the bucket.
     */
    public AiGovernanceKpiTrendPointCgBuilder count() {
        return $_field("count");
    }

    /**
     * Count of items in the bucket.
     */
    public AiGovernanceKpiTrendPointCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }
}
