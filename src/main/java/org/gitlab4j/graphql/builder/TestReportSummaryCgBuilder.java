package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Test report for a pipeline
 */
public class TestReportSummaryCgBuilder extends CgTypeBuilder<TestReportSummaryCgBuilder> {

    public TestReportSummaryCgBuilder() {
        super("TestReportSummary");
    }

    /**
     * Test suites belonging to a pipeline test report.
     */
    public TestReportSummaryCgBuilder testSuites(Consumer<TestSuiteSummaryConnectionCgBuilder> selection) {
        return $_field("testSuites", new TestSuiteSummaryConnectionCgBuilder(), selection);
    }

    /**
     * Test suites belonging to a pipeline test report.
     */
    public TestReportSummaryCgBuilder testSuites(TestSuiteSummaryConnectionCgBuilder selection) {
        return $_field("testSuites", selection);
    }

    /**
     * Test suites belonging to a pipeline test report.
     */
    public TestReportSummaryCgBuilder testSuites(Consumer<TestSuiteSummaryConnectionCgBuilder> selection, Consumer<TestSuitesArgs> options) {
        return $_field("testSuites", new TestSuiteSummaryConnectionCgBuilder(), selection, new TestSuitesArgs(), options);
    }

    /**
     * Test suites belonging to a pipeline test report.
     */
    public TestReportSummaryCgBuilder testSuites(TestSuiteSummaryConnectionCgBuilder selection, Consumer<TestSuitesArgs> options) {
        return $_field("testSuites", selection, new TestSuitesArgs(), options);
    }

    /**
     * Total report statistics for a pipeline test report.
     */
    public TestReportSummaryCgBuilder total(Consumer<TestReportTotalCgBuilder> selection) {
        return $_field("total", new TestReportTotalCgBuilder(), selection);
    }

    /**
     * Total report statistics for a pipeline test report.
     */
    public TestReportSummaryCgBuilder total(TestReportTotalCgBuilder selection) {
        return $_field("total", selection);
    }

    /**
     * Total report statistics for a pipeline test report.
     */
    public TestReportSummaryCgBuilder total(Consumer<TestReportTotalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new TestReportTotalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total report statistics for a pipeline test report.
     */
    public TestReportSummaryCgBuilder total(TestReportTotalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>testSuites</code>. The required ones are always parameters of the method.
     */
    public static class TestSuitesArgs extends CgFieldBuilder<TestSuitesArgs> {

        public TestSuitesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestSuitesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestSuitesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestSuitesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestSuitesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestSuitesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestSuitesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestSuitesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestSuitesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
