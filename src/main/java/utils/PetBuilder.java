package utils;

import com.github.javafaker.Faker;
import models.Category;
import models.Pet;
import models.PetStatus;
import models.Tag;

public class PetBuilder {

    public static Pet buildPet(PetStatus status){
        Faker faker = new Faker();

        return Pet.builder()
                .category(Category.builder().id(faker.number().randomNumber())
                                            .name(faker.animal().name())
                                            .build())
                .name(faker.funnyName().name())
                .photoUrls(new String[]{faker.internet().url()})
                .tags(new Tag[]{Tag.builder().id(faker.number().randomNumber())
                                            .name(faker.color().name())
                                            .build()})
                .status(String.valueOf(status))
                .build();
    }
}
