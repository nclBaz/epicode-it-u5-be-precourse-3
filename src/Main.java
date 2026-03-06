public class Main {
	public static void main(String[] args) {
		Veicolo audi = new Veicolo("Audi", "A3", 2022);
		Veicolo bmw = new Veicolo("BMW", "M3");

/*		bmw.avvia();
		bmw.print();
		bmw.ferma();
		bmw.print();*/

		int somma = Calcolatrice.sum(2, 2);
		System.out.println(somma);

		int prodotto = Calcolatrice.multiply(2, 2);
		System.out.println(prodotto);

		System.out.println("Quanto è il valore del pi greco? ");
		System.out.println(Calcolatrice.PI);

		System.out.println("Quanti oggetti Veicolo sono stati creati?");
		System.out.println(Veicolo.getNumVeicoli());

		Veicolo alfaRomeo = new Veicolo("Alfa Romeo", "Giulia", 2020);
		System.out.println("Quanti oggetti Veicolo sono stati creati?");
		System.out.println(Veicolo.getNumVeicoli());
	}
}

// 1. Creare una classe Libro con i seguenti attributi:
// - titolo
// - autore
// - numPagine
// Bisogna creare un costruttore
// Aggiungere un metodo stampaDettagli, il quale deve stampare tutti i dettagli del libro
// Nella classe main creare almeno 2 oggetti libro e richiamare il loro metodo stampaDettagli

// 2. Creare una classe ContoBancario con i seguenti attributi:
// - numeroConto
// - saldo
// Creare un costruttore che inizializzi il numero di conto (eventualmente anche con un numero random) e inizializzi il saldo a 0
// Aggiungere metodi per depositare e prelevare denaro dal conto
// Aggiungere un metodo stampaSaldo che stampi il saldo corrente
// Nel main creare un oggetto ContoBancaario e testare tutti i metodi

// 3. Creare una classe Studente con i seguenti attributi:
// - nome
// - cognome
// - listaVoti (array di dimensione 5)
// Creare un costruttore che inizializzi i campi
// Aggiungere un metodo calcolaMedia che calcola e restituisce la media dei voti
// Aggiungere un metodo stampaDettagli che stampi tutti i dettagli compresi i voti e la media dei voti
// Nel main creare almeno 2 studenti e testare tutti i metodi


