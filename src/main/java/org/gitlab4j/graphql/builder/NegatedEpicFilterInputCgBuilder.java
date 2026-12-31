package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class NegatedEpicFilterInputCgBuilder extends CgInputBuilder<NegatedEpicFilterInputCgBuilder> {

    public NegatedEpicFilterInputCgBuilder() {
        super("NegatedEpicFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public NegatedEpicFilterInputCgBuilder $_addAllFields() {
        $_field("labelName");
        $_field("authorUsername");
        $_field("myReactionEmoji");
        $_field("customField");
        return this;
    }

    /**
     * Filter by label name.
     */
    public NegatedEpicFilterInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filter by label name.
     */
    public NegatedEpicFilterInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filter by author username.
     */
    public NegatedEpicFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filter by author username.
     */
    public NegatedEpicFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filter by reaction emoji applied by the current user.
     */
    public NegatedEpicFilterInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter by reaction emoji applied by the current user.
     */
    public NegatedEpicFilterInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedEpicFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedEpicFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedEpicFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}
