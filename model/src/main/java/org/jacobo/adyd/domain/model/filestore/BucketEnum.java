package org.jacobo.adyd.domain.model.filestore;

import lombok.Getter;

public enum BucketEnum {

    CAMPAIGNS("campaigns"),
    PLAYER_CLASSES("player_classes"),
    RACES("races"),
    MONSTERS("monsters"),
    NCP("NCP"),
    PLAYER_IMAGES("player_images");

    @Getter
    private final String bucketName;

    BucketEnum(String bucketName) {
        this.bucketName = bucketName;
    }
}
