package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class QueryComplexityCgBuilder extends CgTypeBuilder<QueryComplexityCgBuilder> {

    public QueryComplexityCgBuilder() {
        super("QueryComplexity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public QueryComplexityCgBuilder $_addAllFields() {
        $_field("limit");
        $_field("score");
        return this;
    }

    /**
     * GraphQL query complexity limit.
     */
    public QueryComplexityCgBuilder limit() {
        return $_field("limit");
    }

    /**
     * GraphQL query complexity limit.
     */
    public QueryComplexityCgBuilder limit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("limit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GraphQL query complexity score.
     */
    public QueryComplexityCgBuilder score() {
        return $_field("score");
    }

    /**
     * GraphQL query complexity score.
     */
    public QueryComplexityCgBuilder score(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("score", new CgFieldBuilder.WithoutArgs(), options);
    }
}
