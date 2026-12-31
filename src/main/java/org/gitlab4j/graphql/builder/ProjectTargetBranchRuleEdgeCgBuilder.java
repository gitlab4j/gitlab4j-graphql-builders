package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectTargetBranchRuleEdgeCgBuilder extends CgTypeBuilder<ProjectTargetBranchRuleEdgeCgBuilder> {

    public ProjectTargetBranchRuleEdgeCgBuilder() {
        super("ProjectTargetBranchRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectTargetBranchRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectTargetBranchRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectTargetBranchRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectTargetBranchRuleEdgeCgBuilder node(Consumer<ProjectTargetBranchRuleCgBuilder> selection) {
        return $_field("node", new ProjectTargetBranchRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectTargetBranchRuleEdgeCgBuilder node(ProjectTargetBranchRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectTargetBranchRuleEdgeCgBuilder node(Consumer<ProjectTargetBranchRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectTargetBranchRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectTargetBranchRuleEdgeCgBuilder node(ProjectTargetBranchRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
