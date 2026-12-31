package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class TestSuiteSummaryEdgeCgBuilder extends CgTypeBuilder<TestSuiteSummaryEdgeCgBuilder> {

    public TestSuiteSummaryEdgeCgBuilder() {
        super("TestSuiteSummaryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TestSuiteSummaryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public TestSuiteSummaryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public TestSuiteSummaryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TestSuiteSummaryEdgeCgBuilder node(Consumer<TestSuiteSummaryCgBuilder> selection) {
        return $_field("node", new TestSuiteSummaryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TestSuiteSummaryEdgeCgBuilder node(TestSuiteSummaryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TestSuiteSummaryEdgeCgBuilder node(Consumer<TestSuiteSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new TestSuiteSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TestSuiteSummaryEdgeCgBuilder node(TestSuiteSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
