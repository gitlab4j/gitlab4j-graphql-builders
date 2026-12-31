package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a DAST Profile Branch
 */
public class DastProfileBranchCgBuilder extends CgTypeBuilder<DastProfileBranchCgBuilder> {

    public DastProfileBranchCgBuilder() {
        super("DastProfileBranch");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastProfileBranchCgBuilder $_addAllFields() {
        $_field("exists");
        $_field("name");
        return this;
    }

    /**
     * Indicates whether or not the branch exists.
     */
    public DastProfileBranchCgBuilder exists() {
        return $_field("exists");
    }

    /**
     * Indicates whether or not the branch exists.
     */
    public DastProfileBranchCgBuilder exists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("exists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the branch.
     */
    public DastProfileBranchCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the branch.
     */
    public DastProfileBranchCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
