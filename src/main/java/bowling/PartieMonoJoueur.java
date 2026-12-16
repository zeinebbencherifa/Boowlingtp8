package bowling;


public class PartieMonoJoueur {

	private final Tour premierTour;
	private Tour tourCourant;

	/**
	 * Constructeur
	 */
	public PartieMonoJoueur() {
		// La chaîne est construite de la fin vers le début
		Tour tour = new DernierTour();
		for (int numero = 9; numero >= 1; numero--) {
			tour = new Tour(numero, tour);
		}
		premierTour = tour;
		tourCourant = tour;
	}

	/**
	 * Cette méthode doit être appelée à chaque lancer de boule
	 *
	 * @param nombreDeQuillesAbattues le nombre de quilles abattues lors de ce lancer
	 * @throws IllegalStateException si la partie est terminée
	 * @return vrai si le joueur doit lancer à nouveau pour continuer son tour, faux sinon	
	 */
	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTerminee()) {
			throw new IllegalStateException("La partie est terminée");
		}
		boolean leTourContinue = tourCourant.enregistreLancer(nombreDeQuillesAbattues);
		if (!leTourContinue && tourCourant.suivant() != null) {
			tourCourant = tourCourant.suivant();
		}
		return leTourContinue;
	}

	/**
	 * Cette méthode donne le score du joueur.
	 * Si la partie n'est pas terminée, on considère que les lancers restants
	 * abattent 0 quille.
	 * @return Le score du joueur
	 */
	public int score() {
		return premierTour.scoreCumule();
	}

	/**
	 * @return vrai si la partie est terminée pour ce joueur, faux sinon
	 */
	public boolean estTerminee() {
		return tourCourant.suivant() == null && tourCourant.estTermine();
	}


	/**
	 * @return Le numéro du tour courant [1..10], ou 0 si le jeu est fini
	 */
	public int numeroTourCourant() {
		return estTerminee() ? 0 : tourCourant.numero;
	}

	/**
	 * @return Le numéro du prochain lancer pour tour courant [1..3], ou 0 si le jeu
	 *         est fini
	 */
	public int numeroProchainLancer() {
		return estTerminee() ? 0 : tourCourant.boulesLancees + 1;
	}
}
