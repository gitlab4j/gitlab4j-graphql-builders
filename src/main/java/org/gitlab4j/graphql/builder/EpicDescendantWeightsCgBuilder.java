package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Total weight of open and closed descendant issues
 */
public class EpicDescendantWeightsCgBuilder extends CgTypeBuilder<EpicDescendantWeightsCgBuilder> {

    public EpicDescendantWeightsCgBuilder() {
        super("EpicDescendantWeights");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicDescendantWeightsCgBuilder $_addAllFields() {
        $_field("closedIssuesTotal");
        $_field("openedIssuesTotal");
        return this;
    }

    /**
     * Total weight of completed (closed) issues in the epic, including epic descendants. Deprecated in GitLab 16.6: Use `closedIssuesTotal`.
     *
     * @deprecated Use `closedIssuesTotal`. Deprecated in GitLab 16.6.
     */
    @Deprecated
    public EpicDescendantWeightsCgBuilder closedIssues() {
        return $_field("closedIssues");
    }

    /**
     * Total weight of completed (closed) issues in the epic, including epic descendants. Deprecated in GitLab 16.6: Use `closedIssuesTotal`.
     *
     * @deprecated Use `closedIssuesTotal`. Deprecated in GitLab 16.6.
     */
    @Deprecated
    public EpicDescendantWeightsCgBuilder closedIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of completed (closed) issues in this epic, including epic descendants,<br>
     *     encoded as a string.
     */
    public EpicDescendantWeightsCgBuilder closedIssuesTotal() {
        return $_field("closedIssuesTotal");
    }

    /**
     * Total weight of completed (closed) issues in this epic, including epic descendants,<br>
     *     encoded as a string.
     */
    public EpicDescendantWeightsCgBuilder closedIssuesTotal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedIssuesTotal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of opened issues in the epic, including epic descendants. Deprecated in GitLab 16.6: Use `OpenedIssuesTotal`.
     *
     * @deprecated Use `OpenedIssuesTotal`. Deprecated in GitLab 16.6.
     */
    @Deprecated
    public EpicDescendantWeightsCgBuilder openedIssues() {
        return $_field("openedIssues");
    }

    /**
     * Total weight of opened issues in the epic, including epic descendants. Deprecated in GitLab 16.6: Use `OpenedIssuesTotal`.
     *
     * @deprecated Use `OpenedIssuesTotal`. Deprecated in GitLab 16.6.
     */
    @Deprecated
    public EpicDescendantWeightsCgBuilder openedIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openedIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of opened issues in the epic, including epic descendants, encoded as a string.
     */
    public EpicDescendantWeightsCgBuilder openedIssuesTotal() {
        return $_field("openedIssuesTotal");
    }

    /**
     * Total weight of opened issues in the epic, including epic descendants, encoded as a string.
     */
    public EpicDescendantWeightsCgBuilder openedIssuesTotal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openedIssuesTotal", new CgFieldBuilder.WithoutArgs(), options);
    }
}
