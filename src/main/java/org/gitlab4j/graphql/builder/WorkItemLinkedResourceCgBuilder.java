package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemLinkedResourceCgBuilder extends CgTypeBuilder<WorkItemLinkedResourceCgBuilder> {

    public WorkItemLinkedResourceCgBuilder() {
        super("WorkItemLinkedResource");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemLinkedResourceCgBuilder $_addAllFields() {
        $_field("url");
        return this;
    }

    /**
     * URL of resource.
     */
    public WorkItemLinkedResourceCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of resource.
     */
    public WorkItemLinkedResourceCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
