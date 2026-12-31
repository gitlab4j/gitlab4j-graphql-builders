package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiJobTokenScopeAllowlistCgBuilder extends CgTypeBuilder<CiJobTokenScopeAllowlistCgBuilder> {

    public CiJobTokenScopeAllowlistCgBuilder() {
        super("CiJobTokenScopeAllowlist");
    }

    /**
     * Allowlist of groups that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeAllowlistCgBuilder groupsAllowlist(Consumer<CiJobTokenScopeAllowlistEntryConnectionCgBuilder> selection) {
        return $_field("groupsAllowlist", new CiJobTokenScopeAllowlistEntryConnectionCgBuilder(), selection);
    }

    /**
     * Allowlist of groups that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeAllowlistCgBuilder groupsAllowlist(CiJobTokenScopeAllowlistEntryConnectionCgBuilder selection) {
        return $_field("groupsAllowlist", selection);
    }

    /**
     * Allowlist of groups that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeAllowlistCgBuilder groupsAllowlist(Consumer<CiJobTokenScopeAllowlistEntryConnectionCgBuilder> selection, Consumer<GroupsAllowlistArgs> options) {
        return $_field("groupsAllowlist", new CiJobTokenScopeAllowlistEntryConnectionCgBuilder(), selection, new GroupsAllowlistArgs(), options);
    }

    /**
     * Allowlist of groups that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeAllowlistCgBuilder groupsAllowlist(CiJobTokenScopeAllowlistEntryConnectionCgBuilder selection, Consumer<GroupsAllowlistArgs> options) {
        return $_field("groupsAllowlist", selection, new GroupsAllowlistArgs(), options);
    }

    /**
     * Allowlist of projects that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeAllowlistCgBuilder projectsAllowlist(Consumer<CiJobTokenScopeAllowlistEntryConnectionCgBuilder> selection) {
        return $_field("projectsAllowlist", new CiJobTokenScopeAllowlistEntryConnectionCgBuilder(), selection);
    }

    /**
     * Allowlist of projects that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeAllowlistCgBuilder projectsAllowlist(CiJobTokenScopeAllowlistEntryConnectionCgBuilder selection) {
        return $_field("projectsAllowlist", selection);
    }

    /**
     * Allowlist of projects that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeAllowlistCgBuilder projectsAllowlist(Consumer<CiJobTokenScopeAllowlistEntryConnectionCgBuilder> selection, Consumer<ProjectsAllowlistArgs> options) {
        return $_field("projectsAllowlist", new CiJobTokenScopeAllowlistEntryConnectionCgBuilder(), selection, new ProjectsAllowlistArgs(), options);
    }

    /**
     * Allowlist of projects that can access the current project by authenticating with a CI/CD job token.
     */
    public CiJobTokenScopeAllowlistCgBuilder projectsAllowlist(CiJobTokenScopeAllowlistEntryConnectionCgBuilder selection, Consumer<ProjectsAllowlistArgs> options) {
        return $_field("projectsAllowlist", selection, new ProjectsAllowlistArgs(), options);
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
     * Arguments of <code>projectsAllowlist</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsAllowlistArgs extends CgFieldBuilder<ProjectsAllowlistArgs> {

        public ProjectsAllowlistArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsAllowlistArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsAllowlistArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsAllowlistArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsAllowlistArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsAllowlistArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsAllowlistArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsAllowlistArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsAllowlistArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
