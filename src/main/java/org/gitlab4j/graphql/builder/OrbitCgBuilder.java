package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Orbit data of the instance and of the groups of the current user.
 */
public class OrbitCgBuilder extends CgTypeBuilder<OrbitCgBuilder> {

    public OrbitCgBuilder() {
        super("Orbit");
    }

    /**
     * Orbit access state of the instance on GitLab Self-Managed and GitLab Dedicated. Null on GitLab.com, where access is per top-level group, and for users who are not administrators. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder access(Consumer<OrbitAccessCgBuilder> selection) {
        return $_field("access", new OrbitAccessCgBuilder(), selection);
    }

    /**
     * Orbit access state of the instance on GitLab Self-Managed and GitLab Dedicated. Null on GitLab.com, where access is per top-level group, and for users who are not administrators. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder access(OrbitAccessCgBuilder selection) {
        return $_field("access", selection);
    }

    /**
     * Orbit access state of the instance on GitLab Self-Managed and GitLab Dedicated. Null on GitLab.com, where access is per top-level group, and for users who are not administrators. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder access(Consumer<OrbitAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("access", new OrbitAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit access state of the instance on GitLab Self-Managed and GitLab Dedicated. Null on GitLab.com, where access is per top-level group, and for users who are not administrators. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder access(OrbitAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("access", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level groups excluded from automatic Orbit indexing. Administrators only.
     */
    public OrbitCgBuilder excludedGroups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("excludedGroups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Top-level groups excluded from automatic Orbit indexing. Administrators only.
     */
    public OrbitCgBuilder excludedGroups(GroupConnectionCgBuilder selection) {
        return $_field("excludedGroups", selection);
    }

    /**
     * Top-level groups excluded from automatic Orbit indexing. Administrators only.
     */
    public OrbitCgBuilder excludedGroups(Consumer<GroupConnectionCgBuilder> selection, Consumer<ExcludedGroupsArgs> options) {
        return $_field("excludedGroups", new GroupConnectionCgBuilder(), selection, new ExcludedGroupsArgs(), options);
    }

    /**
     * Top-level groups excluded from automatic Orbit indexing. Administrators only.
     */
    public OrbitCgBuilder excludedGroups(GroupConnectionCgBuilder selection, Consumer<ExcludedGroupsArgs> options) {
        return $_field("excludedGroups", selection, new ExcludedGroupsArgs(), options);
    }

    /**
     * Groups visible to the current user. Same arguments as `Query.groups`, plus `enabled`.
     */
    public OrbitCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Groups visible to the current user. Same arguments as `Query.groups`, plus `enabled`.
     */
    public OrbitCgBuilder groups(GroupConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Groups visible to the current user. Same arguments as `Query.groups`, plus `enabled`.
     */
    public OrbitCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * Groups visible to the current user. Same arguments as `Query.groups`, plus `enabled`.
     */
    public OrbitCgBuilder groups(GroupConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * The highest group of each group tree where the current user has at least the Reporter role. With `enabled: true`, only the groups that Orbit answers for.
     */
    public OrbitCgBuilder memberGroups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("memberGroups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * The highest group of each group tree where the current user has at least the Reporter role. With `enabled: true`, only the groups that Orbit answers for.
     */
    public OrbitCgBuilder memberGroups(GroupConnectionCgBuilder selection) {
        return $_field("memberGroups", selection);
    }

    /**
     * The highest group of each group tree where the current user has at least the Reporter role. With `enabled: true`, only the groups that Orbit answers for.
     */
    public OrbitCgBuilder memberGroups(Consumer<GroupConnectionCgBuilder> selection, Consumer<MemberGroupsArgs> options) {
        return $_field("memberGroups", new GroupConnectionCgBuilder(), selection, new MemberGroupsArgs(), options);
    }

    /**
     * The highest group of each group tree where the current user has at least the Reporter role. With `enabled: true`, only the groups that Orbit answers for.
     */
    public OrbitCgBuilder memberGroups(GroupConnectionCgBuilder selection, Consumer<MemberGroupsArgs> options) {
        return $_field("memberGroups", selection, new MemberGroupsArgs(), options);
    }

    /**
     * Named queries that Orbit defines, rendered for the current user. Returns null when the user cannot use Orbit. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder queryTemplates(Consumer<OrbitQueryTemplateCgBuilder> selection) {
        return $_field("queryTemplates", new OrbitQueryTemplateCgBuilder(), selection);
    }

    /**
     * Named queries that Orbit defines, rendered for the current user. Returns null when the user cannot use Orbit. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder queryTemplates(OrbitQueryTemplateCgBuilder selection) {
        return $_field("queryTemplates", selection);
    }

    /**
     * Named queries that Orbit defines, rendered for the current user. Returns null when the user cannot use Orbit. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder queryTemplates(Consumer<OrbitQueryTemplateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queryTemplates", new OrbitQueryTemplateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Named queries that Orbit defines, rendered for the current user. Returns null when the user cannot use Orbit. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder queryTemplates(OrbitQueryTemplateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queryTemplates", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Node kinds and edge kinds that the current user can query in Orbit. Returns null when the user cannot use Orbit or Orbit returns no schema. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder schema(Consumer<OrbitSchemaCgBuilder> selection) {
        return $_field("schema", new OrbitSchemaCgBuilder(), selection);
    }

    /**
     * Node kinds and edge kinds that the current user can query in Orbit. Returns null when the user cannot use Orbit or Orbit returns no schema. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder schema(OrbitSchemaCgBuilder selection) {
        return $_field("schema", selection);
    }

    /**
     * Node kinds and edge kinds that the current user can query in Orbit. Returns null when the user cannot use Orbit or Orbit returns no schema. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder schema(Consumer<OrbitSchemaCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("schema", new OrbitSchemaCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Node kinds and edge kinds that the current user can query in Orbit. Returns null when the user cannot use Orbit or Orbit returns no schema. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder schema(OrbitSchemaCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("schema", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Health of the Orbit service. Returns null when Orbit is not available on the instance or for the user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder serviceStatus(Consumer<OrbitServiceStatusCgBuilder> selection) {
        return $_field("serviceStatus", new OrbitServiceStatusCgBuilder(), selection);
    }

    /**
     * Health of the Orbit service. Returns null when Orbit is not available on the instance or for the user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder serviceStatus(OrbitServiceStatusCgBuilder selection) {
        return $_field("serviceStatus", selection);
    }

    /**
     * Health of the Orbit service. Returns null when Orbit is not available on the instance or for the user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder serviceStatus(Consumer<OrbitServiceStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceStatus", new OrbitServiceStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Health of the Orbit service. Returns null when Orbit is not available on the instance or for the user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrbitCgBuilder serviceStatus(OrbitServiceStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>excludedGroups</code>. The required ones are always parameters of the method.
     */
    public static class ExcludedGroupsArgs extends CgFieldBuilder<ExcludedGroupsArgs> {

        public ExcludedGroupsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludedGroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludedGroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludedGroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludedGroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludedGroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludedGroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludedGroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludedGroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groups</code>. The required ones are always parameters of the method.
     */
    public static class GroupsArgs extends CgFieldBuilder<GroupsArgs> {

        public GroupsArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("not");
            $_arg("topLevelOnly");
            $_arg("ownedOnly");
            $_arg("search");
            $_arg("sort");
            $_arg("parentPath");
            $_arg("includeSubgroups");
            $_arg("visibilityLevel");
            $_arg("allAvailable");
            $_arg("markedForDeletionOn");
            $_arg("active");
            $_arg("aimedForDeletion");
            $_arg("enabled");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter groups by IDs.
         */
        public GroupsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter groups by IDs.
         */
        public GroupsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public GroupsArgs not() {
            return $_arg("not");
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public GroupsArgs not(Consumer<BaseGroupsResolverNegatedParamsCgBuilder> selection) {
            return $_arg("not", new BaseGroupsResolverNegatedParamsCgBuilder(), selection);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public GroupsArgs not(Consumer<BaseGroupsResolverNegatedParamsCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new BaseGroupsResolverNegatedParamsCgBuilder(), selection, options);
        }

        /**
         * Only include top-level groups.
         */
        public GroupsArgs topLevelOnly() {
            return $_arg("topLevelOnly");
        }

        /**
         * Only include top-level groups.
         */
        public GroupsArgs topLevelOnly(Consumer<CgArgBuilder> options) {
            return $_arg("topLevelOnly", options);
        }

        /**
         * Only include groups where the current user has an owner role.
         */
        public GroupsArgs ownedOnly() {
            return $_arg("ownedOnly");
        }

        /**
         * Only include groups where the current user has an owner role.
         */
        public GroupsArgs ownedOnly(Consumer<CgArgBuilder> options) {
            return $_arg("ownedOnly", options);
        }

        /**
         * Search query for group name or group full path.
         */
        public GroupsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for group name or group full path.
         */
        public GroupsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Use `similarity` to rank results by closeness to `search`. `similarity` applies only when `search` is given and results are already scoped to the current user's memberships, such as with `ownedOnly: true` or `allAvailable: false`. Filtering by `visibilityLevel` to public or internal groups only disables `similarity`, because the results are then no longer scoped by membership. Results fall back to `id_desc` when `similarity` does not apply.
         */
        public GroupsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Use `similarity` to rank results by closeness to `search`. `similarity` applies only when `search` is given and results are already scoped to the current user's memberships, such as with `ownedOnly: true` or `allAvailable: false`. Filtering by `visibilityLevel` to public or internal groups only disables `similarity`, because the results are then no longer scoped by membership. Results fall back to `id_desc` when `similarity` does not apply.
         */
        public GroupsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Full path of the parent group.
         */
        public GroupsArgs parentPath() {
            return $_arg("parentPath");
        }

        /**
         * Full path of the parent group.
         */
        public GroupsArgs parentPath(Consumer<CgArgBuilder> options) {
            return $_arg("parentPath", options);
        }

        /**
         * Include descendant groups of the group given in `parentPath`. Ignored unless `parentPath` is also provided.
         */
        public GroupsArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include descendant groups of the group given in `parentPath`. Ignored unless `parentPath` is also provided.
         */
        public GroupsArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Filter groups by visibility level.
         */
        public GroupsArgs visibilityLevel() {
            return $_arg("visibilityLevel");
        }

        /**
         * Filter groups by visibility level.
         */
        public GroupsArgs visibilityLevel(Consumer<CgArgBuilder> options) {
            return $_arg("visibilityLevel", options);
        }

        /**
         * When `true`, returns all accessible groups. When `false`, returns only groups where the user is a member.<br>
         * Unauthenticated requests always return all public groups. The `owned_only` argument takes precedence.
         */
        public GroupsArgs allAvailable() {
            return $_arg("allAvailable");
        }

        /**
         * When `true`, returns all accessible groups. When `false`, returns only groups where the user is a member.<br>
         * Unauthenticated requests always return all public groups. The `owned_only` argument takes precedence.
         */
        public GroupsArgs allAvailable(Consumer<CgArgBuilder> options) {
            return $_arg("allAvailable", options);
        }

        /**
         * Date when the group was marked for deletion.
         */
        public GroupsArgs markedForDeletionOn() {
            return $_arg("markedForDeletionOn");
        }

        /**
         * Date when the group was marked for deletion.
         */
        public GroupsArgs markedForDeletionOn(Consumer<CgArgBuilder> options) {
            return $_arg("markedForDeletionOn", options);
        }

        /**
         * When `nil` (default value), returns all groups. When `true`, returns only groups that are not pending deletion. When `false`, only returns groups that are pending deletion.
         */
        public GroupsArgs active() {
            return $_arg("active");
        }

        /**
         * When `nil` (default value), returns all groups. When `true`, returns only groups that are not pending deletion. When `false`, only returns groups that are pending deletion.
         */
        public GroupsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter groups that are marked for deletion.
         */
        public GroupsArgs aimedForDeletion() {
            return $_arg("aimedForDeletion");
        }

        /**
         * Filter groups that are marked for deletion.
         */
        public GroupsArgs aimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("aimedForDeletion", options);
        }

        /**
         * Return only groups with Orbit turned on.
         */
        public GroupsArgs enabled() {
            return $_arg("enabled");
        }

        /**
         * Return only groups with Orbit turned on.
         */
        public GroupsArgs enabled(Consumer<CgArgBuilder> options) {
            return $_arg("enabled", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>memberGroups</code>. The required ones are always parameters of the method.
     */
    public static class MemberGroupsArgs extends CgFieldBuilder<MemberGroupsArgs> {

        public MemberGroupsArgs $_addAllArgs() {
            $_arg("enabled");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Return only groups with Orbit turned on.
         */
        public MemberGroupsArgs enabled() {
            return $_arg("enabled");
        }

        /**
         * Return only groups with Orbit turned on.
         */
        public MemberGroupsArgs enabled(Consumer<CgArgBuilder> options) {
            return $_arg("enabled", options);
        }

        /**
         * Search query for the group name or full path.
         */
        public MemberGroupsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for the group name or full path.
         */
        public MemberGroupsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MemberGroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MemberGroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MemberGroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MemberGroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MemberGroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MemberGroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MemberGroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MemberGroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
