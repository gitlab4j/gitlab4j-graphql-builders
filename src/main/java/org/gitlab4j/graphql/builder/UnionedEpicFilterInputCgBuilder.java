package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class UnionedEpicFilterInputCgBuilder extends CgInputBuilder<UnionedEpicFilterInputCgBuilder> {

    public UnionedEpicFilterInputCgBuilder() {
        super("UnionedEpicFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public UnionedEpicFilterInputCgBuilder $_addAllFields() {
        $_field("labelName");
        $_field("labelNames");
        $_field("authorUsername");
        $_field("authorUsernames");
        $_field("customField");
        return this;
    }

    /**
     * Filters epics that have at least one of the given labels. Deprecated in GitLab 16.6: Use labelNames instead.
     *
     * @deprecated Use labelNames instead. Deprecated in GitLab 16.6.
     */
    @Deprecated
    public UnionedEpicFilterInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filters epics that have at least one of the given labels. Deprecated in GitLab 16.6: Use labelNames instead.
     *
     * @deprecated Use labelNames instead. Deprecated in GitLab 16.6.
     */
    @Deprecated
    public UnionedEpicFilterInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filters epics that have at least one of the given labels.
     */
    public UnionedEpicFilterInputCgBuilder labelNames() {
        return $_field("labelNames");
    }

    /**
     * Filters epics that have at least one of the given labels.
     */
    public UnionedEpicFilterInputCgBuilder labelNames(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelNames", options);
    }

    /**
     * Filters epics that are authored by one of the given users. Deprecated in GitLab 16.6: Use authorUsernames instead.
     *
     * @deprecated Use authorUsernames instead. Deprecated in GitLab 16.6.
     */
    @Deprecated
    public UnionedEpicFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filters epics that are authored by one of the given users. Deprecated in GitLab 16.6: Use authorUsernames instead.
     *
     * @deprecated Use authorUsernames instead. Deprecated in GitLab 16.6.
     */
    @Deprecated
    public UnionedEpicFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filters epics that are authored by one of the given users.
     */
    public UnionedEpicFilterInputCgBuilder authorUsernames() {
        return $_field("authorUsernames");
    }

    /**
     * Filters epics that are authored by one of the given users.
     */
    public UnionedEpicFilterInputCgBuilder authorUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsernames", options);
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedEpicFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedEpicFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedEpicFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}
