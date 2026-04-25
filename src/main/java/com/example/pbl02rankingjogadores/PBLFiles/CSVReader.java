package com.example.pbl02rankingjogadores.PBLFiles;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {
    public void readCSV(){
        String arquivoCSV = "src/main/java/com/example/pbl02rankingjogadores/PBLFiles/players.csv";
        BufferedReader br = null;
        String linha = "";
        String csvDivisor = ",";

        try {
            br = new BufferedReader(new FileReader(arquivoCSV));
            br.readLine();

            while ((linha = br.readLine()) != null) {
                String[] playerData = linha.split(csvDivisor);
                String nome = playerData[0];
                int ranking = Integer.parseInt(playerData[1]);

                Player p = new Player(nome, ranking);
                PlayersManager.players.add(p);
            }
        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
