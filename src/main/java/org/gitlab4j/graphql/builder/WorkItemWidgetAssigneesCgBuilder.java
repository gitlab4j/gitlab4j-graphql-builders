package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an assignees widget
 */
public class WorkItemWidgetAssigneesCgBuilder extends CgTypeBuilder<WorkItemWidgetAssigneesCgBuilder> {

    public WorkItemWidgetAssigneesCgBuilder() {
        super("WorkItemWidgetAssignees");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetAssigneesCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Indicates whether multiple assignees are allowed. Deprecated in GitLab 16.7: Field moved to workItemType widget definition interface.
     *
     * @deprecated Field moved to workItemType widget definition interface. Use `workitemWidgetDefinitionAssignees.allowsMultipleAssignees` instead. Deprecated in GitLab 16.7.
     */
    @Deprecated
    public WorkItemWidgetAssigneesCgBuilder allowsMultipleAssignees() {
        return $_field("allowsMultipleAssignees");
    }

    /**
     * Indicates whether multiple assignees are allowed. Deprecated in GitLab 16.7: Field moved to workItemType widget definition interface.
     *
     * @deprecated Field moved to workItemType widget definition interface. Use `workitemWidgetDefinitionAssignees.allowsMultipleAssignees` instead. Deprecated in GitLab 16.7.
     */
    @Deprecated
    public WorkItemWidgetAssigneesCgBuilder allowsMultipleAssignees(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowsMultipleAssignees", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Assignees of the work item.
     */
    public WorkItemWidgetAssigneesCgBuilder assignees(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("assignees", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Assignees of the work item.
     */
    public WorkItemWidgetAssigneesCgBuilder assignees(UserCoreConnectionCgBuilder selection) {
        return $_field("assignees", selection);
    }

    /**
     * Assignees of the work item.
     */
    public WorkItemWidgetAssigneesCgBuilder assignees(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", new UserCoreConnectionCgBuilder(), selection, new AssigneesArgs(), options);
    }

    /**
     * Assignees of the work item.
     */
    public WorkItemWidgetAssigneesCgBuilder assignees(UserCoreConnectionCgBuilder selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", selection, new AssigneesArgs(), options);
    }

    /**
     * Indicates whether the current user can invite members to the work item's project. Deprecated in GitLab 16.7: Field moved to workItemType widget definition interface.
     *
     * @deprecated Field moved to workItemType widget definition interface. Use `workitemWidgetDefinitionAssignees.canInviteMembers` instead. Deprecated in GitLab 16.7.
     */
    @Deprecated
    public WorkItemWidgetAssigneesCgBuilder canInviteMembers() {
        return $_field("canInviteMembers");
    }

    /**
     * Indicates whether the current user can invite members to the work item's project. Deprecated in GitLab 16.7: Field moved to workItemType widget definition interface.
     *
     * @deprecated Field moved to workItemType widget definition interface. Use `workitemWidgetDefinitionAssignees.canInviteMembers` instead. Deprecated in GitLab 16.7.
     */
    @Deprecated
    public WorkItemWidgetAssigneesCgBuilder canInviteMembers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canInviteMembers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetAssigneesCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetAssigneesCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>assignees</code>. The required ones are always parameters of the method.
     */
    public static class AssigneesArgs extends CgFieldBuilder<AssigneesArgs> {

        public AssigneesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssigneesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssigneesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssigneesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssigneesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssigneesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssigneesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssigneesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssigneesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
