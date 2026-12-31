package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceCiCdSettingCgBuilder extends CgTypeBuilder<NamespaceCiCdSettingCgBuilder> {

    public NamespaceCiCdSettingCgBuilder() {
        super("NamespaceCiCdSetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceCiCdSettingCgBuilder $_addAllFields() {
        $_field("allowStaleRunnerPruning");
        return this;
    }

    /**
     * Indicates if stale runners directly belonging to the namespace should be periodically pruned.
     */
    public NamespaceCiCdSettingCgBuilder allowStaleRunnerPruning() {
        return $_field("allowStaleRunnerPruning");
    }

    /**
     * Indicates if stale runners directly belonging to the namespace should be periodically pruned.
     */
    public NamespaceCiCdSettingCgBuilder allowStaleRunnerPruning(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowStaleRunnerPruning", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the CI/CD settings belong to.
     */
    public NamespaceCiCdSettingCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace the CI/CD settings belong to.
     */
    public NamespaceCiCdSettingCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace the CI/CD settings belong to.
     */
    public NamespaceCiCdSettingCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the CI/CD settings belong to.
     */
    public NamespaceCiCdSettingCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
