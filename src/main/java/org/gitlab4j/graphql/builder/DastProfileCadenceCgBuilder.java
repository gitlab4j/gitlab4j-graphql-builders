package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents DAST Profile Cadence.
 */
public class DastProfileCadenceCgBuilder extends CgTypeBuilder<DastProfileCadenceCgBuilder> {

    public DastProfileCadenceCgBuilder() {
        super("DastProfileCadence");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastProfileCadenceCgBuilder $_addAllFields() {
        $_field("duration");
        $_field("unit");
        return this;
    }

    /**
     * Duration of the DAST profile cadence.
     */
    public DastProfileCadenceCgBuilder duration() {
        return $_field("duration");
    }

    /**
     * Duration of the DAST profile cadence.
     */
    public DastProfileCadenceCgBuilder duration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unit for the duration of DAST profile cadence.
     */
    public DastProfileCadenceCgBuilder unit() {
        return $_field("unit");
    }

    /**
     * Unit for the duration of DAST profile cadence.
     */
    public DastProfileCadenceCgBuilder unit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unit", new CgFieldBuilder.WithoutArgs(), options);
    }
}
