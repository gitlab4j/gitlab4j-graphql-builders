package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AiGenerateCommitMessageInputCgBuilder extends CgInputBuilder<AiGenerateCommitMessageInputCgBuilder> {

    public AiGenerateCommitMessageInputCgBuilder() {
        super("AiGenerateCommitMessageInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiGenerateCommitMessageInputCgBuilder $_addAllFields() {
        $_field("resourceId");
        return this;
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiGenerateCommitMessageInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiGenerateCommitMessageInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }
}
