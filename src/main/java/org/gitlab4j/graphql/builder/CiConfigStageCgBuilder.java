package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigStageCgBuilder extends CgTypeBuilder<CiConfigStageCgBuilder> {

    public CiConfigStageCgBuilder() {
        super("CiConfigStage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigStageCgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    /**
     * Groups of jobs for the stage.
     */
    public CiConfigStageCgBuilder groups(Consumer<CiConfigGroupConnectionCgBuilder> selection) {
        return $_field("groups", new CiConfigGroupConnectionCgBuilder(), selection);
    }

    /**
     * Groups of jobs for the stage.
     */
    public CiConfigStageCgBuilder groups(CiConfigGroupConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Groups of jobs for the stage.
     */
    public CiConfigStageCgBuilder groups(Consumer<CiConfigGroupConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new CiConfigGroupConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * Groups of jobs for the stage.
     */
    public CiConfigStageCgBuilder groups(CiConfigGroupConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * Name of the stage.
     */
    public CiConfigStageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the stage.
     */
    public CiConfigStageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>groups</code>. The required ones are always parameters of the method.
     */
    public static class GroupsArgs extends CgFieldBuilder<GroupsArgs> {

        public GroupsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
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
}
