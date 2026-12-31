package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Date input type for on-call rotation
 */
public class OncallRotationDateInputTypeCgBuilder extends CgInputBuilder<OncallRotationDateInputTypeCgBuilder> {

    public OncallRotationDateInputTypeCgBuilder() {
        super("OncallRotationDateInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public OncallRotationDateInputTypeCgBuilder $_addAllFields() {
        $_field("date");
        $_field("time");
        return this;
    }

    /**
     * Date component of the date in YYYY-MM-DD format.
     */
    public OncallRotationDateInputTypeCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date component of the date in YYYY-MM-DD format.
     */
    public OncallRotationDateInputTypeCgBuilder date(Consumer<CgInputFieldBuilder> options) {
        return $_field("date", options);
    }

    /**
     * Time component of the date in 24hr HH:MM format.
     */
    public OncallRotationDateInputTypeCgBuilder time() {
        return $_field("time");
    }

    /**
     * Time component of the date in 24hr HH:MM format.
     */
    public OncallRotationDateInputTypeCgBuilder time(Consumer<CgInputFieldBuilder> options) {
        return $_field("time", options);
    }
}
