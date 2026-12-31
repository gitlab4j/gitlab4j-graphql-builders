package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an epic on an issue board
 */
public class BoardEpicCgBuilder extends CgTypeBuilder<BoardEpicCgBuilder> {

    public BoardEpicCgBuilder() {
        super("BoardEpic");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BoardEpicCgBuilder $_addAllFields() {
        $_field("blocked");
        $_field("blockedByCount");
        $_field("blockingCount");
        $_field("closedAt");
        $_field("color");
        $_field("confidential");
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("downvotes");
        $_field("dueDate");
        $_field("dueDateFixed");
        $_field("dueDateFromInheritedSource");
        $_field("dueDateFromMilestones");
        $_field("dueDateIsFixed");
        $_field("hasChildren");
        $_field("hasChildrenWithinTimeframe");
        $_field("hasIssues");
        $_field("hasParent");
        $_field("id");
        $_field("iid");
        $_field("name");
        $_field("reference");
        $_field("relationPath");
        $_field("relativePosition");
        $_field("startDate");
        $_field("startDateFixed");
        $_field("startDateFromInheritedSource");
        $_field("startDateFromMilestones");
        $_field("startDateIsFixed");
        $_field("state");
        $_field("subscribed");
        $_field("textColor");
        $_field("title");
        $_field("titleHtml");
        $_field("updatedAt");
        $_field("upvotes");
        $_field("userDiscussionsCount");
        $_field("userNotesCount");
        $_field("webPath");
        $_field("webUrl");
        $_field("workItemId");
        return this;
    }

    /**
     * Ancestors (parents) of the epic.
     */
    public BoardEpicCgBuilder ancestors(Consumer<EpicConnectionCgBuilder> selection) {
        return $_field("ancestors", new EpicConnectionCgBuilder(), selection);
    }

    /**
     * Ancestors (parents) of the epic.
     */
    public BoardEpicCgBuilder ancestors(EpicConnectionCgBuilder selection) {
        return $_field("ancestors", selection);
    }

    /**
     * Ancestors (parents) of the epic.
     */
    public BoardEpicCgBuilder ancestors(Consumer<EpicConnectionCgBuilder> selection, Consumer<AncestorsArgs> options) {
        return $_field("ancestors", new EpicConnectionCgBuilder(), selection, new AncestorsArgs(), options);
    }

    /**
     * Ancestors (parents) of the epic.
     */
    public BoardEpicCgBuilder ancestors(EpicConnectionCgBuilder selection, Consumer<AncestorsArgs> options) {
        return $_field("ancestors", selection, new AncestorsArgs(), options);
    }

    /**
     * Author of the epic.
     */
    public BoardEpicCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the epic.
     */
    public BoardEpicCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the epic.
     */
    public BoardEpicCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the epic.
     */
    public BoardEpicCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of emoji reactions associated with the epic.
     */
    public BoardEpicCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection);
    }

    /**
     * List of emoji reactions associated with the epic.
     */
    public BoardEpicCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection) {
        return $_field("awardEmoji", selection);
    }

    /**
     * List of emoji reactions associated with the epic.
     */
    public BoardEpicCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection, new AwardEmojiArgs(), options);
    }

    /**
     * List of emoji reactions associated with the epic.
     */
    public BoardEpicCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", selection, new AwardEmojiArgs(), options);
    }

    /**
     * Indicates the epic is blocked.
     */
    public BoardEpicCgBuilder blocked() {
        return $_field("blocked");
    }

    /**
     * Indicates the epic is blocked.
     */
    public BoardEpicCgBuilder blocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of epics blocking the epic.
     */
    public BoardEpicCgBuilder blockedByCount() {
        return $_field("blockedByCount");
    }

    /**
     * Count of epics blocking the epic.
     */
    public BoardEpicCgBuilder blockedByCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedByCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Epics blocking the epic.
     */
    public BoardEpicCgBuilder blockedByEpics(Consumer<EpicConnectionCgBuilder> selection) {
        return $_field("blockedByEpics", new EpicConnectionCgBuilder(), selection);
    }

    /**
     * Epics blocking the epic.
     */
    public BoardEpicCgBuilder blockedByEpics(EpicConnectionCgBuilder selection) {
        return $_field("blockedByEpics", selection);
    }

    /**
     * Epics blocking the epic.
     */
    public BoardEpicCgBuilder blockedByEpics(Consumer<EpicConnectionCgBuilder> selection, Consumer<BlockedByEpicsArgs> options) {
        return $_field("blockedByEpics", new EpicConnectionCgBuilder(), selection, new BlockedByEpicsArgs(), options);
    }

    /**
     * Epics blocking the epic.
     */
    public BoardEpicCgBuilder blockedByEpics(EpicConnectionCgBuilder selection, Consumer<BlockedByEpicsArgs> options) {
        return $_field("blockedByEpics", selection, new BlockedByEpicsArgs(), options);
    }

    /**
     * Count of epics that the epic is blocking.
     */
    public BoardEpicCgBuilder blockingCount() {
        return $_field("blockingCount");
    }

    /**
     * Count of epics that the epic is blocking.
     */
    public BoardEpicCgBuilder blockingCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockingCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Children (sub-epics) of the epic.
     */
    public BoardEpicCgBuilder children(Consumer<EpicConnectionCgBuilder> selection) {
        return $_field("children", new EpicConnectionCgBuilder(), selection);
    }

    /**
     * Children (sub-epics) of the epic.
     */
    public BoardEpicCgBuilder children(EpicConnectionCgBuilder selection) {
        return $_field("children", selection);
    }

    /**
     * Children (sub-epics) of the epic.
     */
    public BoardEpicCgBuilder children(Consumer<EpicConnectionCgBuilder> selection, Consumer<ChildrenArgs> options) {
        return $_field("children", new EpicConnectionCgBuilder(), selection, new ChildrenArgs(), options);
    }

    /**
     * Children (sub-epics) of the epic.
     */
    public BoardEpicCgBuilder children(EpicConnectionCgBuilder selection, Consumer<ChildrenArgs> options) {
        return $_field("children", selection, new ChildrenArgs(), options);
    }

    /**
     * Timestamp of when the epic was closed.
     */
    public BoardEpicCgBuilder closedAt() {
        return $_field("closedAt");
    }

    /**
     * Timestamp of when the epic was closed.
     */
    public BoardEpicCgBuilder closedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Color of the epic.
     */
    public BoardEpicCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color of the epic.
     */
    public BoardEpicCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public BoardEpicCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public BoardEpicCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public BoardEpicCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public BoardEpicCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * Indicates if the epic is confidential.
     */
    public BoardEpicCgBuilder confidential() {
        return $_field("confidential");
    }

    /**
     * Indicates if the epic is confidential.
     */
    public BoardEpicCgBuilder confidential(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confidential", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the epic was created.
     */
    public BoardEpicCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the epic was created.
     */
    public BoardEpicCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public BoardEpicCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items for the current user.
     */
    public BoardEpicCgBuilder currentUserTodos(TodoConnectionCgBuilder selection) {
        return $_field("currentUserTodos", selection);
    }

    /**
     * To-do items for the current user.
     */
    public BoardEpicCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public BoardEpicCgBuilder currentUserTodos(TodoConnectionCgBuilder selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * Default Project for issue creation. Based on the project the user created the last issue in.
     */
    public BoardEpicCgBuilder defaultProjectForIssueCreation(Consumer<ProjectCgBuilder> selection) {
        return $_field("defaultProjectForIssueCreation", new ProjectCgBuilder(), selection);
    }

    /**
     * Default Project for issue creation. Based on the project the user created the last issue in.
     */
    public BoardEpicCgBuilder defaultProjectForIssueCreation(ProjectCgBuilder selection) {
        return $_field("defaultProjectForIssueCreation", selection);
    }

    /**
     * Default Project for issue creation. Based on the project the user created the last issue in.
     */
    public BoardEpicCgBuilder defaultProjectForIssueCreation(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultProjectForIssueCreation", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default Project for issue creation. Based on the project the user created the last issue in.
     */
    public BoardEpicCgBuilder defaultProjectForIssueCreation(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultProjectForIssueCreation", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of open and closed descendant epics and issues.
     */
    public BoardEpicCgBuilder descendantCounts(Consumer<EpicDescendantCountCgBuilder> selection) {
        return $_field("descendantCounts", new EpicDescendantCountCgBuilder(), selection);
    }

    /**
     * Number of open and closed descendant epics and issues.
     */
    public BoardEpicCgBuilder descendantCounts(EpicDescendantCountCgBuilder selection) {
        return $_field("descendantCounts", selection);
    }

    /**
     * Number of open and closed descendant epics and issues.
     */
    public BoardEpicCgBuilder descendantCounts(Consumer<EpicDescendantCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descendantCounts", new EpicDescendantCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of open and closed descendant epics and issues.
     */
    public BoardEpicCgBuilder descendantCounts(EpicDescendantCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descendantCounts", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of open and closed issues in the epic and its descendants.
     */
    public BoardEpicCgBuilder descendantWeightSum(Consumer<EpicDescendantWeightsCgBuilder> selection) {
        return $_field("descendantWeightSum", new EpicDescendantWeightsCgBuilder(), selection);
    }

    /**
     * Total weight of open and closed issues in the epic and its descendants.
     */
    public BoardEpicCgBuilder descendantWeightSum(EpicDescendantWeightsCgBuilder selection) {
        return $_field("descendantWeightSum", selection);
    }

    /**
     * Total weight of open and closed issues in the epic and its descendants.
     */
    public BoardEpicCgBuilder descendantWeightSum(Consumer<EpicDescendantWeightsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descendantWeightSum", new EpicDescendantWeightsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of open and closed issues in the epic and its descendants.
     */
    public BoardEpicCgBuilder descendantWeightSum(EpicDescendantWeightsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descendantWeightSum", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the epic.
     */
    public BoardEpicCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the epic.
     */
    public BoardEpicCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public BoardEpicCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public BoardEpicCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public BoardEpicCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public BoardEpicCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public BoardEpicCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public BoardEpicCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * Number of downvotes the epic has received.
     */
    public BoardEpicCgBuilder downvotes() {
        return $_field("downvotes");
    }

    /**
     * Number of downvotes the epic has received.
     */
    public BoardEpicCgBuilder downvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Due date of the epic.
     */
    public BoardEpicCgBuilder dueDate() {
        return $_field("dueDate");
    }

    /**
     * Due date of the epic.
     */
    public BoardEpicCgBuilder dueDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fixed due date of the epic.
     */
    public BoardEpicCgBuilder dueDateFixed() {
        return $_field("dueDateFixed");
    }

    /**
     * Fixed due date of the epic.
     */
    public BoardEpicCgBuilder dueDateFixed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDateFixed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inherited due date of the epic from child epics or milestones.
     */
    public BoardEpicCgBuilder dueDateFromInheritedSource() {
        return $_field("dueDateFromInheritedSource");
    }

    /**
     * Inherited due date of the epic from child epics or milestones.
     */
    public BoardEpicCgBuilder dueDateFromInheritedSource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDateFromInheritedSource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inherited due date of the epic from milestones.
     */
    public BoardEpicCgBuilder dueDateFromMilestones() {
        return $_field("dueDateFromMilestones");
    }

    /**
     * Inherited due date of the epic from milestones.
     */
    public BoardEpicCgBuilder dueDateFromMilestones(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDateFromMilestones", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the due date has been manually set.
     */
    public BoardEpicCgBuilder dueDateIsFixed() {
        return $_field("dueDateIsFixed");
    }

    /**
     * Indicates if the due date has been manually set.
     */
    public BoardEpicCgBuilder dueDateIsFixed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDateIsFixed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of events associated with the object.
     */
    public BoardEpicCgBuilder events(Consumer<EventConnectionCgBuilder> selection) {
        return $_field("events", new EventConnectionCgBuilder(), selection);
    }

    /**
     * List of events associated with the object.
     */
    public BoardEpicCgBuilder events(EventConnectionCgBuilder selection) {
        return $_field("events", selection);
    }

    /**
     * List of events associated with the object.
     */
    public BoardEpicCgBuilder events(Consumer<EventConnectionCgBuilder> selection, Consumer<EventsArgs> options) {
        return $_field("events", new EventConnectionCgBuilder(), selection, new EventsArgs(), options);
    }

    /**
     * List of events associated with the object.
     */
    public BoardEpicCgBuilder events(EventConnectionCgBuilder selection, Consumer<EventsArgs> options) {
        return $_field("events", selection, new EventsArgs(), options);
    }

    /**
     * Group to which the epic belongs.
     */
    public BoardEpicCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group to which the epic belongs.
     */
    public BoardEpicCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group to which the epic belongs.
     */
    public BoardEpicCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group to which the epic belongs.
     */
    public BoardEpicCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the epic has children.
     */
    public BoardEpicCgBuilder hasChildren() {
        return $_field("hasChildren");
    }

    /**
     * Indicates if the epic has children.
     */
    public BoardEpicCgBuilder hasChildren(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasChildren", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the epic has children in the specified timeframe.
     */
    public BoardEpicCgBuilder hasChildrenWithinTimeframe() {
        return $_field("hasChildrenWithinTimeframe");
    }

    /**
     * Indicates if the epic has children in the specified timeframe.
     */
    public BoardEpicCgBuilder hasChildrenWithinTimeframe(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasChildrenWithinTimeframe", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the epic has direct issues.
     */
    public BoardEpicCgBuilder hasIssues() {
        return $_field("hasIssues");
    }

    /**
     * Indicates if the epic has direct issues.
     */
    public BoardEpicCgBuilder hasIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the epic has a parent epic.
     */
    public BoardEpicCgBuilder hasParent() {
        return $_field("hasParent");
    }

    /**
     * Indicates if the epic has a parent epic.
     */
    public BoardEpicCgBuilder hasParent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasParent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current health status of the epic.
     */
    public BoardEpicCgBuilder healthStatus(Consumer<EpicHealthStatusCgBuilder> selection) {
        return $_field("healthStatus", new EpicHealthStatusCgBuilder(), selection);
    }

    /**
     * Current health status of the epic.
     */
    public BoardEpicCgBuilder healthStatus(EpicHealthStatusCgBuilder selection) {
        return $_field("healthStatus", selection);
    }

    /**
     * Current health status of the epic.
     */
    public BoardEpicCgBuilder healthStatus(Consumer<EpicHealthStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", new EpicHealthStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current health status of the epic.
     */
    public BoardEpicCgBuilder healthStatus(EpicHealthStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the epic.
     */
    public BoardEpicCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the epic.
     */
    public BoardEpicCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the epic.
     */
    public BoardEpicCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the epic.
     */
    public BoardEpicCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of issues associated with the epic.
     */
    public BoardEpicCgBuilder issues(Consumer<EpicIssueConnectionCgBuilder> selection) {
        return $_field("issues", new EpicIssueConnectionCgBuilder(), selection);
    }

    /**
     * A list of issues associated with the epic.
     */
    public BoardEpicCgBuilder issues(EpicIssueConnectionCgBuilder selection) {
        return $_field("issues", selection);
    }

    /**
     * A list of issues associated with the epic.
     */
    public BoardEpicCgBuilder issues(Consumer<EpicIssueConnectionCgBuilder> selection, Consumer<IssuesArgs> options) {
        return $_field("issues", new EpicIssueConnectionCgBuilder(), selection, new IssuesArgs(), options);
    }

    /**
     * A list of issues associated with the epic.
     */
    public BoardEpicCgBuilder issues(EpicIssueConnectionCgBuilder selection, Consumer<IssuesArgs> options) {
        return $_field("issues", selection, new IssuesArgs(), options);
    }

    /**
     * Labels assigned to the epic.
     */
    public BoardEpicCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels assigned to the epic.
     */
    public BoardEpicCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels assigned to the epic.
     */
    public BoardEpicCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels assigned to the epic.
     */
    public BoardEpicCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Work items linked to the epic.
     */
    public BoardEpicCgBuilder linkedWorkItems(Consumer<LinkedWorkItemTypeConnectionCgBuilder> selection) {
        return $_field("linkedWorkItems", new LinkedWorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Work items linked to the epic.
     */
    public BoardEpicCgBuilder linkedWorkItems(LinkedWorkItemTypeConnectionCgBuilder selection) {
        return $_field("linkedWorkItems", selection);
    }

    /**
     * Work items linked to the epic.
     */
    public BoardEpicCgBuilder linkedWorkItems(Consumer<LinkedWorkItemTypeConnectionCgBuilder> selection, Consumer<LinkedWorkItemsArgs> options) {
        return $_field("linkedWorkItems", new LinkedWorkItemTypeConnectionCgBuilder(), selection, new LinkedWorkItemsArgs(), options);
    }

    /**
     * Work items linked to the epic.
     */
    public BoardEpicCgBuilder linkedWorkItems(LinkedWorkItemTypeConnectionCgBuilder selection, Consumer<LinkedWorkItemsArgs> options) {
        return $_field("linkedWorkItems", selection, new LinkedWorkItemsArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public BoardEpicCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public BoardEpicCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public BoardEpicCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public BoardEpicCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public BoardEpicCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public BoardEpicCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * Parent epic of the epic.
     */
    public BoardEpicCgBuilder parent(Consumer<EpicCgBuilder> selection) {
        return $_field("parent", new EpicCgBuilder(), selection);
    }

    /**
     * Parent epic of the epic.
     */
    public BoardEpicCgBuilder parent(EpicCgBuilder selection) {
        return $_field("parent", selection);
    }

    /**
     * Parent epic of the epic.
     */
    public BoardEpicCgBuilder parent(Consumer<EpicCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parent", new EpicCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parent epic of the epic.
     */
    public BoardEpicCgBuilder parent(EpicCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of participants for the epic.
     */
    public BoardEpicCgBuilder participants(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("participants", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * List of participants for the epic.
     */
    public BoardEpicCgBuilder participants(UserCoreConnectionCgBuilder selection) {
        return $_field("participants", selection);
    }

    /**
     * List of participants for the epic.
     */
    public BoardEpicCgBuilder participants(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", new UserCoreConnectionCgBuilder(), selection, new ParticipantsArgs(), options);
    }

    /**
     * List of participants for the epic.
     */
    public BoardEpicCgBuilder participants(UserCoreConnectionCgBuilder selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", selection, new ParticipantsArgs(), options);
    }

    /**
     * Internal reference of the epic. Returned in shortened format by default.
     */
    public BoardEpicCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Internal reference of the epic. Returned in shortened format by default.
     */
    public BoardEpicCgBuilder reference(Consumer<ReferenceArgs> options) {
        return $_field("reference", new ReferenceArgs(), options);
    }

    /**
     * URI path of the epic-issue relationship.
     */
    public BoardEpicCgBuilder relationPath() {
        return $_field("relationPath");
    }

    /**
     * URI path of the epic-issue relationship.
     */
    public BoardEpicCgBuilder relationPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("relationPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative position of the epic in the epic tree.
     */
    public BoardEpicCgBuilder relativePosition() {
        return $_field("relativePosition");
    }

    /**
     * Relative position of the epic in the epic tree.
     */
    public BoardEpicCgBuilder relativePosition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("relativePosition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start date of the epic.
     */
    public BoardEpicCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Start date of the epic.
     */
    public BoardEpicCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fixed start date of the epic.
     */
    public BoardEpicCgBuilder startDateFixed() {
        return $_field("startDateFixed");
    }

    /**
     * Fixed start date of the epic.
     */
    public BoardEpicCgBuilder startDateFixed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDateFixed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inherited start date of the epic from child epics or milestones.
     */
    public BoardEpicCgBuilder startDateFromInheritedSource() {
        return $_field("startDateFromInheritedSource");
    }

    /**
     * Inherited start date of the epic from child epics or milestones.
     */
    public BoardEpicCgBuilder startDateFromInheritedSource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDateFromInheritedSource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inherited start date of the epic from milestones.
     */
    public BoardEpicCgBuilder startDateFromMilestones() {
        return $_field("startDateFromMilestones");
    }

    /**
     * Inherited start date of the epic from milestones.
     */
    public BoardEpicCgBuilder startDateFromMilestones(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDateFromMilestones", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the start date has been manually set.
     */
    public BoardEpicCgBuilder startDateIsFixed() {
        return $_field("startDateIsFixed");
    }

    /**
     * Indicates if the start date has been manually set.
     */
    public BoardEpicCgBuilder startDateIsFixed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDateIsFixed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the epic.
     */
    public BoardEpicCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the epic.
     */
    public BoardEpicCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the currently logged in user is subscribed to the epic.
     */
    public BoardEpicCgBuilder subscribed() {
        return $_field("subscribed");
    }

    /**
     * Indicates the currently logged in user is subscribed to the epic.
     */
    public BoardEpicCgBuilder subscribed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscribed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text color generated for the epic.
     */
    public BoardEpicCgBuilder textColor() {
        return $_field("textColor");
    }

    /**
     * Text color generated for the epic.
     */
    public BoardEpicCgBuilder textColor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("textColor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the epic.
     */
    public BoardEpicCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the epic.
     */
    public BoardEpicCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `title`
     */
    public BoardEpicCgBuilder titleHtml() {
        return $_field("titleHtml");
    }

    /**
     * HTML rendering of `title`
     */
    public BoardEpicCgBuilder titleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the epic was updated.
     */
    public BoardEpicCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the epic was updated.
     */
    public BoardEpicCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of upvotes the epic has received.
     */
    public BoardEpicCgBuilder upvotes() {
        return $_field("upvotes");
    }

    /**
     * Number of upvotes the epic has received.
     */
    public BoardEpicCgBuilder upvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user discussions in the epic.
     */
    public BoardEpicCgBuilder userDiscussionsCount() {
        return $_field("userDiscussionsCount");
    }

    /**
     * Number of user discussions in the epic.
     */
    public BoardEpicCgBuilder userDiscussionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userDiscussionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user notes of the epic.
     */
    public BoardEpicCgBuilder userNotesCount() {
        return $_field("userNotesCount");
    }

    /**
     * Number of user notes of the epic.
     */
    public BoardEpicCgBuilder userNotesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userNotesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public BoardEpicCgBuilder userPermissions(Consumer<EpicPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new EpicPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public BoardEpicCgBuilder userPermissions(EpicPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public BoardEpicCgBuilder userPermissions(Consumer<EpicPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new EpicPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public BoardEpicCgBuilder userPermissions(EpicPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User preferences for the epic on the issue board.
     */
    public BoardEpicCgBuilder userPreferences(Consumer<BoardEpicUserPreferencesCgBuilder> selection) {
        return $_field("userPreferences", new BoardEpicUserPreferencesCgBuilder(), selection);
    }

    /**
     * User preferences for the epic on the issue board.
     */
    public BoardEpicCgBuilder userPreferences(BoardEpicUserPreferencesCgBuilder selection) {
        return $_field("userPreferences", selection);
    }

    /**
     * User preferences for the epic on the issue board.
     */
    public BoardEpicCgBuilder userPreferences(Consumer<BoardEpicUserPreferencesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPreferences", new BoardEpicUserPreferencesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User preferences for the epic on the issue board.
     */
    public BoardEpicCgBuilder userPreferences(BoardEpicUserPreferencesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPreferences", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the epic.
     */
    public BoardEpicCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the epic.
     */
    public BoardEpicCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the epic.
     */
    public BoardEpicCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the epic.
     */
    public BoardEpicCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the corresponding work item for a legacy epic.
     */
    public BoardEpicCgBuilder workItemId() {
        return $_field("workItemId");
    }

    /**
     * ID of the corresponding work item for a legacy epic.
     */
    public BoardEpicCgBuilder workItemId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>ancestors</code>. The required ones are always parameters of the method.
     */
    public static class AncestorsArgs extends CgFieldBuilder<AncestorsArgs> {

        public AncestorsArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("search");
            $_arg("in");
            $_arg("iid");
            $_arg("iids");
            $_arg("state");
            $_arg("sort");
            $_arg("authorUsername");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("iidStartsWith");
            $_arg("includeAncestorGroups");
            $_arg("includeDescendantGroups");
            $_arg("confidential");
            $_arg("myReactionEmoji");
            $_arg("subscribed");
            $_arg("customField");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("not");
            $_arg("or");
            $_arg("topLevelHierarchyOnly");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List items overlapping the given timeframe.
         */
        public AncestorsArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * List items overlapping the given timeframe.
         */
        public AncestorsArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * List items overlapping the given timeframe.
         */
        public AncestorsArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
        }

        /**
         * Search query for title or description.
         */
        public AncestorsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public AncestorsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public AncestorsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public AncestorsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * IID of the epic, e.g., "1".
         */
        public AncestorsArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the epic, e.g., "1".
         */
        public AncestorsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of epics, e.g., `[1, 2]`.
         */
        public AncestorsArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of epics, e.g., `[1, 2]`.
         */
        public AncestorsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Filter epics by state.
         */
        public AncestorsArgs state() {
            return $_arg("state");
        }

        /**
         * Filter epics by state.
         */
        public AncestorsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * List epics by sort order.
         */
        public AncestorsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List epics by sort order.
         */
        public AncestorsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter epics by author.
         */
        public AncestorsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter epics by author.
         */
        public AncestorsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Filter epics by labels.
         */
        public AncestorsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Filter epics by labels.
         */
        public AncestorsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Filter epics by milestone title, computed from epic's issues.
         */
        public AncestorsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Filter epics by milestone title, computed from epic's issues.
         */
        public AncestorsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter epics by IID for autocomplete.
         */
        public AncestorsArgs iidStartsWith() {
            return $_arg("iidStartsWith");
        }

        /**
         * Filter epics by IID for autocomplete.
         */
        public AncestorsArgs iidStartsWith(Consumer<CgArgBuilder> options) {
            return $_arg("iidStartsWith", options);
        }

        /**
         * Include epics from ancestor groups.
         */
        public AncestorsArgs includeAncestorGroups() {
            return $_arg("includeAncestorGroups");
        }

        /**
         * Include epics from ancestor groups.
         */
        public AncestorsArgs includeAncestorGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestorGroups", options);
        }

        /**
         * Include epics from descendant groups.
         */
        public AncestorsArgs includeDescendantGroups() {
            return $_arg("includeDescendantGroups");
        }

        /**
         * Include epics from descendant groups.
         */
        public AncestorsArgs includeDescendantGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendantGroups", options);
        }

        /**
         * Filter epics by given confidentiality.
         */
        public AncestorsArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter epics by given confidentiality.
         */
        public AncestorsArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public AncestorsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public AncestorsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Epics the current user is subscribed to.
         */
        public AncestorsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Epics the current user is subscribed to.
         */
        public AncestorsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public AncestorsArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public AncestorsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public AncestorsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * Epics created after the date.
         */
        public AncestorsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Epics created after the date.
         */
        public AncestorsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Epics created before the date.
         */
        public AncestorsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Epics created before the date.
         */
        public AncestorsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Epics updated after the date.
         */
        public AncestorsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Epics updated after the date.
         */
        public AncestorsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Epics updated before the date.
         */
        public AncestorsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Epics updated before the date.
         */
        public AncestorsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Negated epic arguments.
         */
        public AncestorsArgs not() {
            return $_arg("not");
        }

        /**
         * Negated epic arguments.
         */
        public AncestorsArgs not(Consumer<NegatedEpicFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedEpicFilterInputCgBuilder(), selection);
        }

        /**
         * Negated epic arguments.
         */
        public AncestorsArgs not(Consumer<NegatedEpicFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedEpicFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AncestorsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AncestorsArgs or(Consumer<UnionedEpicFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedEpicFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AncestorsArgs or(Consumer<UnionedEpicFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedEpicFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter epics with a top-level hierarchy.
         */
        public AncestorsArgs topLevelHierarchyOnly() {
            return $_arg("topLevelHierarchyOnly");
        }

        /**
         * Filter epics with a top-level hierarchy.
         */
        public AncestorsArgs topLevelHierarchyOnly(Consumer<CgArgBuilder> options) {
            return $_arg("topLevelHierarchyOnly", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AncestorsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AncestorsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AncestorsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AncestorsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AncestorsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AncestorsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AncestorsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AncestorsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>awardEmoji</code>. The required ones are always parameters of the method.
     */
    public static class AwardEmojiArgs extends CgFieldBuilder<AwardEmojiArgs> {

        public AwardEmojiArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AwardEmojiArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AwardEmojiArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AwardEmojiArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AwardEmojiArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AwardEmojiArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AwardEmojiArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AwardEmojiArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AwardEmojiArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>blockedByEpics</code>. The required ones are always parameters of the method.
     */
    public static class BlockedByEpicsArgs extends CgFieldBuilder<BlockedByEpicsArgs> {

        public BlockedByEpicsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BlockedByEpicsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BlockedByEpicsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BlockedByEpicsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BlockedByEpicsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BlockedByEpicsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BlockedByEpicsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BlockedByEpicsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BlockedByEpicsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>children</code>. The required ones are always parameters of the method.
     */
    public static class ChildrenArgs extends CgFieldBuilder<ChildrenArgs> {

        public ChildrenArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("search");
            $_arg("in");
            $_arg("iid");
            $_arg("iids");
            $_arg("state");
            $_arg("sort");
            $_arg("authorUsername");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("iidStartsWith");
            $_arg("includeAncestorGroups");
            $_arg("includeDescendantGroups");
            $_arg("confidential");
            $_arg("myReactionEmoji");
            $_arg("subscribed");
            $_arg("customField");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("not");
            $_arg("or");
            $_arg("topLevelHierarchyOnly");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List items overlapping the given timeframe.
         */
        public ChildrenArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * List items overlapping the given timeframe.
         */
        public ChildrenArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * List items overlapping the given timeframe.
         */
        public ChildrenArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
        }

        /**
         * Search query for title or description.
         */
        public ChildrenArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public ChildrenArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public ChildrenArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public ChildrenArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * IID of the epic, e.g., "1".
         */
        public ChildrenArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the epic, e.g., "1".
         */
        public ChildrenArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of epics, e.g., `[1, 2]`.
         */
        public ChildrenArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of epics, e.g., `[1, 2]`.
         */
        public ChildrenArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Filter epics by state.
         */
        public ChildrenArgs state() {
            return $_arg("state");
        }

        /**
         * Filter epics by state.
         */
        public ChildrenArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * List epics by sort order.
         */
        public ChildrenArgs sort() {
            return $_arg("sort");
        }

        /**
         * List epics by sort order.
         */
        public ChildrenArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter epics by author.
         */
        public ChildrenArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter epics by author.
         */
        public ChildrenArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Filter epics by labels.
         */
        public ChildrenArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Filter epics by labels.
         */
        public ChildrenArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Filter epics by milestone title, computed from epic's issues.
         */
        public ChildrenArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Filter epics by milestone title, computed from epic's issues.
         */
        public ChildrenArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter epics by IID for autocomplete.
         */
        public ChildrenArgs iidStartsWith() {
            return $_arg("iidStartsWith");
        }

        /**
         * Filter epics by IID for autocomplete.
         */
        public ChildrenArgs iidStartsWith(Consumer<CgArgBuilder> options) {
            return $_arg("iidStartsWith", options);
        }

        /**
         * Include child epics from ancestor groups.
         */
        public ChildrenArgs includeAncestorGroups() {
            return $_arg("includeAncestorGroups");
        }

        /**
         * Include child epics from ancestor groups.
         */
        public ChildrenArgs includeAncestorGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestorGroups", options);
        }

        /**
         * Include epics from descendant groups.
         */
        public ChildrenArgs includeDescendantGroups() {
            return $_arg("includeDescendantGroups");
        }

        /**
         * Include epics from descendant groups.
         */
        public ChildrenArgs includeDescendantGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendantGroups", options);
        }

        /**
         * Filter epics by given confidentiality.
         */
        public ChildrenArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter epics by given confidentiality.
         */
        public ChildrenArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public ChildrenArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public ChildrenArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Epics the current user is subscribed to.
         */
        public ChildrenArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Epics the current user is subscribed to.
         */
        public ChildrenArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public ChildrenArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public ChildrenArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public ChildrenArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * Epics created after the date.
         */
        public ChildrenArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Epics created after the date.
         */
        public ChildrenArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Epics created before the date.
         */
        public ChildrenArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Epics created before the date.
         */
        public ChildrenArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Epics updated after the date.
         */
        public ChildrenArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Epics updated after the date.
         */
        public ChildrenArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Epics updated before the date.
         */
        public ChildrenArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Epics updated before the date.
         */
        public ChildrenArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Negated epic arguments.
         */
        public ChildrenArgs not() {
            return $_arg("not");
        }

        /**
         * Negated epic arguments.
         */
        public ChildrenArgs not(Consumer<NegatedEpicFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedEpicFilterInputCgBuilder(), selection);
        }

        /**
         * Negated epic arguments.
         */
        public ChildrenArgs not(Consumer<NegatedEpicFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedEpicFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public ChildrenArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public ChildrenArgs or(Consumer<UnionedEpicFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedEpicFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public ChildrenArgs or(Consumer<UnionedEpicFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedEpicFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter epics with a top-level hierarchy.
         */
        public ChildrenArgs topLevelHierarchyOnly() {
            return $_arg("topLevelHierarchyOnly");
        }

        /**
         * Filter epics with a top-level hierarchy.
         */
        public ChildrenArgs topLevelHierarchyOnly(Consumer<CgArgBuilder> options) {
            return $_arg("topLevelHierarchyOnly", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ChildrenArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ChildrenArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ChildrenArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ChildrenArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ChildrenArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ChildrenArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ChildrenArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ChildrenArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>commenters</code>. The required ones are always parameters of the method.
     */
    public static class CommentersArgs extends CgFieldBuilder<CommentersArgs> {

        public CommentersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>currentUserTodos</code>. The required ones are always parameters of the method.
     */
    public static class CurrentUserTodosArgs extends CgFieldBuilder<CurrentUserTodosArgs> {

        public CurrentUserTodosArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("state");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CurrentUserTodosArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CurrentUserTodosArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CurrentUserTodosArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CurrentUserTodosArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CurrentUserTodosArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CurrentUserTodosArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CurrentUserTodosArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CurrentUserTodosArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * State of the to-do items.
         */
        public CurrentUserTodosArgs state() {
            return $_arg("state");
        }

        /**
         * State of the to-do items.
         */
        public CurrentUserTodosArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }
    }

    /**
     * Arguments of <code>discussions</code>. The required ones are always parameters of the method.
     */
    public static class DiscussionsArgs extends CgFieldBuilder<DiscussionsArgs> {

        public DiscussionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DiscussionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DiscussionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DiscussionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DiscussionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>events</code>. The required ones are always parameters of the method.
     */
    public static class EventsArgs extends CgFieldBuilder<EventsArgs> {

        public EventsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>issues</code>. The required ones are always parameters of the method.
     */
    public static class IssuesArgs extends CgFieldBuilder<IssuesArgs> {

        public IssuesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>labels</code>. The required ones are always parameters of the method.
     */
    public static class LabelsArgs extends CgFieldBuilder<LabelsArgs> {

        public LabelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>linkedWorkItems</code>. The required ones are always parameters of the method.
     */
    public static class LinkedWorkItemsArgs extends CgFieldBuilder<LinkedWorkItemsArgs> {

        public LinkedWorkItemsArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by link type. Supported values: RELATED, BLOCKED_BY, and BLOCKS. Returns all types if omitted.
         */
        public LinkedWorkItemsArgs filter() {
            return $_arg("filter");
        }

        /**
         * Filter by link type. Supported values: RELATED, BLOCKED_BY, and BLOCKS. Returns all types if omitted.
         */
        public LinkedWorkItemsArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinkedWorkItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinkedWorkItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinkedWorkItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinkedWorkItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinkedWorkItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinkedWorkItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinkedWorkItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinkedWorkItemsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>notes</code>. The required ones are always parameters of the method.
     */
    public static class NotesArgs extends CgFieldBuilder<NotesArgs> {

        public NotesArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public NotesArgs filter() {
            return $_arg("filter");
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public NotesArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>participants</code>. The required ones are always parameters of the method.
     */
    public static class ParticipantsArgs extends CgFieldBuilder<ParticipantsArgs> {

        public ParticipantsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParticipantsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParticipantsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParticipantsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParticipantsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParticipantsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParticipantsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParticipantsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParticipantsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>reference</code>. The required ones are always parameters of the method.
     */
    public static class ReferenceArgs extends CgFieldBuilder<ReferenceArgs> {

        public ReferenceArgs $_addAllArgs() {
            $_arg("full");
            return this;
        }

        /**
         * Indicates if the reference should be returned in full.
         */
        public ReferenceArgs full() {
            return $_arg("full");
        }

        /**
         * Indicates if the reference should be returned in full.
         */
        public ReferenceArgs full(Consumer<CgArgBuilder> options) {
            return $_arg("full", options);
        }
    }
}
