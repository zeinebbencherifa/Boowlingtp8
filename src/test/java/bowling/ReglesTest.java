package bowling;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ReglesTest {

	private final PartieMonoJoueur partie = new PartieMonoJoueur();

	private void lancer(int... quilles) {
		for (int q : quilles) {
			partie.enregistreLancer(q);
		}
	}

	private void allerAuDernierTour() {
		for (int i = 0; i < 18; i++) {
			partie.enregistreLancer(0);
		}
	}

	@Test
	void refuseUnNombreNegatif() {
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(-1));
	}

	@Test
	void refusePlusDeDixQuillesDansUnTour() {
		lancer(6);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(5));
		assertEquals(2, partie.numeroProchainLancer());
		assertEquals(6, partie.score());
	}

	@Test
	void exempleDeTroisStrikes() {
		lancer(10, 10, 10);
		assertEquals(60, partie.score());
	}

	@Test
	void spareAuDernierTour() {
		allerAuDernierTour();
		lancer(4, 6);
		assertEquals(3, partie.numeroProchainLancer());
		lancer(5);
		assertEquals(15, partie.score());
		assertTrue(partie.estTerminee());
		assertEquals(0, partie.numeroProchainLancer());
	}

	@Test
	void strikeAuDernierTourPuisQuillesRestantes() {
		allerAuDernierTour();
		lancer(10, 7);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(4));
		lancer(3);
		assertEquals(20, partie.score());
		assertTrue(partie.estTerminee());
	}

	@Test
	void unTourTermineRefuseUnLancer() {
		Tour tour = new Tour(1, null);
		tour.enregistreLancer(10);
		assertThrows(IllegalStateException.class, () -> tour.enregistreLancer(0));
	}
}
