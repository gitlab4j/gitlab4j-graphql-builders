package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a requirement test report
 */
public class TestReportCgBuilder extends CgTypeBuilder<TestReportCgBuilder> {

    public TestReportCgBuilder() {
        super("TestReport");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TestReportCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("state");
        $_field("usesLegacyIid");
        return this;
    }

    /**
     * Author of the test report.
     */
    public TestReportCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the test report.
     */
    public TestReportCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the test report.
     */
    public TestReportCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the test report.
     */
    public TestReportCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the test report was created.
     */
    public TestReportCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the test report was created.
     */
    public TestReportCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the test report.
     */
    public TestReportCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the test report.
     */
    public TestReportCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the test report.
     */
    public TestReportCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the test report.
     */
    public TestReportCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the test report was generated with references to legacy requirement IIDs.
     */
    public TestReportCgBuilder usesLegacyIid() {
        return $_field("usesLegacyIid");
    }

    /**
     * Indicates whether the test report was generated with references to legacy requirement IIDs.
     */
    public TestReportCgBuilder usesLegacyIid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usesLegacyIid", new CgFieldBuilder.WithoutArgs(), options);
    }
}
