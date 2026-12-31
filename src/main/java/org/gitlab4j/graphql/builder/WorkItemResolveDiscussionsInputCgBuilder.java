package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemResolveDiscussionsInputCgBuilder extends CgInputBuilder<WorkItemResolveDiscussionsInputCgBuilder> {

    public WorkItemResolveDiscussionsInputCgBuilder() {
        super("WorkItemResolveDiscussionsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemResolveDiscussionsInputCgBuilder $_addAllFields() {
        $_field("discussionId");
        $_field("noteableId");
        return this;
    }

    /**
     * ID of a discussion to resolve.
     */
    public WorkItemResolveDiscussionsInputCgBuilder discussionId() {
        return $_field("discussionId");
    }

    /**
     * ID of a discussion to resolve.
     */
    public WorkItemResolveDiscussionsInputCgBuilder discussionId(Consumer<CgInputFieldBuilder> options) {
        return $_field("discussionId", options);
    }

    /**
     * Global ID of the noteable where discussions will be resolved when the work item is created. Only `MergeRequestID` is supported at the moment.
     */
    public WorkItemResolveDiscussionsInputCgBuilder noteableId() {
        return $_field("noteableId");
    }

    /**
     * Global ID of the noteable where discussions will be resolved when the work item is created. Only `MergeRequestID` is supported at the moment.
     */
    public WorkItemResolveDiscussionsInputCgBuilder noteableId(Consumer<CgInputFieldBuilder> options) {
        return $_field("noteableId", options);
    }
}
