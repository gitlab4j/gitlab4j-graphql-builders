package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Test suite summary in a pipeline test report.
 */
public class TestSuiteSummaryCgBuilder extends CgTypeBuilder<TestSuiteSummaryCgBuilder> {

    public TestSuiteSummaryCgBuilder() {
        super("TestSuiteSummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TestSuiteSummaryCgBuilder $_addAllFields() {
        $_field("buildIds");
        $_field("errorCount");
        $_field("failedCount");
        $_field("name");
        $_field("skippedCount");
        $_field("successCount");
        $_field("suiteError");
        $_field("totalCount");
        $_field("totalTime");
        return this;
    }

    /**
     * IDs of the builds used to run the test suite.
     */
    public TestSuiteSummaryCgBuilder buildIds() {
        return $_field("buildIds");
    }

    /**
     * IDs of the builds used to run the test suite.
     */
    public TestSuiteSummaryCgBuilder buildIds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buildIds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that had an error.
     */
    public TestSuiteSummaryCgBuilder errorCount() {
        return $_field("errorCount");
    }

    /**
     * Total number of test cases that had an error.
     */
    public TestSuiteSummaryCgBuilder errorCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errorCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that failed in the test suite.
     */
    public TestSuiteSummaryCgBuilder failedCount() {
        return $_field("failedCount");
    }

    /**
     * Total number of test cases that failed in the test suite.
     */
    public TestSuiteSummaryCgBuilder failedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the test suite.
     */
    public TestSuiteSummaryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the test suite.
     */
    public TestSuiteSummaryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that were skipped in the test suite.
     */
    public TestSuiteSummaryCgBuilder skippedCount() {
        return $_field("skippedCount");
    }

    /**
     * Total number of test cases that were skipped in the test suite.
     */
    public TestSuiteSummaryCgBuilder skippedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("skippedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that succeeded in the test suite.
     */
    public TestSuiteSummaryCgBuilder successCount() {
        return $_field("successCount");
    }

    /**
     * Total number of test cases that succeeded in the test suite.
     */
    public TestSuiteSummaryCgBuilder successCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("successCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test suite error message.
     */
    public TestSuiteSummaryCgBuilder suiteError() {
        return $_field("suiteError");
    }

    /**
     * Test suite error message.
     */
    public TestSuiteSummaryCgBuilder suiteError(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suiteError", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of the test cases in the test suite.
     */
    public TestSuiteSummaryCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of the test cases in the test suite.
     */
    public TestSuiteSummaryCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total duration of the tests in the test suite.
     */
    public TestSuiteSummaryCgBuilder totalTime() {
        return $_field("totalTime");
    }

    /**
     * Total duration of the tests in the test suite.
     */
    public TestSuiteSummaryCgBuilder totalTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalTime", new CgFieldBuilder.WithoutArgs(), options);
    }
}
