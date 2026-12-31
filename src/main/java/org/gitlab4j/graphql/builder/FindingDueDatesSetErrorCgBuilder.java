package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an error encountered while setting due dates for a vulnerability finding.
 */
public class FindingDueDatesSetErrorCgBuilder extends CgTypeBuilder<FindingDueDatesSetErrorCgBuilder> {

    public FindingDueDatesSetErrorCgBuilder() {
        super("FindingDueDatesSetError");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public FindingDueDatesSetErrorCgBuilder $_addAllFields() {
        $_field("code");
        $_field("findingUuid");
        $_field("message");
        return this;
    }

    /**
     * Machine-readable error code.
     */
    public FindingDueDatesSetErrorCgBuilder code() {
        return $_field("code");
    }

    /**
     * Machine-readable error code.
     */
    public FindingDueDatesSetErrorCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UUID of the vulnerability finding associated with the error.
     */
    public FindingDueDatesSetErrorCgBuilder findingUuid() {
        return $_field("findingUuid");
    }

    /**
     * UUID of the vulnerability finding associated with the error.
     */
    public FindingDueDatesSetErrorCgBuilder findingUuid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("findingUuid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable error message.
     */
    public FindingDueDatesSetErrorCgBuilder message() {
        return $_field("message");
    }

    /**
     * Human-readable error message.
     */
    public FindingDueDatesSetErrorCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }
}
