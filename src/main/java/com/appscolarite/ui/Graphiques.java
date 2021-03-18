package com.appscolarite.ui;

import javafx.scene.chart.PieChart;

final class Graphiques {

    private Graphiques() {
    }

    /** Couleurs des parts dans l'ordre ; la légende les reprend (couleurs nommées CHART_COLOR_n du thème). */
    static void colorer(PieChart graphique, String... couleurs) {
        StringBuilder style = new StringBuilder();
        for (int i = 0; i < couleurs.length; i++) {
            style.append("CHART_COLOR_").append(i + 1).append(": ").append(couleurs[i]).append(";");
        }
        graphique.setStyle(style.toString());
    }
}
