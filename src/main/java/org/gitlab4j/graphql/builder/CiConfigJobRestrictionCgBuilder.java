package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigJobRestrictionCgBuilder extends CgTypeBuilder<CiConfigJobRestrictionCgBuilder> {

    public CiConfigJobRestrictionCgBuilder() {
        super("CiConfigJobRestriction");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigJobRestrictionCgBuilder $_addAllFields() {
        $_field("refs");
        return this;
    }

    /**
     * Git refs the job restriction applies to.
     */
    public CiConfigJobRestrictionCgBuilder refs() {
        return $_field("refs");
    }

    /**
     * Git refs the job restriction applies to.
     */
    public CiConfigJobRestrictionCgBuilder refs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refs", new CgFieldBuilder.WithoutArgs(), options);
    }
}
