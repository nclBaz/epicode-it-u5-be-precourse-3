public class Veicolo {
	// Lista attributi statici (di classe)
	public static int numVeicoli = 0;
	// Lista attributi (di istanza)
	public String marca;
	public String modello;
	public int annoProduzione;
	public boolean inMovimento;

	// Lista costruttori
	public Veicolo(String marca, String modello, int annoProduzione) {
		this.marca = marca; // questo è un attributo il cui valore viene deciso dall'utente tramite parametro del costruttore
		this.modello = modello; // questo è un attributo il cui valore viene deciso dall'utente tramite parametro del costruttore
		this.annoProduzione = annoProduzione; // questo è un attributo il cui valore viene deciso dall'utente tramite parametro del costruttore
		this.inMovimento = false; // questo invece è un attributo il cui valore viene impostato a false per tutti gli oggetti creati
		numVeicoli++;
	}

	public Veicolo(String marca, String modello) {
		this.marca = marca;
		this.modello = modello;
		this.annoProduzione = 2024;
		this.inMovimento = false;
		numVeicoli++;
	}

	// Lista metodi statici (di classe)
	public static int getNumVeicoli() {
		return numVeicoli;
	}

	// Lista metodi (di istanza)
	public void print() { // void significa che il metodo non restituisce nulla
		System.out.println("Marca: " + this.marca);
		System.out.println("Modello: " + this.modello);
		System.out.println("Anno di produzione: " + this.annoProduzione);
		if (inMovimento) {
			System.out.println("Il veicolo è in movimento");
		} else {
			System.out.println("Il veicolo è fermo");
		}
	}

	public void avvia() {
		if (!inMovimento) {
			System.out.println("Sto avviando il motore del veicolo " + this.marca + " " + this.modello);
			this.inMovimento = true;
		} else {
			System.out.println("Il veicolo è già in movimento");
		}
	}

	public void ferma() {
		if (inMovimento) {
			System.out.println("Sto fermando il veicolo " + this.marca + " " + this.modello);
			this.inMovimento = false;
		} else {
			System.out.println("Il veicolo è già fermo");
		}
	}
}
