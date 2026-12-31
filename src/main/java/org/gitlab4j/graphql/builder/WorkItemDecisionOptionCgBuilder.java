package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a candidate option of a work item decision.
 */
public class WorkItemDecisionOptionCgBuilder extends CgTypeBuilder<WorkItemDecisionOptionCgBuilder> {

    public WorkItemDecisionOptionCgBuilder() {
        super("WorkItemDecisionOption");
    }

    /**
     * Content of the decision option. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the decision option. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reasoning behind the decision option. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Reasoning behind the decision option. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the decision option. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the decision option. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the option is recommended by GitLab Duo. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder recommended() {
        return $_field("recommended");
    }

    /**
     * Indicates the option is recommended by GitLab Duo. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder recommended(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recommended", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the option was selected when the decision was resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder selected() {
        return $_field("selected");
    }

    /**
     * Indicates the option was selected when the decision was resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionOptionCgBuilder selected(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selected", new CgFieldBuilder.WithoutArgs(), options);
    }
}
