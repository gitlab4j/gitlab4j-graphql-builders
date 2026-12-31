package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigGroupV2CgBuilder extends CgTypeBuilder<CiConfigGroupV2CgBuilder> {

    public CiConfigGroupV2CgBuilder() {
        super("CiConfigGroupV2");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigGroupV2CgBuilder $_addAllFields() {
        $_field("name");
        $_field("size");
        return this;
    }

    /**
     * Jobs in group.
     */
    public CiConfigGroupV2CgBuilder jobs(Consumer<CiConfigJobV2CgBuilder> selection) {
        return $_field("jobs", new CiConfigJobV2CgBuilder(), selection);
    }

    /**
     * Jobs in group.
     */
    public CiConfigGroupV2CgBuilder jobs(CiConfigJobV2CgBuilder selection) {
        return $_field("jobs", selection);
    }

    /**
     * Jobs in group.
     */
    public CiConfigGroupV2CgBuilder jobs(Consumer<CiConfigJobV2CgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobs", new CiConfigJobV2CgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs in group.
     */
    public CiConfigGroupV2CgBuilder jobs(CiConfigJobV2CgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the job group.
     */
    public CiConfigGroupV2CgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the job group.
     */
    public CiConfigGroupV2CgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the job group.
     */
    public CiConfigGroupV2CgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the job group.
     */
    public CiConfigGroupV2CgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }
}
