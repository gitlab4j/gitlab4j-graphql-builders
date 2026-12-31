package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Presets for GitLab Duo Chat window based on current context
 */
public class ContextPresetCgBuilder extends CgTypeBuilder<ContextPresetCgBuilder> {

    public ContextPresetCgBuilder() {
        super("ContextPreset");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContextPresetCgBuilder $_addAllFields() {
        $_field("aiResourceData");
        $_field("questions");
        return this;
    }

    /**
     * Serialized representation of the AI resource in the current context.
     */
    public ContextPresetCgBuilder aiResourceData() {
        return $_field("aiResourceData");
    }

    /**
     * Serialized representation of the AI resource in the current context.
     */
    public ContextPresetCgBuilder aiResourceData(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiResourceData", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suggested questions grouped by category. Not affected by questionCount. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ContextPresetCgBuilder questionCategories(Consumer<AiChatQuestionCategoryCgBuilder> selection) {
        return $_field("questionCategories", new AiChatQuestionCategoryCgBuilder(), selection);
    }

    /**
     * Suggested questions grouped by category. Not affected by questionCount. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ContextPresetCgBuilder questionCategories(AiChatQuestionCategoryCgBuilder selection) {
        return $_field("questionCategories", selection);
    }

    /**
     * Suggested questions grouped by category. Not affected by questionCount. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ContextPresetCgBuilder questionCategories(Consumer<AiChatQuestionCategoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("questionCategories", new AiChatQuestionCategoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suggested questions grouped by category. Not affected by questionCount. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ContextPresetCgBuilder questionCategories(AiChatQuestionCategoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("questionCategories", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of questions that the user can ask GitLab Duo Chat from the current page.
     */
    public ContextPresetCgBuilder questions() {
        return $_field("questions");
    }

    /**
     * Array of questions that the user can ask GitLab Duo Chat from the current page.
     */
    public ContextPresetCgBuilder questions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("questions", new CgFieldBuilder.WithoutArgs(), options);
    }
}
