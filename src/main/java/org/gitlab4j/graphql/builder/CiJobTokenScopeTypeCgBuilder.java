package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiJobTokenScopeTypeCgBuilder extends CgTypeBuilder<CiJobTokenScopeTypeCgBuilder> {

    public CiJobTokenScopeTypeCgBuilder() {
        super("CiJobTokenScopeType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobTokenScopeTypeCgBuilder $_addAllFields() {
        $_field("groupAllowlistAutopopulatedIds");
        $_field("groupsAllowlistCount");
        $_field("inboundAllowlistAutopopulatedIds");
        $_field("inboundAllowlistCount");
        return this;
    }

    /**
     * List of IDs of groups which have been created by the  autopopulation process.
     */
    public CiJobTokenScopeTypeCgBuilder groupAllowlistAutopopulatedIds() {
        return $_field("groupAllowlistAutopopulatedIds");
    }

    /**
     * List of IDs of groups which have been created by the  autopopulation process.
     */
    public CiJobTokenScopeTypeCgBuilder groupAllowlistAutopopulatedIds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupAllowlistAutopopulatedIds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allowlist of groups that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeTypeCgBuilder groupsAllowlist(Consumer<CiJobTokenAccessibleGroupConnectionCgBuilder> selection) {
        return $_field("groupsAllowlist", new CiJobTokenAccessibleGroupConnectionCgBuilder(), selection);
    }

    /**
     * Allowlist of groups that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeTypeCgBuilder groupsAllowlist(CiJobTokenAccessibleGroupConnectionCgBuilder selection) {
        return $_field("groupsAllowlist", selection);
    }

    /**
     * Allowlist of groups that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeTypeCgBuilder groupsAllowlist(Consumer<CiJobTokenAccessibleGroupConnectionCgBuilder> selection, Consumer<GroupsAllowlistArgs> options) {
        return $_field("groupsAllowlist", new CiJobTokenAccessibleGroupConnectionCgBuilder(), selection, new GroupsAllowlistArgs(), options);
    }

    /**
     * Allowlist of groups that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeTypeCgBuilder groupsAllowlist(CiJobTokenAccessibleGroupConnectionCgBuilder selection, Consumer<GroupsAllowlistArgs> options) {
        return $_field("groupsAllowlist", selection, new GroupsAllowlistArgs(), options);
    }

    /**
     * Count of groups that can access the current project by authenticating with a CI/CD job token. The count does not include subgroups.
     */
    public CiJobTokenScopeTypeCgBuilder groupsAllowlistCount() {
        return $_field("groupsAllowlistCount");
    }

    /**
     * Count of groups that can access the current project by authenticating with a CI/CD job token. The count does not include subgroups.
     */
    public CiJobTokenScopeTypeCgBuilder groupsAllowlistCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupsAllowlistCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allowlist of projects that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeTypeCgBuilder inboundAllowlist(Consumer<CiJobTokenAccessibleProjectConnectionCgBuilder> selection) {
        return $_field("inboundAllowlist", new CiJobTokenAccessibleProjectConnectionCgBuilder(), selection);
    }

    /**
     * Allowlist of projects that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeTypeCgBuilder inboundAllowlist(CiJobTokenAccessibleProjectConnectionCgBuilder selection) {
        return $_field("inboundAllowlist", selection);
    }

    /**
     * Allowlist of projects that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeTypeCgBuilder inboundAllowlist(Consumer<CiJobTokenAccessibleProjectConnectionCgBuilder> selection, Consumer<InboundAllowlistArgs> options) {
        return $_field("inboundAllowlist", new CiJobTokenAccessibleProjectConnectionCgBuilder(), selection, new InboundAllowlistArgs(), options);
    }

    /**
     * Allowlist of projects that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeTypeCgBuilder inboundAllowlist(CiJobTokenAccessibleProjectConnectionCgBuilder selection, Consumer<InboundAllowlistArgs> options) {
        return $_field("inboundAllowlist", selection, new InboundAllowlistArgs(), options);
    }

    /**
     * List of IDs of projects which have been created by the  autopopulation process.
     */
    public CiJobTokenScopeTypeCgBuilder inboundAllowlistAutopopulatedIds() {
        return $_field("inboundAllowlistAutopopulatedIds");
    }

    /**
     * List of IDs of projects which have been created by the  autopopulation process.
     */
    public CiJobTokenScopeTypeCgBuilder inboundAllowlistAutopopulatedIds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inboundAllowlistAutopopulatedIds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of projects that can access the current project by authenticating with a CI/CD job token. The count does not include nested projects.
     */
    public CiJobTokenScopeTypeCgBuilder inboundAllowlistCount() {
        return $_field("inboundAllowlistCount");
    }

    /**
     * Count of projects that can access the current project by authenticating with a CI/CD job token. The count does not include nested projects.
     */
    public CiJobTokenScopeTypeCgBuilder inboundAllowlistCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inboundAllowlistCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allow list of projects that are accessible using the current project's CI Job tokens. Deprecated in GitLab 18.0: Outbound job token scope is being removed. Only inbound allowlist is supported.
     *
     * @deprecated Outbound job token scope is being removed. Only inbound allowlist is supported. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public CiJobTokenScopeTypeCgBuilder outboundAllowlist(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("outboundAllowlist", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Allow list of projects that are accessible using the current project's CI Job tokens. Deprecated in GitLab 18.0: Outbound job token scope is being removed. Only inbound allowlist is supported.
     *
     * @deprecated Outbound job token scope is being removed. Only inbound allowlist is supported. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public CiJobTokenScopeTypeCgBuilder outboundAllowlist(ProjectConnectionCgBuilder selection) {
        return $_field("outboundAllowlist", selection);
    }

    /**
     * Allow list of projects that are accessible using the current project's CI Job tokens. Deprecated in GitLab 18.0: Outbound job token scope is being removed. Only inbound allowlist is supported.
     *
     * @deprecated Outbound job token scope is being removed. Only inbound allowlist is supported. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public CiJobTokenScopeTypeCgBuilder outboundAllowlist(Consumer<ProjectConnectionCgBuilder> selection, Consumer<OutboundAllowlistArgs> options) {
        return $_field("outboundAllowlist", new ProjectConnectionCgBuilder(), selection, new OutboundAllowlistArgs(), options);
    }

    /**
     * Allow list of projects that are accessible using the current project's CI Job tokens. Deprecated in GitLab 18.0: Outbound job token scope is being removed. Only inbound allowlist is supported.
     *
     * @deprecated Outbound job token scope is being removed. Only inbound allowlist is supported. Deprecated in GitLab 18.0.
     */
    @Deprecated
    public CiJobTokenScopeTypeCgBuilder outboundAllowlist(ProjectConnectionCgBuilder selection, Consumer<OutboundAllowlistArgs> options) {
        return $_field("outboundAllowlist", selection, new OutboundAllowlistArgs(), options);
    }

    /**
     * Allow list of projects that can be accessed by CI Job tokens created by the project. Deprecated in GitLab 15.9: The `projects` attribute is being deprecated. Use `outbound_allowlist`.
     *
     * @deprecated The `projects` attribute is being deprecated. Use `outbound_allowlist`. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public CiJobTokenScopeTypeCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Allow list of projects that can be accessed by CI Job tokens created by the project. Deprecated in GitLab 15.9: The `projects` attribute is being deprecated. Use `outbound_allowlist`.
     *
     * @deprecated The `projects` attribute is being deprecated. Use `outbound_allowlist`. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public CiJobTokenScopeTypeCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Allow list of projects that can be accessed by CI Job tokens created by the project. Deprecated in GitLab 15.9: The `projects` attribute is being deprecated. Use `outbound_allowlist`.
     *
     * @deprecated The `projects` attribute is being deprecated. Use `outbound_allowlist`. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public CiJobTokenScopeTypeCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Allow list of projects that can be accessed by CI Job tokens created by the project. Deprecated in GitLab 15.9: The `projects` attribute is being deprecated. Use `outbound_allowlist`.
     *
     * @deprecated The `projects` attribute is being deprecated. Use `outbound_allowlist`. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public CiJobTokenScopeTypeCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Arguments of <code>groupsAllowlist</code>. The required ones are always parameters of the method.
     */
    public static class GroupsAllowlistArgs extends CgFieldBuilder<GroupsAllowlistArgs> {

        public GroupsAllowlistArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsAllowlistArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsAllowlistArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsAllowlistArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsAllowlistArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsAllowlistArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsAllowlistArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsAllowlistArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsAllowlistArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>inboundAllowlist</code>. The required ones are always parameters of the method.
     */
    public static class InboundAllowlistArgs extends CgFieldBuilder<InboundAllowlistArgs> {

        public InboundAllowlistArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InboundAllowlistArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InboundAllowlistArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InboundAllowlistArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InboundAllowlistArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InboundAllowlistArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InboundAllowlistArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InboundAllowlistArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InboundAllowlistArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>outboundAllowlist</code>. The required ones are always parameters of the method.
     */
    public static class OutboundAllowlistArgs extends CgFieldBuilder<OutboundAllowlistArgs> {

        public OutboundAllowlistArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OutboundAllowlistArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OutboundAllowlistArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OutboundAllowlistArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OutboundAllowlistArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OutboundAllowlistArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OutboundAllowlistArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OutboundAllowlistArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OutboundAllowlistArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
