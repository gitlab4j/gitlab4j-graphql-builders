package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Test suite in a pipeline test report.
 */
public class TestSuiteCgBuilder extends CgTypeBuilder<TestSuiteCgBuilder> {

    public TestSuiteCgBuilder() {
        super("TestSuite");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TestSuiteCgBuilder $_addAllFields() {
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
     * Total number of test cases that had an error.
     */
    public TestSuiteCgBuilder errorCount() {
        return $_field("errorCount");
    }

    /**
     * Total number of test cases that had an error.
     */
    public TestSuiteCgBuilder errorCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errorCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that failed in the test suite.
     */
    public TestSuiteCgBuilder failedCount() {
        return $_field("failedCount");
    }

    /**
     * Total number of test cases that failed in the test suite.
     */
    public TestSuiteCgBuilder failedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the test suite.
     */
    public TestSuiteCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the test suite.
     */
    public TestSuiteCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that were skipped in the test suite.
     */
    public TestSuiteCgBuilder skippedCount() {
        return $_field("skippedCount");
    }

    /**
     * Total number of test cases that were skipped in the test suite.
     */
    public TestSuiteCgBuilder skippedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("skippedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of test cases that succeeded in the test suite.
     */
    public TestSuiteCgBuilder successCount() {
        return $_field("successCount");
    }

    /**
     * Total number of test cases that succeeded in the test suite.
     */
    public TestSuiteCgBuilder successCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("successCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test suite error message.
     */
    public TestSuiteCgBuilder suiteError() {
        return $_field("suiteError");
    }

    /**
     * Test suite error message.
     */
    public TestSuiteCgBuilder suiteError(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suiteError", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test cases in the test suite.
     */
    public TestSuiteCgBuilder testCases(Consumer<TestCaseConnectionCgBuilder> selection) {
        return $_field("testCases", new TestCaseConnectionCgBuilder(), selection);
    }

    /**
     * Test cases in the test suite.
     */
    public TestSuiteCgBuilder testCases(TestCaseConnectionCgBuilder selection) {
        return $_field("testCases", selection);
    }

    /**
     * Test cases in the test suite.
     */
    public TestSuiteCgBuilder testCases(Consumer<TestCaseConnectionCgBuilder> selection, Consumer<TestCasesArgs> options) {
        return $_field("testCases", new TestCaseConnectionCgBuilder(), selection, new TestCasesArgs(), options);
    }

    /**
     * Test cases in the test suite.
     */
    public TestSuiteCgBuilder testCases(TestCaseConnectionCgBuilder selection, Consumer<TestCasesArgs> options) {
        return $_field("testCases", selection, new TestCasesArgs(), options);
    }

    /**
     * Total number of the test cases in the test suite.
     */
    public TestSuiteCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of the test cases in the test suite.
     */
    public TestSuiteCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total duration of the tests in the test suite.
     */
    public TestSuiteCgBuilder totalTime() {
        return $_field("totalTime");
    }

    /**
     * Total duration of the tests in the test suite.
     */
    public TestSuiteCgBuilder totalTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>testCases</code>. The required ones are always parameters of the method.
     */
    public static class TestCasesArgs extends CgFieldBuilder<TestCasesArgs> {

        public TestCasesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestCasesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestCasesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestCasesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestCasesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestCasesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestCasesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestCasesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestCasesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
