package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
		// S3 : le ticket ne s'imprime pas si il n'y a pas assez d'argent pour
	void nimprimePasSiPasAssezDargent() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(PRICE - 1);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertFalse(machine.printTicket(), "Pas assez d'argent pour imprimer un ticket.");
	}

	@Test
	// S4 : le ticket s'imprime si il y a assez d'argent
	void imprimeSiAssezDargent() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Pas assez d'argent pour imprimer un ticket.");
	}

	@Test
	// S5 : la balance baisse après avoir payé
	void decrementationPrix() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "La balance n'a pas pu être mise à jour.");
	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void majMontantCollecte() {
		machine.insertMoney(PRICE);
		assertEquals(0, machine.getTotal(), "Le total collecté ne doit pas changer avant d'imprimer le ticket.");

		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(), "Le montant collecté n'a pas été mis à jour.");
	}

	@Test
	// S7 : la monnaie est correctement rendue
	void monnaieARendre() {
		machine.insertMoney(20);
		assertEquals(20, machine.refund(), "La balance n'a pas pu être rendue.");
	}

	@Test
	// S8 : la balance est remise à 0
	void remiseAZero() {
		machine.insertMoney(PRICE + 10);
		//assertTrue(machine.printTicket(), "Le ticket n'a pas pu être imprimé.");
		machine.refund();
		assertEquals(0, machine.getBalance(), "La balance n'a pas pu être rendue.");
	}

	@Test
	// S9 : on ne peut pas insérer un montant négatif
	void montantNegatif() {
		assertThrows(IllegalArgumentException.class, () -> {
			machine.insertMoney(-10);
		}, "Le montant inséré est négatif mais a fonctionné.");

	}

	@Test
	// S10 : on ne peut pas créer une machine avec un prix négatif
	void testMachineNegatif() {
		assertThrows(IllegalArgumentException.class, () -> {
			new TicketMachine(-10);
		}, "Le prix est négatif mais a fonctionné.");
	}

}

