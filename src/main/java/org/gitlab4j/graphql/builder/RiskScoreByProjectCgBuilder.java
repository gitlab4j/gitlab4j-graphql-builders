package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Risk score information for a specific project.
 */
public class RiskScoreByProjectCgBuilder extends CgTypeBuilder<RiskScoreByProjectCgBuilder> {

    public RiskScoreByProjectCgBuilder() {
        super("RiskScoreByProject");
    }

    /**
     * Risk score belongs to the project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreByProjectCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Risk score belongs to the project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreByProjectCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Risk score belongs to the project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreByProjectCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Risk score belongs to the project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreByProjectCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Risk rating for the project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreByProjectCgBuilder rating() {
        return $_field("rating");
    }

    /**
     * Risk rating for the project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreByProjectCgBuilder rating(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rating", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Risk score for the project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreByProjectCgBuilder score() {
        return $_field("score");
    }

    /**
     * Risk score for the project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreByProjectCgBuilder score(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("score", new CgFieldBuilder.WithoutArgs(), options);
    }
}
