package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Active period time range for on-call rotation
 */
public class OncallRotationActivePeriodTypeCgBuilder extends CgTypeBuilder<OncallRotationActivePeriodTypeCgBuilder> {

    public OncallRotationActivePeriodTypeCgBuilder() {
        super("OncallRotationActivePeriodType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OncallRotationActivePeriodTypeCgBuilder $_addAllFields() {
        $_field("endTime");
        $_field("startTime");
        return this;
    }

    /**
     * End of the rotation active period.
     */
    public OncallRotationActivePeriodTypeCgBuilder endTime() {
        return $_field("endTime");
    }

    /**
     * End of the rotation active period.
     */
    public OncallRotationActivePeriodTypeCgBuilder endTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start of the rotation active period.
     */
    public OncallRotationActivePeriodTypeCgBuilder startTime() {
        return $_field("startTime");
    }

    /**
     * Start of the rotation active period.
     */
    public OncallRotationActivePeriodTypeCgBuilder startTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startTime", new CgFieldBuilder.WithoutArgs(), options);
    }
}
