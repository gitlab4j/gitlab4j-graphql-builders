package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a test reports widget
 */
public class WorkItemWidgetTestReportsCgBuilder extends CgTypeBuilder<WorkItemWidgetTestReportsCgBuilder> {

    public WorkItemWidgetTestReportsCgBuilder() {
        super("WorkItemWidgetTestReports");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetTestReportsCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Test reports of the work item.
     */
    public WorkItemWidgetTestReportsCgBuilder testReports(Consumer<TestReportConnectionCgBuilder> selection) {
        return $_field("testReports", new TestReportConnectionCgBuilder(), selection);
    }

    /**
     * Test reports of the work item.
     */
    public WorkItemWidgetTestReportsCgBuilder testReports(TestReportConnectionCgBuilder selection) {
        return $_field("testReports", selection);
    }

    /**
     * Test reports of the work item.
     */
    public WorkItemWidgetTestReportsCgBuilder testReports(Consumer<TestReportConnectionCgBuilder> selection, Consumer<TestReportsArgs> options) {
        return $_field("testReports", new TestReportConnectionCgBuilder(), selection, new TestReportsArgs(), options);
    }

    /**
     * Test reports of the work item.
     */
    public WorkItemWidgetTestReportsCgBuilder testReports(TestReportConnectionCgBuilder selection, Consumer<TestReportsArgs> options) {
        return $_field("testReports", selection, new TestReportsArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetTestReportsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetTestReportsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>testReports</code>. The required ones are always parameters of the method.
     */
    public static class TestReportsArgs extends CgFieldBuilder<TestReportsArgs> {

        public TestReportsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestReportsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestReportsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestReportsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestReportsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestReportsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestReportsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestReportsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestReportsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
