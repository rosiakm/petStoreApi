package utils;

import configuration.ConfigLoader;
import io.restassured.response.Response;
import models.Pet;
import models.PetStatus;

import static io.restassured.RestAssured.given;

public class BasePetRequest {
    public Response getPetsByStatus(PetStatus petStatus){
        return given()
                .baseUri(ConfigLoader.get("baseApiUrl"))
                .basePath(ConfigLoader.get("basePetApiPath") + "/findByStatus")
                .queryParam("status",petStatus.toString().toLowerCase())
                .contentType(ConfigLoader.get("content_type")).
         when()
                .get();
    }

    public Response getPetById(long petId){
        return given()
                .baseUri(ConfigLoader.get("baseApiUrl"))
                .basePath(ConfigLoader.get("basePetApiPath") + "/{petId}")
                .pathParam("petId", petId)
                .contentType(ConfigLoader.get("content_type")).
        when()
                .get();
    }

    public Response sendPostToAddNewPet(Pet pet){
        return given()
                .baseUri(ConfigLoader.get("baseApiUrl"))
                .basePath(ConfigLoader.get("basePetApiPath"))
                .contentType(ConfigLoader.get("content_type"))
                .body(pet).
        when()
                .post();
    }

    public Response sendPutToUpdatePet(Pet pet){
        return given()
                .baseUri(ConfigLoader.get("baseApiUrl"))
                .basePath(ConfigLoader.get("basePetApiPath"))
                .contentType(ConfigLoader.get("content_type"))
                .body(pet).
        when()
                .put();
    }

    public Response deleteThePet(long petId){
        return given()
                .baseUri(ConfigLoader.get("baseApiUrl"))
                .basePath(ConfigLoader.get("basePetApiPath") + "/{petId}")
                .pathParam("petId", petId)
                .contentType(ConfigLoader.get("content_type")).
        when()
                .delete();
    }
}
