import io.restassured.common.mapper.TypeRef;
import models.Pet;
import models.PetStatus;
import org.junit.jupiter.api.Test;
import utils.BasePetRequest;

import static org.assertj.core.api.Assertions.assertThat;
import static utils.PetBuilder.buildPet;

public class PostsTest extends TestBase{
    private final BasePetRequest basePetRequest = new BasePetRequest();
    Pet newPet = buildPet(PetStatus.AVAILABLE);

    @Test
    public void petCrudTest(){
        Pet pet = basePetRequest.sendPostToAddNewPet(newPet).
        then()
                .statusCode(200)
                .extract().as(new TypeRef< Pet >(){});
        assertThat(pet.getId()).isNotNull();
        assertThat(pet.getName()).isEqualTo(newPet.getName());
        assertThat(pet.getStatus()).isEqualTo(newPet.getStatus());

        Pet fetchedPet =  basePetRequest.getPetById(pet.getId()).
        then()
                .statusCode(200)
                .extract().as(Pet.class);

        assertThat(fetchedPet.getId()).isEqualTo(pet.getId());
        assertThat(fetchedPet.getStatus()).isEqualTo(pet.getStatus());

        fetchedPet.setStatus("sold");

        Pet updatedPet = basePetRequest.sendPutToUpdatePet(fetchedPet).
        then()
                .statusCode(200)
                .extract().as(Pet.class);
        assertThat(updatedPet.getId()).isEqualTo(fetchedPet.getId());
        assertThat(updatedPet.getStatus()).isEqualTo("sold");

        basePetRequest.deleteThePet(updatedPet.getId()).
        then()
                .statusCode(200);

        basePetRequest.getPetById(pet.getId()).
        then()
                .statusCode(404);
    }
}
