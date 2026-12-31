package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI session activity in a single project.
 */
public class AiGovernanceProjectActivityCgBuilder extends CgTypeBuilder<AiGovernanceProjectActivityCgBuilder> {

    public AiGovernanceProjectActivityCgBuilder() {
        super("AiGovernanceProjectActivity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceProjectActivityCgBuilder $_addAllFields() {
        $_field("sessionCount");
        return this;
    }

    /**
     * Project the sessions ran in. Resolves to null when the current user cannot read the project.
     */
    public AiGovernanceProjectActivityCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the sessions ran in. Resolves to null when the current user cannot read the project.
     */
    public AiGovernanceProjectActivityCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the sessions ran in. Resolves to null when the current user cannot read the project.
     */
    public AiGovernanceProjectActivityCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the sessions ran in. Resolves to null when the current user cannot read the project.
     */
    public AiGovernanceProjectActivityCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of AI sessions in the project in the selected timeframe.
     */
    public AiGovernanceProjectActivityCgBuilder sessionCount() {
        return $_field("sessionCount");
    }

    /**
     * Number of AI sessions in the project in the selected timeframe.
     */
    public AiGovernanceProjectActivityCgBuilder sessionCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
