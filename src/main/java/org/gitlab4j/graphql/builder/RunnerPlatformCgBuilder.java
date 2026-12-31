package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RunnerPlatformCgBuilder extends CgTypeBuilder<RunnerPlatformCgBuilder> {

    public RunnerPlatformCgBuilder() {
        super("RunnerPlatform");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RunnerPlatformCgBuilder $_addAllFields() {
        $_field("humanReadableName");
        $_field("name");
        return this;
    }

    /**
     * Runner architectures supported for the platform.
     */
    public RunnerPlatformCgBuilder architectures(Consumer<RunnerArchitectureConnectionCgBuilder> selection) {
        return $_field("architectures", new RunnerArchitectureConnectionCgBuilder(), selection);
    }

    /**
     * Runner architectures supported for the platform.
     */
    public RunnerPlatformCgBuilder architectures(RunnerArchitectureConnectionCgBuilder selection) {
        return $_field("architectures", selection);
    }

    /**
     * Runner architectures supported for the platform.
     */
    public RunnerPlatformCgBuilder architectures(Consumer<RunnerArchitectureConnectionCgBuilder> selection, Consumer<ArchitecturesArgs> options) {
        return $_field("architectures", new RunnerArchitectureConnectionCgBuilder(), selection, new ArchitecturesArgs(), options);
    }

    /**
     * Runner architectures supported for the platform.
     */
    public RunnerPlatformCgBuilder architectures(RunnerArchitectureConnectionCgBuilder selection, Consumer<ArchitecturesArgs> options) {
        return $_field("architectures", selection, new ArchitecturesArgs(), options);
    }

    /**
     * Human readable name of the runner platform.
     */
    public RunnerPlatformCgBuilder humanReadableName() {
        return $_field("humanReadableName");
    }

    /**
     * Human readable name of the runner platform.
     */
    public RunnerPlatformCgBuilder humanReadableName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanReadableName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name slug of the runner platform.
     */
    public RunnerPlatformCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name slug of the runner platform.
     */
    public RunnerPlatformCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>architectures</code>. The required ones are always parameters of the method.
     */
    public static class ArchitecturesArgs extends CgFieldBuilder<ArchitecturesArgs> {

        public ArchitecturesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArchitecturesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArchitecturesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ArchitecturesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ArchitecturesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArchitecturesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArchitecturesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ArchitecturesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ArchitecturesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
