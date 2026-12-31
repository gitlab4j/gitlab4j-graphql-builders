package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigIncludeCgBuilder extends CgTypeBuilder<CiConfigIncludeCgBuilder> {

    public CiConfigIncludeCgBuilder() {
        super("CiConfigInclude");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigIncludeCgBuilder $_addAllFields() {
        $_field("blob");
        $_field("contextProject");
        $_field("contextSha");
        $_field("extra");
        $_field("location");
        $_field("raw");
        $_field("type");
        return this;
    }

    /**
     * File blob location. It can be masked if it contains masked variables. For example, `"https://gitlab.com/gitlab-org/gitlab/-/blob/e52d6d0246d7375291850e61f0abc101fbda9dc2/.gitlab/ci/build-images.gitlab-ci.yml"`.
     */
    public CiConfigIncludeCgBuilder blob() {
        return $_field("blob");
    }

    /**
     * File blob location. It can be masked if it contains masked variables. For example, `"https://gitlab.com/gitlab-org/gitlab/-/blob/e52d6d0246d7375291850e61f0abc101fbda9dc2/.gitlab/ci/build-images.gitlab-ci.yml"`.
     */
    public CiConfigIncludeCgBuilder blob(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blob", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current project scope, e.g., "gitlab-org/gitlab".
     */
    public CiConfigIncludeCgBuilder contextProject() {
        return $_field("contextProject");
    }

    /**
     * Current project scope, e.g., "gitlab-org/gitlab".
     */
    public CiConfigIncludeCgBuilder contextProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contextProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current sha scope.
     */
    public CiConfigIncludeCgBuilder contextSha() {
        return $_field("contextSha");
    }

    /**
     * Current sha scope.
     */
    public CiConfigIncludeCgBuilder contextSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contextSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Extra information for the `include`, which can contain `job_name`, `project`, and `ref`. Values can be masked if they contain masked variables.
     */
    public CiConfigIncludeCgBuilder extra() {
        return $_field("extra");
    }

    /**
     * Extra information for the `include`, which can contain `job_name`, `project`, and `ref`. Values can be masked if they contain masked variables.
     */
    public CiConfigIncludeCgBuilder extra(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("extra", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File location. It can be masked if it contains masked variables. For example, `".gitlab/ci/build-images.gitlab-ci.yml"`.
     */
    public CiConfigIncludeCgBuilder location() {
        return $_field("location");
    }

    /**
     * File location. It can be masked if it contains masked variables. For example, `".gitlab/ci/build-images.gitlab-ci.yml"`.
     */
    public CiConfigIncludeCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File raw location. It can be masked if it contains masked variables. For example, `"https://gitlab.com/gitlab-org/gitlab/-/raw/e52d6d0246d7375291850e61f0abc101fbda9dc2/.gitlab/ci/build-images.gitlab-ci.yml"`.
     */
    public CiConfigIncludeCgBuilder raw() {
        return $_field("raw");
    }

    /**
     * File raw location. It can be masked if it contains masked variables. For example, `"https://gitlab.com/gitlab-org/gitlab/-/raw/e52d6d0246d7375291850e61f0abc101fbda9dc2/.gitlab/ci/build-images.gitlab-ci.yml"`.
     */
    public CiConfigIncludeCgBuilder raw(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("raw", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Include type.
     */
    public CiConfigIncludeCgBuilder type() {
        return $_field("type");
    }

    /**
     * Include type.
     */
    public CiConfigIncludeCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
