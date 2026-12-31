package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Link between a GitLab Duo Agent Platform session and another session.
 */
public class DuoWorkflowWorkflowLinkCgBuilder extends CgTypeBuilder<DuoWorkflowWorkflowLinkCgBuilder> {

    public DuoWorkflowWorkflowLinkCgBuilder() {
        super("DuoWorkflowWorkflowLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowWorkflowLinkCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("linkType");
        return this;
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowWorkflowLinkCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowWorkflowLinkCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the linked session relates to the session.
     */
    public DuoWorkflowWorkflowLinkCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * How the linked session relates to the session.
     */
    public DuoWorkflowWorkflowLinkCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Session the link points to. For a `SOURCE` link, the session that was restarted.
     */
    public DuoWorkflowWorkflowLinkCgBuilder linkedWorkflow(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("linkedWorkflow", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * Session the link points to. For a `SOURCE` link, the session that was restarted.
     */
    public DuoWorkflowWorkflowLinkCgBuilder linkedWorkflow(DuoWorkflowCgBuilder selection) {
        return $_field("linkedWorkflow", selection);
    }

    /**
     * Session the link points to. For a `SOURCE` link, the session that was restarted.
     */
    public DuoWorkflowWorkflowLinkCgBuilder linkedWorkflow(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedWorkflow", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Session the link points to. For a `SOURCE` link, the session that was restarted.
     */
    public DuoWorkflowWorkflowLinkCgBuilder linkedWorkflow(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedWorkflow", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowWorkflowLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowWorkflowLinkCgBuilder workflow(DuoWorkflowCgBuilder selection) {
        return $_field("workflow", selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowWorkflowLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowWorkflowLinkCgBuilder workflow(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
