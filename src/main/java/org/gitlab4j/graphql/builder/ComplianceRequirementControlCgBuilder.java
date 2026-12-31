package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Lists down all the possible types of requirement controls.
 */
public class ComplianceRequirementControlCgBuilder extends CgTypeBuilder<ComplianceRequirementControlCgBuilder> {

    public ComplianceRequirementControlCgBuilder() {
        super("ComplianceRequirementControl");
    }

    /**
     * List of requirement controls.
     */
    public ComplianceRequirementControlCgBuilder controlExpressions(Consumer<ControlExpressionCgBuilder> selection) {
        return $_field("controlExpressions", new ControlExpressionCgBuilder(), selection);
    }

    /**
     * List of requirement controls.
     */
    public ComplianceRequirementControlCgBuilder controlExpressions(ControlExpressionCgBuilder selection) {
        return $_field("controlExpressions", selection);
    }

    /**
     * List of requirement controls.
     */
    public ComplianceRequirementControlCgBuilder controlExpressions(Consumer<ControlExpressionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("controlExpressions", new ControlExpressionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of requirement controls.
     */
    public ComplianceRequirementControlCgBuilder controlExpressions(ControlExpressionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("controlExpressions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
