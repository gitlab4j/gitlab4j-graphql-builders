package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceSidebarCgBuilder extends CgTypeBuilder<NamespaceSidebarCgBuilder> {

    public NamespaceSidebarCgBuilder() {
        super("NamespaceSidebar");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceSidebarCgBuilder $_addAllFields() {
        $_field("openEpicsCount");
        $_field("openIssuesCount");
        $_field("openMergeRequestsCount");
        return this;
    }

    /**
     * Number of open epics of the namespace.
     */
    public NamespaceSidebarCgBuilder openEpicsCount() {
        return $_field("openEpicsCount");
    }

    /**
     * Number of open epics of the namespace.
     */
    public NamespaceSidebarCgBuilder openEpicsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openEpicsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of open issues of the namespace.
     */
    public NamespaceSidebarCgBuilder openIssuesCount() {
        return $_field("openIssuesCount");
    }

    /**
     * Number of open issues of the namespace.
     */
    public NamespaceSidebarCgBuilder openIssuesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openIssuesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of open merge requests of the namespace.
     */
    public NamespaceSidebarCgBuilder openMergeRequestsCount() {
        return $_field("openMergeRequestsCount");
    }

    /**
     * Number of open merge requests of the namespace.
     */
    public NamespaceSidebarCgBuilder openMergeRequestsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openMergeRequestsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of open work items in the namespace (limited to 10,000). Introduced in GitLab 18.11: Status: Experiment.
     */
    public NamespaceSidebarCgBuilder openWorkItemsCount() {
        return $_field("openWorkItemsCount");
    }

    /**
     * Number of open work items in the namespace (limited to 10,000). Introduced in GitLab 18.11: Status: Experiment.
     */
    public NamespaceSidebarCgBuilder openWorkItemsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openWorkItemsCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
