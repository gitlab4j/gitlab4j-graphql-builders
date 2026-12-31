package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class FindingDueDatesSetInputCgBuilder extends CgInputBuilder<FindingDueDatesSetInputCgBuilder> {

    public FindingDueDatesSetInputCgBuilder() {
        super("FindingDueDatesSetInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public FindingDueDatesSetInputCgBuilder $_addAllFields() {
        $_field("findingUuid");
        $_field("dueDate");
        return this;
    }

    /**
     * UUID of the vulnerability finding.
     */
    public FindingDueDatesSetInputCgBuilder findingUuid() {
        return $_field("findingUuid");
    }

    /**
     * UUID of the vulnerability finding.
     */
    public FindingDueDatesSetInputCgBuilder findingUuid(Consumer<CgInputFieldBuilder> options) {
        return $_field("findingUuid", options);
    }

    /**
     * Due date for the finding. Pass null to remove.
     */
    public FindingDueDatesSetInputCgBuilder dueDate() {
        return $_field("dueDate");
    }

    /**
     * Due date for the finding. Pass null to remove.
     */
    public FindingDueDatesSetInputCgBuilder dueDate(Consumer<CgInputFieldBuilder> options) {
        return $_field("dueDate", options);
    }
}
