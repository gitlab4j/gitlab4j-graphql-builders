package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DesignManagementCgBuilder extends CgTypeBuilder<DesignManagementCgBuilder> {

    public DesignManagementCgBuilder() {
        super("DesignManagement");
    }

    /**
     * Find a design as of a version.
     */
    public DesignManagementCgBuilder designAtVersion(Consumer<DesignAtVersionCgBuilder> selection) {
        return $_field("designAtVersion", new DesignAtVersionCgBuilder(), selection);
    }

    /**
     * Find a design as of a version.
     */
    public DesignManagementCgBuilder designAtVersion(DesignAtVersionCgBuilder selection) {
        return $_field("designAtVersion", selection);
    }

    /**
     * Find a design as of a version.
     */
    public DesignManagementCgBuilder designAtVersion(Consumer<DesignAtVersionCgBuilder> selection, Consumer<DesignAtVersionArgs> options) {
        return $_field("designAtVersion", new DesignAtVersionCgBuilder(), selection, new DesignAtVersionArgs(), options);
    }

    /**
     * Find a design as of a version.
     */
    public DesignManagementCgBuilder designAtVersion(DesignAtVersionCgBuilder selection, Consumer<DesignAtVersionArgs> options) {
        return $_field("designAtVersion", selection, new DesignAtVersionArgs(), options);
    }

    /**
     * Find a version.
     */
    public DesignManagementCgBuilder version(Consumer<DesignVersionCgBuilder> selection) {
        return $_field("version", new DesignVersionCgBuilder(), selection);
    }

    /**
     * Find a version.
     */
    public DesignManagementCgBuilder version(DesignVersionCgBuilder selection) {
        return $_field("version", selection);
    }

    /**
     * Find a version.
     */
    public DesignManagementCgBuilder version(Consumer<DesignVersionCgBuilder> selection, Consumer<VersionArgs> options) {
        return $_field("version", new DesignVersionCgBuilder(), selection, new VersionArgs(), options);
    }

    /**
     * Find a version.
     */
    public DesignManagementCgBuilder version(DesignVersionCgBuilder selection, Consumer<VersionArgs> options) {
        return $_field("version", selection, new VersionArgs(), options);
    }

    /**
     * Arguments of <code>designAtVersion</code>. The required ones are always parameters of the method.
     */
    public static class DesignAtVersionArgs extends CgFieldBuilder<DesignAtVersionArgs> {

        public DesignAtVersionArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the design at the version.
         */
        public DesignAtVersionArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the design at the version.
         */
        public DesignAtVersionArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>version</code>. The required ones are always parameters of the method.
     */
    public static class VersionArgs extends CgFieldBuilder<VersionArgs> {

        public VersionArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the version.
         */
        public VersionArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the version.
         */
        public VersionArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }
}
