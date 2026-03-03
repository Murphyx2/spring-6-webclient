package murphy.springframework.spring6webclient.client;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import murphy.springframework.spring6webclient.model.BeerDTO;
import org.junit.jupiter.api.Test;

import static org.awaitility.Awaitility.await;

@SpringBootTest
class BeerClientImplTest {

	@Autowired
	BeerClient beerClient;

	@Test
	void testDeleteBeerById() {
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);

		beerClient.listBeersDTO() //
				.next() //
				.flatMap(dto -> beerClient.deleteBeerById(dto.getId())) //
				.doOnSuccess(unused ->  atomicBoolean.set(true)) //
				.subscribe();

		await().untilTrue(atomicBoolean);
	}


	@Test
	void testPatchBeer() {
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);
		final BigDecimal PRICE = BigDecimal.valueOf(7.50);


		beerClient.listBeersDTO() //
				.next() //
				.doOnNext(beerDTO -> beerDTO.setPrice(PRICE)) //
				.flatMap(dto -> beerClient.patchBeer(dto)) //
				.subscribe(byIdDto -> { //
					System.out.println(byIdDto.toString()); //
					atomicBoolean.set(true); //
				});
		await().untilTrue(atomicBoolean);
	}

	@Test
	void testUpdateExistingBeer() {
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);
		final String NEW_NAME = "New Beer name";


		beerClient.listBeersDTO() //
				.next() //
				.doOnNext(beerDTO -> beerDTO.setBeerName(NEW_NAME))
				.flatMap(dto -> beerClient.updateBeer(dto))
				.subscribe(byIdDto -> {
					System.out.println(byIdDto.toString());
					atomicBoolean.set(true);
				});
		await().untilTrue(atomicBoolean);
	}

	@Test
	void testSaveNewBeer(){
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);

		beerClient.saveNewBeer(getTestBeer()) //
				.subscribe(savedBeer -> {
			System.out.println(savedBeer.toString());
			atomicBoolean.set(true);
		});

		await().untilTrue(atomicBoolean);
	}

	public static BeerDTO getTestBeer(){
		return BeerDTO.builder() //
				.beerName("Supernova") //
				.beerStyle("IPA") //
				.upc("84217") //
				.price(BigDecimal.valueOf(10.5)) //
				.quantityOnHand(144) //
				.build();
	}

	@Test
	void testGetBeerByBeerStyle(){
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);

		 beerClient.getBeerByBeerStyle("IPA") //
				.subscribe(byBeerStyle -> {
					System.out.println(byBeerStyle.toString());
					atomicBoolean.set(true);
				});

		await().untilTrue(atomicBoolean);
	}


	@Test
	void testGetBeerById(){
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);

		beerClient.listBeersDTO()
				.flatMap(dtos -> beerClient.getBeerById(dtos.getId()))
				.subscribe(byIdDto -> {
					System.out.println(byIdDto.toString());
					atomicBoolean.set(true);
				});

		await().untilTrue(atomicBoolean);
	}


	@Test
	void listBeersDTO() {
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);

		beerClient.listBeersDTO().subscribe(beerDTO -> {
			System.out.println(beerDTO.toString());
			atomicBoolean.set(true);
		});

		await().untilTrue(atomicBoolean);
	}

	@Test
	void testGetBeerJson(){
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);

		beerClient.listBeersJsonNode().subscribe(jsonNode -> {
			System.out.println(jsonNode.toPrettyString());
			atomicBoolean.set(true);
		});

		await().untilTrue(atomicBoolean);
	}

	@Test
	void listBeerMap() {
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);

		beerClient.listBeer().subscribe(response -> {
			System.out.println(response);
			atomicBoolean.set(true);
		});
		await().untilTrue(atomicBoolean);
	}

	@Test
	void listBeer(){
		AtomicBoolean atomicBoolean = new AtomicBoolean(false);

		beerClient.listBeer().subscribe(response -> {
			System.out.println(response);
			atomicBoolean.set(true);
		});
		await().untilTrue(atomicBoolean);
	}

}