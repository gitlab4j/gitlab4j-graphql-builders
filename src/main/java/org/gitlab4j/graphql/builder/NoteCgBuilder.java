package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NoteCgBuilder extends CgTypeBuilder<NoteCgBuilder> {

    public NoteCgBuilder() {
        super("Note");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NoteCgBuilder $_addAllFields() {
        $_field("authorIsContributor");
        $_field("body");
        $_field("bodyFirstLineHtml");
        $_field("bodyHtml");
        $_field("createdAt");
        $_field("externalAuthor");
        $_field("id");
        $_field("imported");
        $_field("internal");
        $_field("lastEditedAt");
        $_field("maxAccessLevelOfAuthor");
        $_field("noteableId");
        $_field("noteableType");
        $_field("resolvable");
        $_field("resolved");
        $_field("resolvedAt");
        $_field("system");
        $_field("systemNoteIconName");
        $_field("updatedAt");
        $_field("url");
        return this;
    }

    /**
     * Agent attribution for a note posted by a GitLab Duo Agent Platform session. Available to anyone who can read the note; `userPermissions.readDuoWorkflow` tells whether the session itself can be opened. Returns null when no session posted the note or when the `agent_presence_consolidation` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public NoteCgBuilder agentPresence(Consumer<DuoWorkflowAgentPresenceCgBuilder> selection) {
        return $_field("agentPresence", new DuoWorkflowAgentPresenceCgBuilder(), selection);
    }

    /**
     * Agent attribution for a note posted by a GitLab Duo Agent Platform session. Available to anyone who can read the note; `userPermissions.readDuoWorkflow` tells whether the session itself can be opened. Returns null when no session posted the note or when the `agent_presence_consolidation` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public NoteCgBuilder agentPresence(DuoWorkflowAgentPresenceCgBuilder selection) {
        return $_field("agentPresence", selection);
    }

    /**
     * Agent attribution for a note posted by a GitLab Duo Agent Platform session. Available to anyone who can read the note; `userPermissions.readDuoWorkflow` tells whether the session itself can be opened. Returns null when no session posted the note or when the `agent_presence_consolidation` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public NoteCgBuilder agentPresence(Consumer<DuoWorkflowAgentPresenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPresence", new DuoWorkflowAgentPresenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent attribution for a note posted by a GitLab Duo Agent Platform session. Available to anyone who can read the note; `userPermissions.readDuoWorkflow` tells whether the session itself can be opened. Returns null when no session posted the note or when the `agent_presence_consolidation` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public NoteCgBuilder agentPresence(DuoWorkflowAgentPresenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPresence", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who wrote the note.
     */
    public NoteCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who wrote the note.
     */
    public NoteCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User who wrote the note.
     */
    public NoteCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who wrote the note.
     */
    public NoteCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the note author is a contributor.
     */
    public NoteCgBuilder authorIsContributor() {
        return $_field("authorIsContributor");
    }

    /**
     * Indicates whether the note author is a contributor.
     */
    public NoteCgBuilder authorIsContributor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorIsContributor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of emoji reactions associated with the note.
     */
    public NoteCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection);
    }

    /**
     * List of emoji reactions associated with the note.
     */
    public NoteCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection) {
        return $_field("awardEmoji", selection);
    }

    /**
     * List of emoji reactions associated with the note.
     */
    public NoteCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection, new AwardEmojiArgs(), options);
    }

    /**
     * List of emoji reactions associated with the note.
     */
    public NoteCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", selection, new AwardEmojiArgs(), options);
    }

    /**
     * Content of the note.
     */
    public NoteCgBuilder body() {
        return $_field("body");
    }

    /**
     * Content of the note.
     */
    public NoteCgBuilder body(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("body", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First line of the note content.
     */
    public NoteCgBuilder bodyFirstLineHtml() {
        return $_field("bodyFirstLineHtml");
    }

    /**
     * First line of the note content.
     */
    public NoteCgBuilder bodyFirstLineHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bodyFirstLineHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of the content of the note.
     */
    public NoteCgBuilder bodyHtml() {
        return $_field("bodyHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of the content of the note.
     */
    public NoteCgBuilder bodyHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bodyHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the note creation.
     */
    public NoteCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the note creation.
     */
    public NoteCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Discussion the note is a part of.
     */
    public NoteCgBuilder discussion(Consumer<DiscussionCgBuilder> selection) {
        return $_field("discussion", new DiscussionCgBuilder(), selection);
    }

    /**
     * Discussion the note is a part of.
     */
    public NoteCgBuilder discussion(DiscussionCgBuilder selection) {
        return $_field("discussion", selection);
    }

    /**
     * Discussion the note is a part of.
     */
    public NoteCgBuilder discussion(Consumer<DiscussionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discussion", new DiscussionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Discussion the note is a part of.
     */
    public NoteCgBuilder discussion(DiscussionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discussion", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform session that created the note.
     */
    public NoteCgBuilder duoCreatedSession(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("duoCreatedSession", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * GitLab Duo Agent Platform session that created the note.
     */
    public NoteCgBuilder duoCreatedSession(DuoWorkflowCgBuilder selection) {
        return $_field("duoCreatedSession", selection);
    }

    /**
     * GitLab Duo Agent Platform session that created the note.
     */
    public NoteCgBuilder duoCreatedSession(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoCreatedSession", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform session that created the note.
     */
    public NoteCgBuilder duoCreatedSession(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoCreatedSession", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Agent Platform session triggered by the note. Returns nil for system notes or when no triggered session exists.
     */
    public NoteCgBuilder duoTriggeredSession(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("duoTriggeredSession", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * Duo Agent Platform session triggered by the note. Returns nil for system notes or when no triggered session exists.
     */
    public NoteCgBuilder duoTriggeredSession(DuoWorkflowCgBuilder selection) {
        return $_field("duoTriggeredSession", selection);
    }

    /**
     * Duo Agent Platform session triggered by the note. Returns nil for system notes or when no triggered session exists.
     */
    public NoteCgBuilder duoTriggeredSession(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoTriggeredSession", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Agent Platform session triggered by the note. Returns nil for system notes or when no triggered session exists.
     */
    public NoteCgBuilder duoTriggeredSession(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoTriggeredSession", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the note.
     */
    public NoteCgBuilder duoWorkflowLinks(Consumer<DuoWorkflowNoteLinkConnectionCgBuilder> selection) {
        return $_field("duoWorkflowLinks", new DuoWorkflowNoteLinkConnectionCgBuilder(), selection);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the note.
     */
    public NoteCgBuilder duoWorkflowLinks(DuoWorkflowNoteLinkConnectionCgBuilder selection) {
        return $_field("duoWorkflowLinks", selection);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the note.
     */
    public NoteCgBuilder duoWorkflowLinks(Consumer<DuoWorkflowNoteLinkConnectionCgBuilder> selection, Consumer<DuoWorkflowLinksArgs> options) {
        return $_field("duoWorkflowLinks", new DuoWorkflowNoteLinkConnectionCgBuilder(), selection, new DuoWorkflowLinksArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the note.
     */
    public NoteCgBuilder duoWorkflowLinks(DuoWorkflowNoteLinkConnectionCgBuilder selection, Consumer<DuoWorkflowLinksArgs> options) {
        return $_field("duoWorkflowLinks", selection, new DuoWorkflowLinksArgs(), options);
    }

    /**
     * Email address of non-GitLab user adding the note. For guests, the email address is obfuscated.
     */
    public NoteCgBuilder externalAuthor() {
        return $_field("externalAuthor");
    }

    /**
     * Email address of non-GitLab user adding the note. For guests, the email address is obfuscated.
     */
    public NoteCgBuilder externalAuthor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalAuthor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the note.
     */
    public NoteCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the note.
     */
    public NoteCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the note was imported.
     */
    public NoteCgBuilder imported() {
        return $_field("imported");
    }

    /**
     * Indicates whether the note was imported.
     */
    public NoteCgBuilder imported(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imported", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the note is internal.
     */
    public NoteCgBuilder internal() {
        return $_field("internal");
    }

    /**
     * Indicates if the note is internal.
     */
    public NoteCgBuilder internal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("internal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when note was last edited.
     */
    public NoteCgBuilder lastEditedAt() {
        return $_field("lastEditedAt");
    }

    /**
     * Timestamp when note was last edited.
     */
    public NoteCgBuilder lastEditedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last edited the note.
     */
    public NoteCgBuilder lastEditedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("lastEditedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who last edited the note.
     */
    public NoteCgBuilder lastEditedBy(UserCoreCgBuilder selection) {
        return $_field("lastEditedBy", selection);
    }

    /**
     * User who last edited the note.
     */
    public NoteCgBuilder lastEditedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last edited the note.
     */
    public NoteCgBuilder lastEditedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Max access level of the note author in the project.
     */
    public NoteCgBuilder maxAccessLevelOfAuthor() {
        return $_field("maxAccessLevelOfAuthor");
    }

    /**
     * Max access level of the note author in the project.
     */
    public NoteCgBuilder maxAccessLevelOfAuthor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxAccessLevelOfAuthor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Noteable ID which the note belongs to.
     */
    public NoteCgBuilder noteableId() {
        return $_field("noteableId");
    }

    /**
     * Noteable ID which the note belongs to.
     */
    public NoteCgBuilder noteableId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noteableId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Noteable type which the note belongs to.
     */
    public NoteCgBuilder noteableType() {
        return $_field("noteableType");
    }

    /**
     * Noteable type which the note belongs to.
     */
    public NoteCgBuilder noteableType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noteableType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the note on a diff.
     */
    public NoteCgBuilder position(Consumer<DiffPositionCgBuilder> selection) {
        return $_field("position", new DiffPositionCgBuilder(), selection);
    }

    /**
     * Position of the note on a diff.
     */
    public NoteCgBuilder position(DiffPositionCgBuilder selection) {
        return $_field("position", selection);
    }

    /**
     * Position of the note on a diff.
     */
    public NoteCgBuilder position(Consumer<DiffPositionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new DiffPositionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the note on a diff.
     */
    public NoteCgBuilder position(DiffPositionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project associated with the note.
     */
    public NoteCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project associated with the note.
     */
    public NoteCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project associated with the note.
     */
    public NoteCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project associated with the note.
     */
    public NoteCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object can be resolved.
     */
    public NoteCgBuilder resolvable() {
        return $_field("resolvable");
    }

    /**
     * Indicates if the object can be resolved.
     */
    public NoteCgBuilder resolvable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object is resolved.
     */
    public NoteCgBuilder resolved() {
        return $_field("resolved");
    }

    /**
     * Indicates if the object is resolved.
     */
    public NoteCgBuilder resolved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public NoteCgBuilder resolvedAt() {
        return $_field("resolvedAt");
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public NoteCgBuilder resolvedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public NoteCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who resolved the object.
     */
    public NoteCgBuilder resolvedBy(UserCoreCgBuilder selection) {
        return $_field("resolvedBy", selection);
    }

    /**
     * User who resolved the object.
     */
    public NoteCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public NoteCgBuilder resolvedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suggested changes contained in the note.
     */
    public NoteCgBuilder suggestions(Consumer<SuggestionConnectionCgBuilder> selection) {
        return $_field("suggestions", new SuggestionConnectionCgBuilder(), selection);
    }

    /**
     * Suggested changes contained in the note.
     */
    public NoteCgBuilder suggestions(SuggestionConnectionCgBuilder selection) {
        return $_field("suggestions", selection);
    }

    /**
     * Suggested changes contained in the note.
     */
    public NoteCgBuilder suggestions(Consumer<SuggestionConnectionCgBuilder> selection, Consumer<SuggestionsArgs> options) {
        return $_field("suggestions", new SuggestionConnectionCgBuilder(), selection, new SuggestionsArgs(), options);
    }

    /**
     * Suggested changes contained in the note.
     */
    public NoteCgBuilder suggestions(SuggestionConnectionCgBuilder selection, Consumer<SuggestionsArgs> options) {
        return $_field("suggestions", selection, new SuggestionsArgs(), options);
    }

    /**
     * Indicates whether the note was created by the system or by a user.
     */
    public NoteCgBuilder system() {
        return $_field("system");
    }

    /**
     * Indicates whether the note was created by the system or by a user.
     */
    public NoteCgBuilder system(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("system", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the icon corresponding to a system note.
     */
    public NoteCgBuilder systemNoteIconName() {
        return $_field("systemNoteIconName");
    }

    /**
     * Name of the icon corresponding to a system note.
     */
    public NoteCgBuilder systemNoteIconName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("systemNoteIconName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata for the given note if it is a system note.
     */
    public NoteCgBuilder systemNoteMetadata(Consumer<SystemNoteMetadataCgBuilder> selection) {
        return $_field("systemNoteMetadata", new SystemNoteMetadataCgBuilder(), selection);
    }

    /**
     * Metadata for the given note if it is a system note.
     */
    public NoteCgBuilder systemNoteMetadata(SystemNoteMetadataCgBuilder selection) {
        return $_field("systemNoteMetadata", selection);
    }

    /**
     * Metadata for the given note if it is a system note.
     */
    public NoteCgBuilder systemNoteMetadata(Consumer<SystemNoteMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("systemNoteMetadata", new SystemNoteMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata for the given note if it is a system note.
     */
    public NoteCgBuilder systemNoteMetadata(SystemNoteMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("systemNoteMetadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the note's last activity.
     */
    public NoteCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of the note's last activity.
     */
    public NoteCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to view the note in the Web UI.
     */
    public NoteCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL to view the note in the Web UI.
     */
    public NoteCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public NoteCgBuilder userPermissions(Consumer<NotePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new NotePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public NoteCgBuilder userPermissions(NotePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public NoteCgBuilder userPermissions(Consumer<NotePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new NotePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public NoteCgBuilder userPermissions(NotePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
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
     * Arguments of <code>duoWorkflowLinks</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowLinksArgs extends CgFieldBuilder<DuoWorkflowLinksArgs> {

        public DuoWorkflowLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public DuoWorkflowLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public DuoWorkflowLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>suggestions</code>. The required ones are always parameters of the method.
     */
    public static class SuggestionsArgs extends CgFieldBuilder<SuggestionsArgs> {

        public SuggestionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SuggestionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SuggestionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SuggestionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SuggestionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SuggestionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SuggestionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SuggestionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SuggestionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
