package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TestReport.
 */
public class TestReportConnectionCgBuilder extends CgTypeBuilder<TestReportConnectionCgBuilder> {

    public TestReportConnectionCgBuilder() {
        super("TestReportConnection");
    }

    /**
     * A list of edges.
     */
    public TestReportConnectionCgBuilder edges(Consumer<TestReportEdgeCgBuilder> selection) {
        return $_field("edges", new TestReportEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TestReportConnectionCgBuilder edges(TestReportEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TestReportConnectionCgBuilder edges(Consumer<TestReportEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TestReportEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TestReportConnectionCgBuilder edges(TestReportEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TestReportConnectionCgBuilder nodes(Consumer<TestReportCgBuilder> selection) {
        return $_field("nodes", new TestReportCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TestReportConnectionCgBuilder nodes(TestReportCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TestReportConnectionCgBuilder nodes(Consumer<TestReportCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TestReportCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TestReportConnectionCgBuilder nodes(TestReportCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TestReportConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TestReportConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TestReportConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TestReportConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
