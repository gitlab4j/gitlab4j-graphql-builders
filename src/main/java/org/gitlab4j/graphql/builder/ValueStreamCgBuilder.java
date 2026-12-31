package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamCgBuilder extends CgTypeBuilder<ValueStreamCgBuilder> {

    public ValueStreamCgBuilder() {
        super("ValueStream");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ValueStreamCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * ID of the value stream.
     */
    public ValueStreamCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the value stream.
     */
    public ValueStreamCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the value stream.
     */
    public ValueStreamCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the value stream.
     */
    public ValueStreamCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the value stream belongs to.
     */
    public ValueStreamCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace the value stream belongs to.
     */
    public ValueStreamCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace the value stream belongs to.
     */
    public ValueStreamCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the value stream belongs to.
     */
    public ValueStreamCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the value stream belongs to, returns empty if it belongs to a group. Introduced in GitLab 15.6: Status: Experiment.
     */
    public ValueStreamCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the value stream belongs to, returns empty if it belongs to a group. Introduced in GitLab 15.6: Status: Experiment.
     */
    public ValueStreamCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the value stream belongs to, returns empty if it belongs to a group. Introduced in GitLab 15.6: Status: Experiment.
     */
    public ValueStreamCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the value stream belongs to, returns empty if it belongs to a group. Introduced in GitLab 15.6: Status: Experiment.
     */
    public ValueStreamCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value Stream stages.
     */
    public ValueStreamCgBuilder stages(Consumer<ValueStreamStageCgBuilder> selection) {
        return $_field("stages", new ValueStreamStageCgBuilder(), selection);
    }

    /**
     * Value Stream stages.
     */
    public ValueStreamCgBuilder stages(ValueStreamStageCgBuilder selection) {
        return $_field("stages", selection);
    }

    /**
     * Value Stream stages.
     */
    public ValueStreamCgBuilder stages(Consumer<ValueStreamStageCgBuilder> selection, Consumer<StagesArgs> options) {
        return $_field("stages", new ValueStreamStageCgBuilder(), selection, new StagesArgs(), options);
    }

    /**
     * Value Stream stages.
     */
    public ValueStreamCgBuilder stages(ValueStreamStageCgBuilder selection, Consumer<StagesArgs> options) {
        return $_field("stages", selection, new StagesArgs(), options);
    }

    /**
     * Arguments of <code>stages</code>. The required ones are always parameters of the method.
     */
    public static class StagesArgs extends CgFieldBuilder<StagesArgs> {

        public StagesArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Value stream stage id.
         */
        public StagesArgs id() {
            return $_arg("id");
        }

        /**
         * Value stream stage id.
         */
        public StagesArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }
}
