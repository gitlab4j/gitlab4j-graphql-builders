package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * MergeTrainCar represents an attempt to merge a merge requestusing merge trains.
 */
public class MergeTrainCarCgBuilder extends CgTypeBuilder<MergeTrainCarCgBuilder> {

    public MergeTrainCarCgBuilder() {
        super("MergeTrainCar");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeTrainCarCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("duration");
        $_field("id");
        $_field("index");
        $_field("mergedAt");
        $_field("status");
        $_field("targetBranch");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of when the car was created.
     */
    public MergeTrainCarCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the car was created.
     */
    public MergeTrainCarCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duration of the car.
     */
    public MergeTrainCarCgBuilder duration() {
        return $_field("duration");
    }

    /**
     * Duration of the car.
     */
    public MergeTrainCarCgBuilder duration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the car.
     */
    public MergeTrainCarCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the car.
     */
    public MergeTrainCarCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Zero-based position of the car in the merge train. Returns `null` if the car is not active in a merge train.
     */
    public MergeTrainCarCgBuilder index() {
        return $_field("index");
    }

    /**
     * Zero-based position of the car in the merge train. Returns `null` if the car is not active in a merge train.
     */
    public MergeTrainCarCgBuilder index(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("index", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request the car contains.
     */
    public MergeTrainCarCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Merge request the car contains.
     */
    public MergeTrainCarCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * Merge request the car contains.
     */
    public MergeTrainCarCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request the car contains.
     */
    public MergeTrainCarCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the car was merged.
     */
    public MergeTrainCarCgBuilder mergedAt() {
        return $_field("mergedAt");
    }

    /**
     * Timestamp of when the car was merged.
     */
    public MergeTrainCarCgBuilder mergedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline of the car.
     */
    public MergeTrainCarCgBuilder pipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("pipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Pipeline of the car.
     */
    public MergeTrainCarCgBuilder pipeline(PipelineCgBuilder selection) {
        return $_field("pipeline", selection);
    }

    /**
     * Pipeline of the car.
     */
    public MergeTrainCarCgBuilder pipeline(Consumer<PipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", new PipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline of the car.
     */
    public MergeTrainCarCgBuilder pipeline(PipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the car.
     */
    public MergeTrainCarCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the car.
     */
    public MergeTrainCarCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target branch of the car's merge request.
     */
    public MergeTrainCarCgBuilder targetBranch() {
        return $_field("targetBranch");
    }

    /**
     * Target branch of the car's merge request.
     */
    public MergeTrainCarCgBuilder targetBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the car's MR targets.
     */
    public MergeTrainCarCgBuilder targetProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("targetProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the car's MR targets.
     */
    public MergeTrainCarCgBuilder targetProject(ProjectCgBuilder selection) {
        return $_field("targetProject", selection);
    }

    /**
     * Project the car's MR targets.
     */
    public MergeTrainCarCgBuilder targetProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the car's MR targets.
     */
    public MergeTrainCarCgBuilder targetProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the car was last updated.
     */
    public MergeTrainCarCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the car was last updated.
     */
    public MergeTrainCarCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Creator of the car (user who added the merge request to the train).
     */
    public MergeTrainCarCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Creator of the car (user who added the merge request to the train).
     */
    public MergeTrainCarCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Creator of the car (user who added the merge request to the train).
     */
    public MergeTrainCarCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Creator of the car (user who added the merge request to the train).
     */
    public MergeTrainCarCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeTrainCarCgBuilder userPermissions(Consumer<CarPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new CarPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeTrainCarCgBuilder userPermissions(CarPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeTrainCarCgBuilder userPermissions(Consumer<CarPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new CarPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeTrainCarCgBuilder userPermissions(CarPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
