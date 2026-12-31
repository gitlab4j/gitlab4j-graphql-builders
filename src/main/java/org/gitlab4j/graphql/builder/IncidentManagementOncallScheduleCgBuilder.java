package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes an incident management on-call schedule
 */
public class IncidentManagementOncallScheduleCgBuilder extends CgTypeBuilder<IncidentManagementOncallScheduleCgBuilder> {

    public IncidentManagementOncallScheduleCgBuilder() {
        super("IncidentManagementOncallSchedule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IncidentManagementOncallScheduleCgBuilder $_addAllFields() {
        $_field("description");
        $_field("iid");
        $_field("name");
        $_field("timezone");
        return this;
    }

    /**
     * Description of the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    public IncidentManagementOncallScheduleCgBuilder oncallUsers(Consumer<UserCoreCgBuilder> selection) {
        return $_field("oncallUsers", new UserCoreCgBuilder(), selection);
    }

    public IncidentManagementOncallScheduleCgBuilder oncallUsers(UserCoreCgBuilder selection) {
        return $_field("oncallUsers", selection);
    }

    public IncidentManagementOncallScheduleCgBuilder oncallUsers(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oncallUsers", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public IncidentManagementOncallScheduleCgBuilder oncallUsers(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oncallUsers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * On-call rotation for the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder rotation(Consumer<IncidentManagementOncallRotationCgBuilder> selection) {
        return $_field("rotation", new IncidentManagementOncallRotationCgBuilder(), selection);
    }

    /**
     * On-call rotation for the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder rotation(IncidentManagementOncallRotationCgBuilder selection) {
        return $_field("rotation", selection);
    }

    /**
     * On-call rotation for the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder rotation(Consumer<IncidentManagementOncallRotationCgBuilder> selection, Consumer<RotationArgs> options) {
        return $_field("rotation", new IncidentManagementOncallRotationCgBuilder(), selection, new RotationArgs(), options);
    }

    /**
     * On-call rotation for the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder rotation(IncidentManagementOncallRotationCgBuilder selection, Consumer<RotationArgs> options) {
        return $_field("rotation", selection, new RotationArgs(), options);
    }

    /**
     * On-call rotations for the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder rotations(Consumer<IncidentManagementOncallRotationConnectionCgBuilder> selection) {
        return $_field("rotations", new IncidentManagementOncallRotationConnectionCgBuilder(), selection);
    }

    /**
     * On-call rotations for the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder rotations(IncidentManagementOncallRotationConnectionCgBuilder selection) {
        return $_field("rotations", selection);
    }

    /**
     * On-call rotations for the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder rotations(Consumer<IncidentManagementOncallRotationConnectionCgBuilder> selection, Consumer<RotationsArgs> options) {
        return $_field("rotations", new IncidentManagementOncallRotationConnectionCgBuilder(), selection, new RotationsArgs(), options);
    }

    /**
     * On-call rotations for the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder rotations(IncidentManagementOncallRotationConnectionCgBuilder selection, Consumer<RotationsArgs> options) {
        return $_field("rotations", selection, new RotationsArgs(), options);
    }

    /**
     * Time zone of the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder timezone() {
        return $_field("timezone");
    }

    /**
     * Time zone of the on-call schedule.
     */
    public IncidentManagementOncallScheduleCgBuilder timezone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timezone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>rotation</code>. The required ones are always parameters of the method.
     */
    public static class RotationArgs extends CgFieldBuilder<RotationArgs> {

        public RotationArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the on-call rotation.
         */
        public RotationArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the on-call rotation.
         */
        public RotationArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>rotations</code>. The required ones are always parameters of the method.
     */
    public static class RotationsArgs extends CgFieldBuilder<RotationsArgs> {

        public RotationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RotationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RotationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RotationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RotationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RotationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RotationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RotationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RotationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
