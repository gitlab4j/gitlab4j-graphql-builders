package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Total test report statistics.
 */
public class TestReportTotalCgBuilder extends CgTypeBuilder<TestReportTotalCgBuilder> {

    public TestReportTotalCgBuilder() {
        super("TestReportTotal");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TestReportTotalCgBuilder $_addAllFields() {
        $_field("count");
        $_field("error");
        $_field("failed");
        $_field("skipped");
        $_field("success");
        $_field("suiteError");
        $_field("time");
        return this;
    }

    /**
     * Total number of the test cases.
     */
    public TestReportTotalCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of the test cases.
     */
    public TestReportTotalCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that had an error.
     */
    public TestReportTotalCgBuilder error() {
        return $_field("error");
    }

    /**
     * Total number of test cases that had an error.
     */
    public TestReportTotalCgBuilder error(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("error", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that failed.
     */
    public TestReportTotalCgBuilder failed() {
        return $_field("failed");
    }

    /**
     * Total number of test cases that failed.
     */
    public TestReportTotalCgBuilder failed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that were skipped.
     */
    public TestReportTotalCgBuilder skipped() {
        return $_field("skipped");
    }

    /**
     * Total number of test cases that were skipped.
     */
    public TestReportTotalCgBuilder skipped(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("skipped", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that succeeded.
     */
    public TestReportTotalCgBuilder success() {
        return $_field("success");
    }

    /**
     * Total number of test cases that succeeded.
     */
    public TestReportTotalCgBuilder success(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("success", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test suite error message.
     */
    public TestReportTotalCgBuilder suiteError() {
        return $_field("suiteError");
    }

    /**
     * Test suite error message.
     */
    public TestReportTotalCgBuilder suiteError(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suiteError", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total duration of the tests.
     */
    public TestReportTotalCgBuilder time() {
        return $_field("time");
    }

    /**
     * Total duration of the tests.
     */
    public TestReportTotalCgBuilder time(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("time", new CgFieldBuilder.WithoutArgs(), options);
    }
}
