package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a Secrets Manager namespace enrollment.
 */
public class SecretsManagerEnrollmentCgBuilder extends CgTypeBuilder<SecretsManagerEnrollmentCgBuilder> {

    public SecretsManagerEnrollmentCgBuilder() {
        super("SecretsManagerEnrollment");
    }

    /**
     * Indicates the enrollment is part of the free beta cohort. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecretsManagerEnrollmentCgBuilder beta() {
        return $_field("beta");
    }

    /**
     * Indicates the enrollment is part of the free beta cohort. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecretsManagerEnrollmentCgBuilder beta(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("beta", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the enrollment belongs to.
     */
    public SecretsManagerEnrollmentCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace the enrollment belongs to.
     */
    public SecretsManagerEnrollmentCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace the enrollment belongs to.
     */
    public SecretsManagerEnrollmentCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the enrollment belongs to.
     */
    public SecretsManagerEnrollmentCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
