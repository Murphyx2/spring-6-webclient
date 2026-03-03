package murphy.springframework.spring6webclient.client;

import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import murphy.springframework.spring6webclient.model.BeerDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BeerClient {

	Mono<Void> deleteBeerById(String beerId);

	Flux<BeerDTO> getBeerByBeerStyle(String beerStyle);

	Mono<BeerDTO> getBeerById(String id);

	Flux<String> listBeer();

	//When you don't know the structure of the object
	//We use a map as a way to work with the object.
	Flux<Map> listBeerMap();

	Flux<BeerDTO> listBeersDTO();

	Flux<JsonNode> listBeersJsonNode();

	Mono<BeerDTO> patchBeer(BeerDTO beerDTO);

	Mono<BeerDTO> saveNewBeer(BeerDTO newBeerDTO);

	Mono<BeerDTO> updateBeer(BeerDTO beerDTO);
}
