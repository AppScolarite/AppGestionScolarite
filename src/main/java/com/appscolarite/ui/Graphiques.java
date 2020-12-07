package com.appscolarite.ui;

import javafx.collections.ObservableList;
import javafx.scene.chart.PieChart;

final class Graphiques {

    private Graphiques() {
    }

    static void colorer(ObservableList<PieChart.Data> parts, String... couleurs) {
        for (int i = 0; i < parts.size(); i++) {
            parts.get(i).getNode().setStyle("-fx-pie-color: " + couleurs[i % couleurs.length] + ";");
        }
    }
}
