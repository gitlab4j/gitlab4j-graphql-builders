package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiApplicationSettingsCgBuilder extends CgTypeBuilder<CiApplicationSettingsCgBuilder> {

    public CiApplicationSettingsCgBuilder() {
        super("CiApplicationSettings");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiApplicationSettingsCgBuilder $_addAllFields() {
        $_field("keepLatestArtifact");
        return this;
    }

    /**
     * Whether to keep the latest jobs artifacts.
     */
    public CiApplicationSettingsCgBuilder keepLatestArtifact() {
        return $_field("keepLatestArtifact");
    }

    /**
     * Whether to keep the latest jobs artifacts.
     */
    public CiApplicationSettingsCgBuilder keepLatestArtifact(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keepLatestArtifact", new CgFieldBuilder.WithoutArgs(), options);
    }
}
