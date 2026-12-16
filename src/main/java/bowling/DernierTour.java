package bowling;


public class DernierTour extends Tour {

	protected int quillesAbattuesLancer3;

	public DernierTour() {
		super(10, null);
	}

	@Override
	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		verifie(nombreDeQuillesAbattues, quillesDebout());
		if (boulesLancees == 0) {
			quillesAbattuesLancer1 = nombreDeQuillesAbattues;
		} else if (boulesLancees == 1) {
			quillesAbattuesLancer2 = nombreDeQuillesAbattues;
		} else {
			quillesAbattuesLancer3 = nombreDeQuillesAbattues;
		}
		boulesLancees++;
		return !estTermine();
	}

	
	private int quillesDebout() {
		if (boulesLancees == 1 && !estUnStrike()) {
			return NOMBRE_DE_QUILLES - quillesAbattuesLancer1;
		}
		if (boulesLancees == 2 && estUnStrike() && quillesAbattuesLancer2 < NOMBRE_DE_QUILLES) {
			return NOMBRE_DE_QUILLES - quillesAbattuesLancer2;
		}
		return NOMBRE_DE_QUILLES;
	}

	@Override
	public boolean estTermine() {
		return boulesLancees == (estUnStrike() || estUnSpare() ? 3 : 2);
	}

	@Override
	public int bonusPourStrike() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2;
	}

	@Override
	public int scoreCumule() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2 + quillesAbattuesLancer3;
	}

	@Override
	public String toString() {
		return super.toString() + ", " + quillesAbattuesLancer3;
	}
}
