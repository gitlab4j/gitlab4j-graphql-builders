package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ReleaseLinksCgBuilder extends CgTypeBuilder<ReleaseLinksCgBuilder> {

    public ReleaseLinksCgBuilder() {
        super("ReleaseLinks");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseLinksCgBuilder $_addAllFields() {
        $_field("closedIssuesUrl");
        $_field("closedMergeRequestsUrl");
        $_field("editUrl");
        $_field("mergedMergeRequestsUrl");
        $_field("openedIssuesUrl");
        $_field("openedMergeRequestsUrl");
        $_field("selfUrl");
        return this;
    }

    /**
     * HTTP URL of the issues page, filtered by the release and `state=closed`.
     */
    public ReleaseLinksCgBuilder closedIssuesUrl() {
        return $_field("closedIssuesUrl");
    }

    /**
     * HTTP URL of the issues page, filtered by the release and `state=closed`.
     */
    public ReleaseLinksCgBuilder closedIssuesUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedIssuesUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP URL of the merge request page, filtered by the release and `state=closed`.
     */
    public ReleaseLinksCgBuilder closedMergeRequestsUrl() {
        return $_field("closedMergeRequestsUrl");
    }

    /**
     * HTTP URL of the merge request page, filtered by the release and `state=closed`.
     */
    public ReleaseLinksCgBuilder closedMergeRequestsUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedMergeRequestsUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP URL of the release's edit page.
     */
    public ReleaseLinksCgBuilder editUrl() {
        return $_field("editUrl");
    }

    /**
     * HTTP URL of the release's edit page.
     */
    public ReleaseLinksCgBuilder editUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP URL of the merge request page, filtered by the release and `state=merged`.
     */
    public ReleaseLinksCgBuilder mergedMergeRequestsUrl() {
        return $_field("mergedMergeRequestsUrl");
    }

    /**
     * HTTP URL of the merge request page, filtered by the release and `state=merged`.
     */
    public ReleaseLinksCgBuilder mergedMergeRequestsUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergedMergeRequestsUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP URL of the issues page, filtered by the release and `state=open`.
     */
    public ReleaseLinksCgBuilder openedIssuesUrl() {
        return $_field("openedIssuesUrl");
    }

    /**
     * HTTP URL of the issues page, filtered by the release and `state=open`.
     */
    public ReleaseLinksCgBuilder openedIssuesUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openedIssuesUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP URL of the merge request page, filtered by the release and `state=open`.
     */
    public ReleaseLinksCgBuilder openedMergeRequestsUrl() {
        return $_field("openedMergeRequestsUrl");
    }

    /**
     * HTTP URL of the merge request page, filtered by the release and `state=open`.
     */
    public ReleaseLinksCgBuilder openedMergeRequestsUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openedMergeRequestsUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP URL of the release.
     */
    public ReleaseLinksCgBuilder selfUrl() {
        return $_field("selfUrl");
    }

    /**
     * HTTP URL of the release.
     */
    public ReleaseLinksCgBuilder selfUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selfUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
