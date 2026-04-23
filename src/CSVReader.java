import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {
    public void readCSV(){
        String arquivoCSV = "players.csv";
        BufferedReader br = null;
        String linha = "";
        String csvDivisor = ",";

        try {

            br = new BufferedReader(new FileReader(arquivoCSV));
            while ((linha = br.readLine()) != null) {

                String[] player = linha.split(csvDivisor);

                System.out.println("Player [name= " + player[0]
                        + " , level = " + player[1] + "]");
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
