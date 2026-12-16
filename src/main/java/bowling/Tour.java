package bowling;


public class Tour {

	protected static final int NOMBRE_DE_QUILLES = 10;

	public int numero;
	public int boulesLancees;
	protected int quillesAbattuesLancer1;
	protected int quillesAbattuesLancer2;
	private final Tour suivant;

	public Tour(int numero, Tour suivant) {
		this.numero = numero;
		this.suivant = suivant;
	}

	/**
	 * @return vrai si le joueur doit lancer à nouveau dans ce tour
	 * @throws IllegalStateException si le tour est terminé
	 * @throws IllegalArgumentException si ce nombre de quilles est impossible
	 */
	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		verifie(nombreDeQuillesAbattues, NOMBRE_DE_QUILLES - quillesAbattuesLancer1);
		if (boulesLancees == 0) {
			quillesAbattuesLancer1 = nombreDeQuillesAbattues;
		} else {
			quillesAbattuesLancer2 = nombreDeQuillesAbattues;
		}
		boulesLancees++;
		return !estTermine();
	}

	protected void verifie(int quilles, int quillesDebout) {
		if (estTermine()) {
			throw new IllegalStateException("Le tour est terminé");
		}
		if (quilles < 0 || quilles > quillesDebout) {
			throw new IllegalArgumentException("Nombre de quilles impossible : " + quilles);
		}
	}

	public boolean estTermine() {
		return estUnStrike() || boulesLancees == 2;
	}

	public boolean estUnStrike() {
		return quillesAbattuesLancer1 == NOMBRE_DE_QUILLES;
	}

	public boolean estUnSpare() {
		return !estUnStrike()
				&& quillesAbattuesLancer1 + quillesAbattuesLancer2 == NOMBRE_DE_QUILLES;
	}

	/** @return  */
	public int bonusPourStrike() {
		if (estUnStrike()) {
			return NOMBRE_DE_QUILLES + suivant.bonusPourSpare();
		}
		return quillesAbattuesLancer1 + quillesAbattuesLancer2;
	}

	/** @return  */
	public int bonusPourSpare() {
		return quillesAbattuesLancer1;
	}

	/** @return */
	public int scoreCumule() {
		int points = quillesAbattuesLancer1 + quillesAbattuesLancer2;
		if (estUnStrike()) {
			points += suivant.bonusPourStrike();
		} else if (estUnSpare()) {
			points += suivant.bonusPourSpare();
		}
		return points + suivant.scoreCumule();
	}

	Tour suivant() {
		return suivant;
	}

	@Override
	public String toString() {
		return "Tour " + numero + " : " + quillesAbattuesLancer1 + ", " + quillesAbattuesLancer2;
	}
}
