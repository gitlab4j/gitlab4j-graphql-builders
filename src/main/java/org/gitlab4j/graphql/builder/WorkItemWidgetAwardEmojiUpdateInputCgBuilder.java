package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetAwardEmojiUpdateInputCgBuilder extends CgInputBuilder<WorkItemWidgetAwardEmojiUpdateInputCgBuilder> {

    public WorkItemWidgetAwardEmojiUpdateInputCgBuilder() {
        super("WorkItemWidgetAwardEmojiUpdateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetAwardEmojiUpdateInputCgBuilder $_addAllFields() {
        $_field("action");
        $_field("name");
        return this;
    }

    /**
     * Action for the update.
     */
    public WorkItemWidgetAwardEmojiUpdateInputCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action for the update.
     */
    public WorkItemWidgetAwardEmojiUpdateInputCgBuilder action(Consumer<CgInputFieldBuilder> options) {
        return $_field("action", options);
    }

    /**
     * Emoji name.
     */
    public WorkItemWidgetAwardEmojiUpdateInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Emoji name.
     */
    public WorkItemWidgetAwardEmojiUpdateInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }
}
