package application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class Program {
	public static void main(String[] args) {
		String caminho = "Votes.txt";
		Map<String,Integer> cookie=new HashMap<>();
		cookie.merge("Alex Blue", 15,Integer::sum);
        cookie.merge("Maria Green", 22,Integer::sum);
        cookie.merge("Bob Brown", 21,Integer::sum);
        cookie.merge("Maria Green", 27,Integer::sum);
        cookie.merge("Maria Green", 22,Integer::sum);
        cookie.merge("Alex Blue", 30,Integer::sum);
        cookie.merge("Bob Brown", 15,Integer::sum);
        cookie.merge("Bob Brown", 25,Integer::sum);
        cookie.merge("Alex Blue", 31,Integer::sum);
		
		
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
        	
        	for (Map.Entry<String, Integer> entry : cookie.entrySet()) {
                String linha = entry.getKey() + "," + entry.getValue();
                bw.write(linha);
                bw.newLine(); 
            }
        	
System.out.println("Dados exportados com sucesso para " + caminho);
            
		}catch (IOException e) {
                System.out.println("An error occurred: " + e.getMessage());
            } 
        
        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String line;
            while ((line = br.readLine()) != null) {
                                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading the file.");
            e.printStackTrace();
        }
    }


	}
