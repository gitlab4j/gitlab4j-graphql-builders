package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Category of suggested questions for GitLab Duo Chat
 */
public class AiChatQuestionCategoryCgBuilder extends CgTypeBuilder<AiChatQuestionCategoryCgBuilder> {

    public AiChatQuestionCategoryCgBuilder() {
        super("AiChatQuestionCategory");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiChatQuestionCategoryCgBuilder $_addAllFields() {
        $_field("contextual");
        $_field("key");
        $_field("questions");
        $_field("title");
        return this;
    }

    /**
     * Indicates whether the questions are about the resource on the current page. At most one category is contextual, and the agent category, when present, is returned before it.
     */
    public AiChatQuestionCategoryCgBuilder contextual() {
        return $_field("contextual");
    }

    /**
     * Indicates whether the questions are about the resource on the current page. At most one category is contextual, and the agent category, when present, is returned before it.
     */
    public AiChatQuestionCategoryCgBuilder contextual(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contextual", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stable identifier of the category. `agent` for the agent category, the current page type for contextual categories, for example `merge_request` or `blob`, and the topic for static ones, for example `security`.
     */
    public AiChatQuestionCategoryCgBuilder key() {
        return $_field("key");
    }

    /**
     * Stable identifier of the category. `agent` for the agent category, the current page type for contextual categories, for example `merge_request` or `blob`, and the topic for static ones, for example `security`.
     */
    public AiChatQuestionCategoryCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suggested questions in the category.
     */
    public AiChatQuestionCategoryCgBuilder questions() {
        return $_field("questions");
    }

    /**
     * Suggested questions in the category.
     */
    public AiChatQuestionCategoryCgBuilder questions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("questions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display title of the category, for example the name of the selected agent or the reference of the current resource.
     */
    public AiChatQuestionCategoryCgBuilder title() {
        return $_field("title");
    }

    /**
     * Display title of the category, for example the name of the selected agent or the reference of the current resource.
     */
    public AiChatQuestionCategoryCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
