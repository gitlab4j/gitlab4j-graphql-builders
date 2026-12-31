package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a requirement
 */
public class RequirementCgBuilder extends CgTypeBuilder<RequirementCgBuilder> {

    public RequirementCgBuilder() {
        super("Requirement");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RequirementCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("id");
        $_field("lastTestReportManuallyCreated");
        $_field("lastTestReportState");
        $_field("state");
        $_field("title");
        $_field("titleHtml");
        $_field("updatedAt");
        $_field("workItemIid");
        return this;
    }

    /**
     * Author of the requirement.
     */
    public RequirementCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the requirement.
     */
    public RequirementCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the requirement.
     */
    public RequirementCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the requirement.
     */
    public RequirementCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the requirement was created.
     */
    public RequirementCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the requirement was created.
     */
    public RequirementCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the requirement.
     */
    public RequirementCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the requirement.
     */
    public RequirementCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`.
     */
    public RequirementCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`.
     */
    public RequirementCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the requirement.
     */
    public RequirementCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the requirement.
     */
    public RequirementCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the requirement. Deprecated in GitLab 15.8: Use work_item_iid instead.
     *
     * @deprecated Use work_item_iid instead. Deprecated in GitLab 15.8.
     */
    @Deprecated
    public RequirementCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the requirement. Deprecated in GitLab 15.8: Use work_item_iid instead.
     *
     * @deprecated Use work_item_iid instead. Deprecated in GitLab 15.8.
     */
    @Deprecated
    public RequirementCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if latest test report was created by user.
     */
    public RequirementCgBuilder lastTestReportManuallyCreated() {
        return $_field("lastTestReportManuallyCreated");
    }

    /**
     * Indicates if latest test report was created by user.
     */
    public RequirementCgBuilder lastTestReportManuallyCreated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastTestReportManuallyCreated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest requirement test report state.
     */
    public RequirementCgBuilder lastTestReportState() {
        return $_field("lastTestReportState");
    }

    /**
     * Latest requirement test report state.
     */
    public RequirementCgBuilder lastTestReportState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastTestReportState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project to which the requirement belongs.
     */
    public RequirementCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project to which the requirement belongs.
     */
    public RequirementCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project to which the requirement belongs.
     */
    public RequirementCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project to which the requirement belongs.
     */
    public RequirementCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the requirement.
     */
    public RequirementCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the requirement.
     */
    public RequirementCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test reports of the requirement.
     */
    public RequirementCgBuilder testReports(Consumer<TestReportConnectionCgBuilder> selection) {
        return $_field("testReports", new TestReportConnectionCgBuilder(), selection);
    }

    /**
     * Test reports of the requirement.
     */
    public RequirementCgBuilder testReports(TestReportConnectionCgBuilder selection) {
        return $_field("testReports", selection);
    }

    /**
     * Test reports of the requirement.
     */
    public RequirementCgBuilder testReports(Consumer<TestReportConnectionCgBuilder> selection, Consumer<TestReportsArgs> options) {
        return $_field("testReports", new TestReportConnectionCgBuilder(), selection, new TestReportsArgs(), options);
    }

    /**
     * Test reports of the requirement.
     */
    public RequirementCgBuilder testReports(TestReportConnectionCgBuilder selection, Consumer<TestReportsArgs> options) {
        return $_field("testReports", selection, new TestReportsArgs(), options);
    }

    /**
     * Title of the requirement.
     */
    public RequirementCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the requirement.
     */
    public RequirementCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `title`.
     */
    public RequirementCgBuilder titleHtml() {
        return $_field("titleHtml");
    }

    /**
     * HTML rendering of `title`.
     */
    public RequirementCgBuilder titleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the requirement was last updated.
     */
    public RequirementCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the requirement was last updated.
     */
    public RequirementCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public RequirementCgBuilder userPermissions(Consumer<RequirementPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new RequirementPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public RequirementCgBuilder userPermissions(RequirementPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public RequirementCgBuilder userPermissions(Consumer<RequirementPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new RequirementPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public RequirementCgBuilder userPermissions(RequirementPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item IID of the requirement, will replace current IID as identifier soon.
     */
    public RequirementCgBuilder workItemIid() {
        return $_field("workItemIid");
    }

    /**
     * Work item IID of the requirement, will replace current IID as identifier soon.
     */
    public RequirementCgBuilder workItemIid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemIid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>testReports</code>. The required ones are always parameters of the method.
     */
    public static class TestReportsArgs extends CgFieldBuilder<TestReportsArgs> {

        public TestReportsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List test reports by sort order.
         */
        public TestReportsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List test reports by sort order.
         */
        public TestReportsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestReportsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TestReportsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestReportsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TestReportsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestReportsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TestReportsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestReportsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TestReportsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
