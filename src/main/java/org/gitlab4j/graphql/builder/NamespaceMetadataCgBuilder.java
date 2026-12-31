package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceMetadataCgBuilder extends CgTypeBuilder<NamespaceMetadataCgBuilder> {

    public NamespaceMetadataCgBuilder() {
        super("NamespaceMetadata");
    }

    /**
     * ID of the group. Returns null for user namespaces. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder groupId() {
        return $_field("groupId");
    }

    /**
     * ID of the group. Returns null for user namespaces. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder groupId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User preference for initial sort order. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder initialSort() {
        return $_field("initialSort");
    }

    /**
     * User preference for initial sort order. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder initialSort(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("initialSort", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether issue repositioning is disabled for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder isIssueRepositioningDisabled() {
        return $_field("isIssueRepositioningDisabled");
    }

    /**
     * Whether issue repositioning is disabled for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder isIssueRepositioningDisabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isIssueRepositioningDisabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum allowed attachment size (humanized). Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder maxAttachmentSize() {
        return $_field("maxAttachmentSize");
    }

    /**
     * Maximum allowed attachment size (humanized). Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder maxAttachmentSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxAttachmentSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether to show the new work item link. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder showNewWorkItem() {
        return $_field("showNewWorkItem");
    }

    /**
     * Whether to show the new work item link. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder showNewWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showNewWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time tracking limit to hours setting. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder timeTrackingLimitToHours() {
        return $_field("timeTrackingLimitToHours");
    }

    /**
     * Time tracking limit to hours setting. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceMetadataCgBuilder timeTrackingLimitToHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeTrackingLimitToHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    public NamespaceMetadataCgBuilder $_onGroupNamespaceMetadata(Consumer<GroupNamespaceMetadataCgBuilder> selection) {
        return $_on(new GroupNamespaceMetadataCgBuilder(), selection);
    }

    public NamespaceMetadataCgBuilder $_onGroupNamespaceMetadata(GroupNamespaceMetadataCgBuilder selection) {
        return $_on(selection);
    }

    public NamespaceMetadataCgBuilder $_onProjectNamespaceMetadata(Consumer<ProjectNamespaceMetadataCgBuilder> selection) {
        return $_on(new ProjectNamespaceMetadataCgBuilder(), selection);
    }

    public NamespaceMetadataCgBuilder $_onProjectNamespaceMetadata(ProjectNamespaceMetadataCgBuilder selection) {
        return $_on(selection);
    }

    public NamespaceMetadataCgBuilder $_onUserNamespaceMetadata(Consumer<UserNamespaceMetadataCgBuilder> selection) {
        return $_on(new UserNamespaceMetadataCgBuilder(), selection);
    }

    public NamespaceMetadataCgBuilder $_onUserNamespaceMetadata(UserNamespaceMetadataCgBuilder selection) {
        return $_on(selection);
    }
}
