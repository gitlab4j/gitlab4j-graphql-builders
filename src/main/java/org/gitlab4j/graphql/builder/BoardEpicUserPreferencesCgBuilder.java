package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents user preferences for a board epic
 */
public class BoardEpicUserPreferencesCgBuilder extends CgTypeBuilder<BoardEpicUserPreferencesCgBuilder> {

    public BoardEpicUserPreferencesCgBuilder() {
        super("BoardEpicUserPreferences");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BoardEpicUserPreferencesCgBuilder $_addAllFields() {
        $_field("collapsed");
        return this;
    }

    /**
     * Indicates epic should be displayed as collapsed.
     */
    public BoardEpicUserPreferencesCgBuilder collapsed() {
        return $_field("collapsed");
    }

    /**
     * Indicates epic should be displayed as collapsed.
     */
    public BoardEpicUserPreferencesCgBuilder collapsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("collapsed", new CgFieldBuilder.WithoutArgs(), options);
    }
}
