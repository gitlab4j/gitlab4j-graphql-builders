package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupNamespaceMetadataCgBuilder extends CgTypeBuilder<GroupNamespaceMetadataCgBuilder> {

    public GroupNamespaceMetadataCgBuilder() {
        super("GroupNamespaceMetadata");
    }

    /**
     * ID of the group. Returns null for user namespaces. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder groupId() {
        return $_field("groupId");
    }

    /**
     * ID of the group. Returns null for user namespaces. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder groupId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the group has any projects. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder hasProjects() {
        return $_field("hasProjects");
    }

    /**
     * Whether the group has any projects. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder hasProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User preference for initial sort order. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder initialSort() {
        return $_field("initialSort");
    }

    /**
     * User preference for initial sort order. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder initialSort(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("initialSort", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether issue repositioning is disabled for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder isIssueRepositioningDisabled() {
        return $_field("isIssueRepositioningDisabled");
    }

    /**
     * Whether issue repositioning is disabled for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder isIssueRepositioningDisabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isIssueRepositioningDisabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum allowed attachment size (humanized). Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder maxAttachmentSize() {
        return $_field("maxAttachmentSize");
    }

    /**
     * Maximum allowed attachment size (humanized). Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder maxAttachmentSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxAttachmentSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether to show the new work item link. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder showNewWorkItem() {
        return $_field("showNewWorkItem");
    }

    /**
     * Whether to show the new work item link. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder showNewWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showNewWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time tracking limit to hours setting. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder timeTrackingLimitToHours() {
        return $_field("timeTrackingLimitToHours");
    }

    /**
     * Time tracking limit to hours setting. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceMetadataCgBuilder timeTrackingLimitToHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeTrackingLimitToHours", new CgFieldBuilder.WithoutArgs(), options);
    }
}
