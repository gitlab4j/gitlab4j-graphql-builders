package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a Secrets Manager instance enrollment.
 */
public class SecretsManagerInstanceEnrollmentCgBuilder extends CgTypeBuilder<SecretsManagerInstanceEnrollmentCgBuilder> {

    public SecretsManagerInstanceEnrollmentCgBuilder() {
        super("SecretsManagerInstanceEnrollment");
    }

    /**
     * Indicates the instance enrollment is part of the free beta cohort. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecretsManagerInstanceEnrollmentCgBuilder beta() {
        return $_field("beta");
    }

    /**
     * Indicates the instance enrollment is part of the free beta cohort. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecretsManagerInstanceEnrollmentCgBuilder beta(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("beta", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates Secrets Manager is enrolled at the instance level. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecretsManagerInstanceEnrollmentCgBuilder enrolled() {
        return $_field("enrolled");
    }

    /**
     * Indicates Secrets Manager is enrolled at the instance level. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecretsManagerInstanceEnrollmentCgBuilder enrolled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enrolled", new CgFieldBuilder.WithoutArgs(), options);
    }
}
