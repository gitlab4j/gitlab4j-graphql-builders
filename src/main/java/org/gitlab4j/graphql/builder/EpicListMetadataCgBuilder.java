package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents epic board list metadata
 */
public class EpicListMetadataCgBuilder extends CgTypeBuilder<EpicListMetadataCgBuilder> {

    public EpicListMetadataCgBuilder() {
        super("EpicListMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicListMetadataCgBuilder $_addAllFields() {
        $_field("epicsCount");
        return this;
    }

    /**
     * Count of epics in the list.
     */
    public EpicListMetadataCgBuilder epicsCount() {
        return $_field("epicsCount");
    }

    /**
     * Count of epics in the list.
     */
    public EpicListMetadataCgBuilder epicsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epicsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of all issues in the list. Introduced in GitLab 14.7: Status: Experiment.
     */
    public EpicListMetadataCgBuilder totalWeight() {
        return $_field("totalWeight");
    }

    /**
     * Total weight of all issues in the list. Introduced in GitLab 14.7: Status: Experiment.
     */
    public EpicListMetadataCgBuilder totalWeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalWeight", new CgFieldBuilder.WithoutArgs(), options);
    }
}
