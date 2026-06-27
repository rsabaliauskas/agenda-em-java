package programa1;

/* Classe de adição de compromissos.
 * 
 * VERSÂO = 2026-06-21
 */

import java.util.Scanner; //IMPORTAR A CLASSE SCANNER
//import java.util.List;
//import java.util.ArrayList;
import java.time.LocalDate;  //importar a classe pra datas

public class AdicionarAgenda {
    public static void main(String[] args) {
    	
    	LocalDate hoje = LocalDate.now();
    	int anoAtual = hoje.getYear();          // Retorna o ano (ex: 2026)
    	int mesAtual = hoje.getMonthValue();    // Retorna o mês de 1 a 12 (ex: 6)
    	int diaAtual = hoje.getDayOfMonth();    // Retorna o dia do mês de 1 a 31 (ex: 24) 
    	
    	//System.out.println(hoje);

//ANO    	
    	System.out.println("\n************************* AGENDAMENTO ************************");
    	System.out.println("");
       	System.out.println("	Qual eh o ANO ou os ANOS?");
    	System.out.println("");       	
       	System.out.println("	ANO atual apenas tecle <ENTER>");
       	System.out.println("	Mais de um ANO, separe com <,>");
       	System.out.println("	Digite x para todos os anos");
       	System.out.println("");

        Scanner teclado = new Scanner(System.in);              //CRIAR O OBJETO SCANNER
        
     	String anosDigitado = teclado.nextLine();              //CAPTURAR O TEXTO DIGITADO
     	
        //Verifica se é nulo ou vazio:
     	if (anosDigitado == null || anosDigitado.isEmpty()) {
     		anosDigitado = String.valueOf(anoAtual);    	    
     	}
     	
     	if (anosDigitado.contains(" ")) {     		
     		anosDigitado = anosDigitado.replace(" ", ",");     //TROCANDO ESPAÇOS POR VÍRGULAS
     	}
     	
   	    System.out.println(anosDigitado); 	
     	
     	//System.out.println("O ano que voce escolheu foi: " + anosDigitado);  //USAR O TEXTO CAPTURADO

//MES     	
    	System.out.println("\n************************* AGENDAMENTO ************************");
    	System.out.println("");
       	System.out.println("	Qual eh o MÊS ou os MESES?");
    	System.out.println("");       	
       	System.out.println("	Se for o mês atual apenas tecle <ENTER>");
       	System.out.println("	Se tiver mais de um mes, separe com <,>");       	
       	System.out.println("	Digite x para todos os meses");
       	System.out.println("");
       	
       	String mesesDigitado = teclado.nextLine();                //CAPTURAR O TEXTO DIGITADO
       	
       	//Verifica se é nulo ou vazio:
     	if (mesesDigitado == null || mesesDigitado.isEmpty()) {
     		mesesDigitado = String.valueOf(anoAtual);    	    
     	}
     	
       	if (mesesDigitado.contains(" ")) {
       		mesesDigitado = mesesDigitado.replace(" ", ",");      //TROCANDO ESPAÇOS POR VÍRGULAS
 	    }
       	
    	//System.out.println("O mes que voce escolheu foi: " + mesesDigitado);   //USAR O TEXTO CAPTURADO      	

//DIA       	
    	System.out.println("\n************************* AGENDAMENTO ************************");
    	System.out.println("");
       	System.out.println("	Qual eh o DIA ou os DIAS?");
    	System.out.println("");       	
       	System.out.println("	Se for o dia atual apenas tecle <ENTER>");
       	System.out.println("	Se tiver mais de um dia, separe com <,>");
       	System.out.println("	Digite x para todos os dias");
       	System.out.println("");
       	
       	String diasDigitado = teclado.nextLine();              //CAPTURAR O TEXTO DIGITADO
       	
       	if (diasDigitado.contains(" ")) {
       		diasDigitado = diasDigitado.replace(" ", ",");     //TROCANDO ESPAÇOS POR VÍRGULAS
 	    }
       	
       	//Verifica se é nulo ou vazio:
     	if (diasDigitado == null || diasDigitado.isEmpty()) {
     		diasDigitado = String.valueOf(anoAtual);    	    
     	}

     	//System.out.println("O mes que voce escolheu foi: " + diasDigitado);   //USAR O TEXTO CAPTURADO

       	
//SEMANA      	
    	System.out.println("\n************************* AGENDAMENTO ************************");
    	System.out.println("");
       	System.out.println("	Qual eh a SEMANA ou SEMANAS?");
    	System.out.println("");       	
       	System.out.println("	1 = Domingo, 2 = Segunda, ...");
       	System.out.println("	Se tiver mais de uma semana, separe com <,>");
       	System.out.println("	Digite <ENTER> para quqlquer semanas.");
       	System.out.println("");
       	
       	String semanasDigitado = teclado.nextLine();               //CAPTURAR O TEXTO DIGITADO
       	
       	if (semanasDigitado.contains(" ")) {
       		semanasDigitado = semanasDigitado.replace(" ", ",");   //TROCANDO ESPAÇOS POR VÍRGULAS
        }
       	
       	//Verifica se é nulo ou vazio:
     	if (semanasDigitado == null || semanasDigitado.isEmpty()) {
     		semanasDigitado = "x";    	    
     	}    	
       	

//COMPROMISSO      	
    	System.out.println("\n************************* AGENDAMENTO ************************");
    	System.out.println("");
       	System.out.println("	Qual eh o COMPROMISSO?");
    	System.out.println("");       	
       	System.out.println("");
       	System.out.println("");
       	System.out.println("	Não use VÍRGULA <,>");
       	System.out.println("");
       	
       	String compromissoDigitado1 = teclado.nextLine();                             //CAPTURAR O TEXTO DIGITADO
        String compromissoDigitado = compromissoDigitado1.replace(",", "");           //Substitui a vírgula por nada (remove)
     	//System.out.println("O mes que voce escolheu foi: " + compromissoDigitado);  //USAR O TEXTO CAPTURADO     	//System.out.println("O mes que voce escolheu foi: " + semanasDigitado);   //USAR O TEXTO CAPTURADO

//LOOP COMBINAÇÂO       	
         String[] listaDeAnos = anosDigitado.split(",");   
	     String[] listaDeMeses = mesesDigitado.split(",");
		 String[] listaDeDias = diasDigitado.split(",");   					
		 String[] listaDeSemanas = semanasDigitado.split(",");
		 
       	System.out.println("--- REGISTRO ---");
		
       	// 1. Loop Externo: Fixa o Ano primeiro
        for (String anoTexto : listaDeAnos) {

       		// 2. Loop do Meio: Varia o Mês dentro daquele Ano
       		for (String mesTexto : listaDeMeses) {
	
       			// 3. Loop Interno: Varia o Dia dentro daquele Mês
       			for (String diaTexto : listaDeDias) {
       				
       				//4. semana
       				for (String semanaTexto : listaDeSemanas) {
       								
	       			// Formata a String da forma exata que você deseja salvar
	       			String dataParaRegistrar = anoTexto + "," + mesTexto + "," + diaTexto + "," + semanaTexto + "," + compromissoDigitado;
	       								
	       			// Exibe o resultado limpo e ordenado
	       			System.out.println(dataParaRegistrar);
	       							
	       			// AQUI: Você pode colocar o seu método de salvar no SQLite!
	       			// exemplo: salvarNoBanco(dataParaRegistrar);
       			
       				} //Fim do loop semana
       			} // Fim do loop de dias
       	   } // Fim do loop de meses
       } // Fim do loop de anos
     	
      	teclado.close();   //FECHAR O SCANNER (Boa prática)
    }
}

