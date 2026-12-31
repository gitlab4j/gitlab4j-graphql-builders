package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compliance violation for a project.
 */
public class ProjectComplianceViolationCgBuilder extends CgTypeBuilder<ProjectComplianceViolationCgBuilder> {

    public ProjectComplianceViolationCgBuilder() {
        super("ProjectComplianceViolation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectComplianceViolationCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("name");
        $_field("status");
        $_field("webUrl");
        return this;
    }

    /**
     * Audit event related to the violation.
     */
    public ProjectComplianceViolationCgBuilder auditEvent(Consumer<AuditEventCgBuilder> selection) {
        return $_field("auditEvent", new AuditEventCgBuilder(), selection);
    }

    /**
     * Audit event related to the violation.
     */
    public ProjectComplianceViolationCgBuilder auditEvent(AuditEventCgBuilder selection) {
        return $_field("auditEvent", selection);
    }

    /**
     * Audit event related to the violation.
     */
    public ProjectComplianceViolationCgBuilder auditEvent(Consumer<AuditEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("auditEvent", new AuditEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Audit event related to the violation.
     */
    public ProjectComplianceViolationCgBuilder auditEvent(AuditEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("auditEvent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public ProjectComplianceViolationCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public ProjectComplianceViolationCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public ProjectComplianceViolationCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public ProjectComplianceViolationCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * Compliance control of the violation.
     */
    public ProjectComplianceViolationCgBuilder complianceControl(Consumer<ComplianceRequirementsControlCgBuilder> selection) {
        return $_field("complianceControl", new ComplianceRequirementsControlCgBuilder(), selection);
    }

    /**
     * Compliance control of the violation.
     */
    public ProjectComplianceViolationCgBuilder complianceControl(ComplianceRequirementsControlCgBuilder selection) {
        return $_field("complianceControl", selection);
    }

    /**
     * Compliance control of the violation.
     */
    public ProjectComplianceViolationCgBuilder complianceControl(Consumer<ComplianceRequirementsControlCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceControl", new ComplianceRequirementsControlCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance control of the violation.
     */
    public ProjectComplianceViolationCgBuilder complianceControl(ComplianceRequirementsControlCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceControl", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the violation was detected.
     */
    public ProjectComplianceViolationCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the violation was detected.
     */
    public ProjectComplianceViolationCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public ProjectComplianceViolationCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public ProjectComplianceViolationCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public ProjectComplianceViolationCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public ProjectComplianceViolationCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * Compliance violation ID.
     */
    public ProjectComplianceViolationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Compliance violation ID.
     */
    public ProjectComplianceViolationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project issues linked to the violation.
     */
    public ProjectComplianceViolationCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection);
    }

    /**
     * Project issues linked to the violation.
     */
    public ProjectComplianceViolationCgBuilder issues(IssueConnectionCgBuilder selection) {
        return $_field("issues", selection);
    }

    /**
     * Project issues linked to the violation.
     */
    public ProjectComplianceViolationCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection, Consumer<IssuesArgs> options) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection, new IssuesArgs(), options);
    }

    /**
     * Project issues linked to the violation.
     */
    public ProjectComplianceViolationCgBuilder issues(IssueConnectionCgBuilder selection, Consumer<IssuesArgs> options) {
        return $_field("issues", selection, new IssuesArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public ProjectComplianceViolationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public ProjectComplianceViolationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public ProjectComplianceViolationCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public ProjectComplianceViolationCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public ProjectComplianceViolationCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public ProjectComplianceViolationCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * Project of the compliance violation.
     */
    public ProjectComplianceViolationCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the compliance violation.
     */
    public ProjectComplianceViolationCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the compliance violation.
     */
    public ProjectComplianceViolationCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the compliance violation.
     */
    public ProjectComplianceViolationCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance violation status of the project.
     */
    public ProjectComplianceViolationCgBuilder status() {
        return $_field("status");
    }

    /**
     * Compliance violation status of the project.
     */
    public ProjectComplianceViolationCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the object.
     */
    public ProjectComplianceViolationCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the object.
     */
    public ProjectComplianceViolationCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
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
}
