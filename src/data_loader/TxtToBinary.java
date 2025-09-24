package src.data_loader;

import java.io.DataOutputStream;
import java.io.FileOutputStream;

public class TxtToBinary {

    public static void ConstructBinary() {
        String inputFile = "src/storage/games.txt";
        String outputFile = "src/storage/inventory.dat";
        try (
                java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(inputFile));
                FileOutputStream fout = new FileOutputStream(outputFile, false);
                DataOutputStream dout = new DataOutputStream(fout)) {
            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                System.out.println(line);
                String[] fields = line.split("\\s+");
                if (fields.length < 9)
                    continue;

                dout.writeUTF(fields[0]);                            // GAME_DATE_EST (String)
                dout.writeInt(Integer.parseInt(fields[1]));          // TEAM_ID_home
                dout.writeInt(Integer.parseInt(fields[2]));          // PTS_home
                dout.writeFloat(Float.parseFloat(fields[3]));        // FG_PCT_home
                dout.writeFloat(Float.parseFloat(fields[4]));        // FT_PCT_home
                dout.writeFloat(Float.parseFloat(fields[5]));        // FG3_PCT_home
                dout.writeInt(Integer.parseInt(fields[6]));          // AST_home
                dout.writeInt(Integer.parseInt(fields[7]));          // REB_home
                dout.writeBoolean(fields[8].equals("1"));   // HOME_TEAM_WINS
            }
            dout.flush();
            System.out.println("Binary file created: " + outputFile);
        
        // TODO: update exception catching to catch more specific errors
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
