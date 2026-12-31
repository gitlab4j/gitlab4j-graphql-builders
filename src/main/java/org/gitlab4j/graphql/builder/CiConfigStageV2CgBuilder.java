package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigStageV2CgBuilder extends CgTypeBuilder<CiConfigStageV2CgBuilder> {

    public CiConfigStageV2CgBuilder() {
        super("CiConfigStageV2");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigStageV2CgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    /**
     * Groups of jobs for the stage.
     */
    public CiConfigStageV2CgBuilder groups(Consumer<CiConfigGroupV2CgBuilder> selection) {
        return $_field("groups", new CiConfigGroupV2CgBuilder(), selection);
    }

    /**
     * Groups of jobs for the stage.
     */
    public CiConfigStageV2CgBuilder groups(CiConfigGroupV2CgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Groups of jobs for the stage.
     */
    public CiConfigStageV2CgBuilder groups(Consumer<CiConfigGroupV2CgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groups", new CiConfigGroupV2CgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Groups of jobs for the stage.
     */
    public CiConfigStageV2CgBuilder groups(CiConfigGroupV2CgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groups", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the stage.
     */
    public CiConfigStageV2CgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the stage.
     */
    public CiConfigStageV2CgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
