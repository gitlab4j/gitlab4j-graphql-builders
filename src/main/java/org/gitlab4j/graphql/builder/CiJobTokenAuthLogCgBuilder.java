package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiJobTokenAuthLogCgBuilder extends CgTypeBuilder<CiJobTokenAuthLogCgBuilder> {

    public CiJobTokenAuthLogCgBuilder() {
        super("CiJobTokenAuthLog");
    }

    /**
     * Last authorization date time. Introduced in GitLab 17.6: Status: Experiment.
     */
    public CiJobTokenAuthLogCgBuilder lastAuthorizedAt() {
        return $_field("lastAuthorizedAt");
    }

    /**
     * Last authorization date time. Introduced in GitLab 17.6: Status: Experiment.
     */
    public CiJobTokenAuthLogCgBuilder lastAuthorizedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastAuthorizedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Origin project. Introduced in GitLab 17.6: Status: Experiment.
     */
    public CiJobTokenAuthLogCgBuilder originProject(Consumer<CiJobTokenAccessibleProjectCgBuilder> selection) {
        return $_field("originProject", new CiJobTokenAccessibleProjectCgBuilder(), selection);
    }

    /**
     * Origin project. Introduced in GitLab 17.6: Status: Experiment.
     */
    public CiJobTokenAuthLogCgBuilder originProject(CiJobTokenAccessibleProjectCgBuilder selection) {
        return $_field("originProject", selection);
    }

    /**
     * Origin project. Introduced in GitLab 17.6: Status: Experiment.
     */
    public CiJobTokenAuthLogCgBuilder originProject(Consumer<CiJobTokenAccessibleProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("originProject", new CiJobTokenAccessibleProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Origin project. Introduced in GitLab 17.6: Status: Experiment.
     */
    public CiJobTokenAuthLogCgBuilder originProject(CiJobTokenAccessibleProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("originProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
