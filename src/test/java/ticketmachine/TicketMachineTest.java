package ticketmachine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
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
	// S3 : on n’imprime pas le ticket si le montant inséré est insuffisant
	void doesNotPrintTicketIfNotEnoughMoney() {
		// GIVEN :
		// WHEN :
		machine.insertMoney(PRICE - 1);
		assertFalse(machine.printTicket(), "Le ticket s'imprime alors qu'il ne devrait pas");

		// THEN :
	}

	@Test
	// S4 : on imprime le ticket si le montant inséré est suffisant
	void printsTicketIfEnoughMoney() {
		// GIVEN :
		// WHEN :
		machine.insertMoney(PRICE);
		// THEN :
		assertTrue(machine.printTicket());
	}

	@Test
	// S5 : Quand on imprime un ticket la balance est décrémentée du prix du ticket
	void balanceIsDecrementedAfterPrintingTicket() {
		// GIVEN :
		// WHEN :
		machine.insertMoney(PRICE + 10);
		machine.printTicket();
		// THEN :
		assertEquals(10, machine.getBalance(), "Le ticket est bien decrementer du prix");
	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void totalIsUpdatedOnlyAfterPrintingTicket() {
		// GIVEN :
		// WHEN :
		machine.insertMoney(PRICE);
		assertEquals(0, machine.getTotal(), "Le total est mis à jour avant l'impression du ticket");

		machine.printTicket();

		// THEN :
		assertEquals(PRICE, machine.getTotal(), "Le total n'est pas mis à jour après l'impression");
	}

	@Test
	// S7 : refund() rend correctement la monnaie
	void refundReturnsCorrectAmount() {
		// GIVEN : une machine où il reste 20 de balance après un ticket
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		// WHEN : on demande le remboursement
		// THEN :
		assertEquals(20, machine.refund(), "La machine ne rend pas le bon montant");
	}

	@Test
	// S8 : refund() remet la balance à zéro
	void refundResetsBalanceToZero() {
		// GIVEN : 
		machine.insertMoney(PRICE + 20);
		// WHEN : 
		machine.refund();
		// THEN :
		assertEquals(0, machine.getBalance(), "La balance n'est pas remise à zéro après le remboursement");
	}

	@Test
	// S9 : on ne peut pas insérer un montant négatif
	void cannotInsertNegativeAmount() {
		// GIVEN :
		// WHEN :
		// THEN :
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-1), "Un montant négatif ou nul aurait dû lever une IllegalArgumentException");
	}

	@Test
	// S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void cannotCreateMachineWithNegativePrice() {
		// GIVEN :
		// WHEN :
		// THEN :
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1), "Un machine avec des tickets qui sont négatif ou nul aurait dû lever une IllegalArgumentException");

	}

}