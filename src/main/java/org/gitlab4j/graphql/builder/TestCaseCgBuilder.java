package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Test case in pipeline test report.
 */
public class TestCaseCgBuilder extends CgTypeBuilder<TestCaseCgBuilder> {

    public TestCaseCgBuilder() {
        super("TestCase");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TestCaseCgBuilder $_addAllFields() {
        $_field("attachmentUrl");
        $_field("classname");
        $_field("executionTime");
        $_field("file");
        $_field("name");
        $_field("stackTrace");
        $_field("status");
        $_field("systemOutput");
        return this;
    }

    /**
     * URL of the test case attachment file.
     */
    public TestCaseCgBuilder attachmentUrl() {
        return $_field("attachmentUrl");
    }

    /**
     * URL of the test case attachment file.
     */
    public TestCaseCgBuilder attachmentUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("attachmentUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Classname of the test case.
     */
    public TestCaseCgBuilder classname() {
        return $_field("classname");
    }

    /**
     * Classname of the test case.
     */
    public TestCaseCgBuilder classname(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("classname", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test case execution time in seconds.
     */
    public TestCaseCgBuilder executionTime() {
        return $_field("executionTime");
    }

    /**
     * Test case execution time in seconds.
     */
    public TestCaseCgBuilder executionTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("executionTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the file of the test case.
     */
    public TestCaseCgBuilder file() {
        return $_field("file");
    }

    /**
     * Path to the file of the test case.
     */
    public TestCaseCgBuilder file(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("file", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the test case.
     */
    public TestCaseCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the test case.
     */
    public TestCaseCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Recent failure history of the test case on the base branch.
     */
    public TestCaseCgBuilder recentFailures(Consumer<RecentFailuresCgBuilder> selection) {
        return $_field("recentFailures", new RecentFailuresCgBuilder(), selection);
    }

    /**
     * Recent failure history of the test case on the base branch.
     */
    public TestCaseCgBuilder recentFailures(RecentFailuresCgBuilder selection) {
        return $_field("recentFailures", selection);
    }

    /**
     * Recent failure history of the test case on the base branch.
     */
    public TestCaseCgBuilder recentFailures(Consumer<RecentFailuresCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recentFailures", new RecentFailuresCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Recent failure history of the test case on the base branch.
     */
    public TestCaseCgBuilder recentFailures(RecentFailuresCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recentFailures", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stack trace of the test case.
     */
    public TestCaseCgBuilder stackTrace() {
        return $_field("stackTrace");
    }

    /**
     * Stack trace of the test case.
     */
    public TestCaseCgBuilder stackTrace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stackTrace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the test case (error, failed, success, skipped).
     */
    public TestCaseCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the test case (error, failed, success, skipped).
     */
    public TestCaseCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * System output of the test case.
     */
    public TestCaseCgBuilder systemOutput() {
        return $_field("systemOutput");
    }

    /**
     * System output of the test case.
     */
    public TestCaseCgBuilder systemOutput(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("systemOutput", new CgFieldBuilder.WithoutArgs(), options);
    }
}
