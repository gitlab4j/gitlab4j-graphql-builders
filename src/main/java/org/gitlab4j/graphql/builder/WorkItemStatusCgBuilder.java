package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents status
 */
public class WorkItemStatusCgBuilder extends CgTypeBuilder<WorkItemStatusCgBuilder> {

    public WorkItemStatusCgBuilder() {
        super("WorkItemStatus");
    }

    /**
     * Category of the status. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemStatusCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of the status. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemStatusCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Color of the status. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color of the status. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the status. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemStatusCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the status. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemStatusCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Icon name of the status. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder iconName() {
        return $_field("iconName");
    }

    /**
     * Icon name of the status. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder iconName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iconName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the status. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the status. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the status. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the status. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the status within its category. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of the status within its category. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemStatusCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }
}
