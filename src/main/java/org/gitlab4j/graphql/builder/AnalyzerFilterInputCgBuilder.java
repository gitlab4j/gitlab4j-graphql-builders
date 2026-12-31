package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input type for filtering projects by analyzer type and status
 */
public class AnalyzerFilterInputCgBuilder extends CgInputBuilder<AnalyzerFilterInputCgBuilder> {

    public AnalyzerFilterInputCgBuilder() {
        super("AnalyzerFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AnalyzerFilterInputCgBuilder $_addAllFields() {
        $_field("analyzerType");
        $_field("status");
        return this;
    }

    /**
     * Type of analyzer to filter by.
     */
    public AnalyzerFilterInputCgBuilder analyzerType() {
        return $_field("analyzerType");
    }

    /**
     * Type of analyzer to filter by.
     */
    public AnalyzerFilterInputCgBuilder analyzerType(Consumer<CgInputFieldBuilder> options) {
        return $_field("analyzerType", options);
    }

    /**
     * Status of the analyzer to filter by.
     */
    public AnalyzerFilterInputCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the analyzer to filter by.
     */
    public AnalyzerFilterInputCgBuilder status(Consumer<CgInputFieldBuilder> options) {
        return $_field("status", options);
    }
}
