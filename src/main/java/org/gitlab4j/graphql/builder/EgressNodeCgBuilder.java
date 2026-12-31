package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class EgressNodeCgBuilder extends CgTypeBuilder<EgressNodeCgBuilder> {

    public EgressNodeCgBuilder() {
        super("EgressNode");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EgressNodeCgBuilder $_addAllFields() {
        $_field("artifactsEgress");
        $_field("date");
        $_field("packagesEgress");
        $_field("registryEgress");
        $_field("repositoryEgress");
        $_field("totalEgress");
        return this;
    }

    /**
     * Artifacts egress for that project in that period of time.
     */
    public EgressNodeCgBuilder artifactsEgress() {
        return $_field("artifactsEgress");
    }

    /**
     * Artifacts egress for that project in that period of time.
     */
    public EgressNodeCgBuilder artifactsEgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactsEgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First day of the node range. There is one node per month.
     */
    public EgressNodeCgBuilder date() {
        return $_field("date");
    }

    /**
     * First day of the node range. There is one node per month.
     */
    public EgressNodeCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages egress for that project in that period of time.
     */
    public EgressNodeCgBuilder packagesEgress() {
        return $_field("packagesEgress");
    }

    /**
     * Packages egress for that project in that period of time.
     */
    public EgressNodeCgBuilder packagesEgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesEgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Registry egress for that project in that period of time.
     */
    public EgressNodeCgBuilder registryEgress() {
        return $_field("registryEgress");
    }

    /**
     * Registry egress for that project in that period of time.
     */
    public EgressNodeCgBuilder registryEgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryEgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Repository egress for that project in that period of time.
     */
    public EgressNodeCgBuilder repositoryEgress() {
        return $_field("repositoryEgress");
    }

    /**
     * Repository egress for that project in that period of time.
     */
    public EgressNodeCgBuilder repositoryEgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositoryEgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total egress for that project in that period of time.
     */
    public EgressNodeCgBuilder totalEgress() {
        return $_field("totalEgress");
    }

    /**
     * Total egress for that project in that period of time.
     */
    public EgressNodeCgBuilder totalEgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEgress", new CgFieldBuilder.WithoutArgs(), options);
    }
}
