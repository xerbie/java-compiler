import java.util.Arrays;
import java.util.Map;

public class AssemblyToHex {
    Map<String, String> commandsToHex = Map.of( //Xerin
            "LDBA", "D0",
            "STBA", "F1",
            "STWA", "E1",
            "ADDA", "60",

            "STOP", "00",
            ".END", "zz",

            "LDWA", "C0",
            ".WORD", "0A"
    );

    Map<Character, String> addressModeToHex = Map.of( //Aurelia
            'd', "1",
            'i', "0"
    );

    Map<String, String> hexNotation = Map.of( //Aurelia
            "0x", "00"
    );
    public void printHex(String assemblyCode) { //Christian
        String[] pieces = assemblyCode.split("[,\\s+]");
        StringBuilder sb = new StringBuilder();
        System.out.println("\n");
        StringBuilder testBuild =  new StringBuilder();

        for (String piece : pieces) {
            piece = piece.strip();
            if (piece.contains("BA") || piece.contains("WA") || piece.contains("ADDA") || piece.contains("STOP") || piece.contains("END") || piece.contains(".WORD")) {
                sb.append(commandsToHex.get(piece));
                sb.append(" ");
            } else if (piece.contains("0x")) {
                String[] temp = piece.split("0x");
                if (piece.length() == 4) {
                    sb.append("00 "+temp[1]);
                    sb.append(" ");
                }
                else {
                    sb.append(temp[1].charAt(0));
                    sb.append(temp[1].charAt(1));
                    sb.append(" ");
                    sb.append(temp[1].charAt(2));
                    sb.append(temp[1].charAt(3));
                    sb.append(" ");
                }
            } else if (!piece.equals("i") && !piece.equals("d") && piece.length() <= 4 && !piece.isEmpty()) {
                for (int i = piece.length(); i<4; i++) {
                    sb.append('0');
                    testBuild.append(piece);
                    if (i == 2) {
                        sb.append(" ");
                    }
                }
                sb.append(piece);
                sb.append(" ");
            }
        }
        System.out.print(sb.toString());
    }
}
