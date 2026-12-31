package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceWorkItemChangesPayloadCgBuilder extends CgTypeBuilder<NamespaceWorkItemChangesPayloadCgBuilder> {

    public NamespaceWorkItemChangesPayloadCgBuilder() {
        super("NamespaceWorkItemChangesPayload");
    }

    /**
     * Action that triggered the change event. Introduced in GitLab 19.3: Status: Experiment.
     */
    public NamespaceWorkItemChangesPayloadCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action that triggered the change event. Introduced in GitLab 19.3: Status: Experiment.
     */
    public NamespaceWorkItemChangesPayloadCgBuilder action(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the work item that changed. Introduced in GitLab 19.3: Status: Experiment.
     */
    public NamespaceWorkItemChangesPayloadCgBuilder workItemId() {
        return $_field("workItemId");
    }

    /**
     * Global ID of the work item that changed. Introduced in GitLab 19.3: Status: Experiment.
     */
    public NamespaceWorkItemChangesPayloadCgBuilder workItemId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemId", new CgFieldBuilder.WithoutArgs(), options);
    }
}
