package com.example.pbl02rankingjogadores.PBLFiles;

public class PlayersManager {
    public static MyArrayList<Player> players = new MyArrayList<Player>();

    public static int findPlayerRanking(String playerName) {
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            if (playerName.equals(p.getNickname())) {
                return p.getRanking();
            }
        }

        return -1;
    }
}
