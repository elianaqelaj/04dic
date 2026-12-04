package dic04;

public class CalendarioCorso {

	public static void main(String[] args) {
        int giorno = 0;
        String mese = ""; 


        if (mese != null) {
            mese = mese.toLowerCase();
        }


        if (giorno <= 0 || mese == null ||  ("ottobre".equals(mese) && giorno > 31) || ("novembre".equals(mese) && giorno > 30)
        		|| ("dicembre".equals(mese) && giorno > 31) || ("gennaio".equals(mese) && giorno > 31) 
        		|| ("febbraio".equals(mese) && giorno > 28) || ("marzo".equals(mese) && giorno > 31)
        		|| ("aprile".equals(mese) && giorno > 30) || ("maggio".equals(mese) && giorno > 31)
        		|| ("giugno".equals(mese) && giorno > 30) || ("luglio".equals(mese) && giorno > 31)
        		|| ("agosto".equals(mese) && giorno > 31) || ("settembre".equals(mese) && giorno > 30)) {
           
        		System.out.println("Data non valida");
        	
        } else if ( !mese.equals("gennaio") &&
        		    !mese.equals("febbraio") && 
        		    !mese.equals("marzo")&&
        		    !mese.equals("aprile")&&
        		    !mese.equals("maggio")&&
        		    !mese.equals("giugno")&&
        		    !mese.equals("luglio")&&
        		    !mese.equals("agosto")&&
        		    !mese.equals("settembre")&&
        		    !mese.equals("ottobre")&&
        		    !mese.equals("novembre")&&
        		    !mese.equals("dicembre")) {
        	
        		System.out.println("Data non valida");
        }
        else if ("ottobre".equals(mese) || ("novembre".equals(mese) && giorno <= 3)) {
            System.out.println("Corso non ancora avviato");
        } else if ("novembre".equals(mese) && giorno == 4) {
            System.out.println("Dasa ");
        } else if ("novembre".equals(mese) && giorno >= 5 && giorno <= 24) {
            System.out.println("Web ");
        } else if ("novembre".equals(mese) && giorno == 25) {
            System.out.println("GitHub ");
        } else if (("novembre".equals(mese) && giorno >= 26)
                || ("dicembre".equals(mese) && giorno <= 23 && giorno != 8)
                || ("gennaio".equals(mese) && (giorno >= 7 && giorno <= 10))) {
            System.out.println("Java ");
        } else if ("gennaio".equals(mese) && giorno >= 11 && giorno <= 25) {
            System.out.println("Database ");
        } else if ("gennaio".equals(mese) && (giorno == 26 || giorno == 27)) {
            System.out.println("JDBC ");
        } else if (("gennaio".equals(mese) && giorno >= 28) || ("febbraio".equals(mese) && giorno <= 2)) {
            System.out.println("AI ");
        } else if ("febbraio".equals(mese) && (giorno >= 3 && giorno <= 16)) {
            System.out.println("Spring ");
        } else if ("febbraio".equals(mese) && (giorno >= 17 && giorno <= 26)) {
            System.out.println("Project Work ");
        } else if (("dicembre".equals(mese) && (giorno == 8 || giorno >= 24))
                || ("gennaio".equals(mese) && giorno <= 6)) {
            System.out.println("Festivi ");
        } else if (("febbraio".equals(mese) && giorno >= 27) || ("marzo".equals(mese) && giorno <= 31)) {
            System.out.println("Corso terminato");
        } else {
            System.out.println("Corso non presente");
        }
    }
}

