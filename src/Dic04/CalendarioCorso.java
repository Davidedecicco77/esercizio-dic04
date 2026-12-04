package Dic04;

public class CalendarioCorso {

	public static void main(String[] args) {
		
		int giorno = 5;
		String mese = "novembre";
		String risultato;
		
		switch(mese) {
		
		case "ottobre": 
			if (giorno < 0 || giorno > 31) 
				risultato = "Giorno non valido";
			else
			risultato = "Corso non ancora avviato";
			break;
			
		case "novembre": 
			if (giorno < 0 || giorno > 30) 
				risultato = "Giorno non valido";
			else if (giorno <= 3) 
				risultato = "Corso non ancora avviato";
			else if (giorno == 4)
				risultato = "DASA";
			else if (giorno <= 24)
				risultato = "Web";
			else if (giorno == 25)
				risultato = "GitHub";
			else
				risultato = "Java";
			break;
			
		case "dicembre":
			if (giorno < 0 || giorno > 31)
				risultato = "Giorno non valido";
			else if (giorno == 8 || giorno == 24)
				risultato = "Festivi";
			else if (giorno <= 23)
				risultato = "Java";
			else 
				risultato = "Festivi";
			break;
			
		case "gennaio":
			if (giorno < 0 || giorno > 31)
				risultato = "Giorno non valido";
			else if (giorno <= 6)
				risultato = "Festivi";
			else if (giorno <= 10)
				risultato = "Java";
			else if (giorno <= 25)
				risultato = "Database";
			else if (giorno <= 27)
				risultato = "JDBC";
			else risultato = "AI";
			break;
			
		case "febbraio":
			if (giorno < 0 || giorno > 29)
				risultato = "Giorno non valido";
			else if (giorno <= 2)
				risultato = "AI";
			else if (giorno <= 16)
				risultato = "Spring";
			else if (giorno <= 26)
				risultato = "Project Work";
			else
				risultato = "Corso Terminato";
			break;
			
		case "marzo":
			if (giorno < 0 || giorno > 31)
				risultato = "Giorno non valido";
			else 
				risultato = "Corso non presente";
				break;
				
		case "aprile":
			if (giorno < 0 || giorno > 30)
				risultato = "Giorno non valido";
			else 
				risultato = "Corso non presente";
				break;
				
		case "maggio":
			if (giorno < 0 || giorno > 31)
				risultato = "Giorno non valido";
			else 
				risultato = "Corso non presente";
				break;
				
		case "giugno":
			if (giorno < 0 || giorno > 30)
				risultato = "Giorno non valido";
			else 
				risultato = "Corso non presente";
				break;
				
		case "luglio":
			if (giorno < 0 || giorno > 31)
				risultato = "Giorno non valido";
			else 
				risultato = "Corso non presente";
				break;
				
		case "agosto":
			if (giorno < 0 || giorno > 31)
				risultato = "Giorno non valido";
			else 
				risultato = "Corso non presente";
				break;
				
		case "settembre":
			if (giorno < 0 || giorno > 30)
				risultato = "Giorno non valido";
			else 
			risultato = "Corso non presente";
			break;
			
			default:
				risultato = "Mese inesistente";
				break;
		}
		
		System.out.println("Il " + giorno + " " + mese + ": "+ risultato);

	}

}
