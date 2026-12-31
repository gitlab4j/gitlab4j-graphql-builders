package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Orbit data of a group or project.
 */
public class OrbitNamespaceCgBuilder extends CgTypeBuilder<OrbitNamespaceCgBuilder> {

    public OrbitNamespaceCgBuilder() {
        super("OrbitNamespace");
    }

    /**
     * Orbit access state of the top-level group. Null for subgroups, projects, and when the user cannot read the Orbit setting of the group. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder access(Consumer<OrbitAccessCgBuilder> selection) {
        return $_field("access", new OrbitAccessCgBuilder(), selection);
    }

    /**
     * Orbit access state of the top-level group. Null for subgroups, projects, and when the user cannot read the Orbit setting of the group. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder access(OrbitAccessCgBuilder selection) {
        return $_field("access", selection);
    }

    /**
     * Orbit access state of the top-level group. Null for subgroups, projects, and when the user cannot read the Orbit setting of the group. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder access(Consumer<OrbitAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("access", new OrbitAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit access state of the top-level group. Null for subgroups, projects, and when the user cannot read the Orbit setting of the group. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder access(OrbitAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("access", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Orbit is turned on for the top-level group of the group. Null for projects. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether Orbit is turned on for the top-level group of the group. Null for projects. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when Orbit was turned on for the top-level group of the group. Null for projects, when Orbit is off, and when Orbit is not available to the current user. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder enabledAt() {
        return $_field("enabledAt");
    }

    /**
     * Timestamp when Orbit was turned on for the top-level group of the group. Null for projects, when Orbit is off, and when Orbit is not available to the current user. Introduced in GitLab 19.5: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder enabledAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing state of the group or project. Null when Orbit is not available to the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder indexing(Consumer<OrbitIndexingCgBuilder> selection) {
        return $_field("indexing", new OrbitIndexingCgBuilder(), selection);
    }

    /**
     * Indexing state of the group or project. Null when Orbit is not available to the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder indexing(OrbitIndexingCgBuilder selection) {
        return $_field("indexing", selection);
    }

    /**
     * Indexing state of the group or project. Null when Orbit is not available to the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder indexing(Consumer<OrbitIndexingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("indexing", new OrbitIndexingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing state of the group or project. Null when Orbit is not available to the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder indexing(OrbitIndexingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("indexing", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing status of the group or project. Null when Orbit is not available to the current user.
     */
    public OrbitNamespaceCgBuilder indexingStatus(Consumer<OrbitIndexingStatusCgBuilder> selection) {
        return $_field("indexingStatus", new OrbitIndexingStatusCgBuilder(), selection);
    }

    /**
     * Indexing status of the group or project. Null when Orbit is not available to the current user.
     */
    public OrbitNamespaceCgBuilder indexingStatus(OrbitIndexingStatusCgBuilder selection) {
        return $_field("indexingStatus", selection);
    }

    /**
     * Indexing status of the group or project. Null when Orbit is not available to the current user.
     */
    public OrbitNamespaceCgBuilder indexingStatus(Consumer<OrbitIndexingStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("indexingStatus", new OrbitIndexingStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing status of the group or project. Null when Orbit is not available to the current user.
     */
    public OrbitNamespaceCgBuilder indexingStatus(OrbitIndexingStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("indexingStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexed items in the group or project. Null when Orbit is not available to the current user. This field can be resolved for at most 100 groups or projects in any single request.
     */
    public OrbitNamespaceCgBuilder itemCounts(Consumer<OrbitItemCountsCgBuilder> selection) {
        return $_field("itemCounts", new OrbitItemCountsCgBuilder(), selection);
    }

    /**
     * Number of indexed items in the group or project. Null when Orbit is not available to the current user. This field can be resolved for at most 100 groups or projects in any single request.
     */
    public OrbitNamespaceCgBuilder itemCounts(OrbitItemCountsCgBuilder selection) {
        return $_field("itemCounts", selection);
    }

    /**
     * Number of indexed items in the group or project. Null when Orbit is not available to the current user. This field can be resolved for at most 100 groups or projects in any single request.
     */
    public OrbitNamespaceCgBuilder itemCounts(Consumer<OrbitItemCountsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("itemCounts", new OrbitItemCountsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexed items in the group or project. Null when Orbit is not available to the current user. This field can be resolved for at most 100 groups or projects in any single request.
     */
    public OrbitNamespaceCgBuilder itemCounts(OrbitItemCountsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("itemCounts", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit trial of the top-level group, or of the instance on GitLab Self-Managed and GitLab Dedicated. Null for subgroups, projects, when the user cannot read the trial, and when the CustomersDot request fails. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder trial(Consumer<OrbitTrialCgBuilder> selection) {
        return $_field("trial", new OrbitTrialCgBuilder(), selection);
    }

    /**
     * Orbit trial of the top-level group, or of the instance on GitLab Self-Managed and GitLab Dedicated. Null for subgroups, projects, when the user cannot read the trial, and when the CustomersDot request fails. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder trial(OrbitTrialCgBuilder selection) {
        return $_field("trial", selection);
    }

    /**
     * Orbit trial of the top-level group, or of the instance on GitLab Self-Managed and GitLab Dedicated. Null for subgroups, projects, when the user cannot read the trial, and when the CustomersDot request fails. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder trial(Consumer<OrbitTrialCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trial", new OrbitTrialCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit trial of the top-level group, or of the instance on GitLab Self-Managed and GitLab Dedicated. Null for subgroups, projects, when the user cannot read the trial, and when the CustomersDot request fails. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitNamespaceCgBuilder trial(OrbitTrialCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trial", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
