package com.appscolarite.service;

import com.appscolarite.model.ClassementViewModel;
import com.appscolarite.model.Matiere;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class StatistiqueService {

    private StatistiqueService() {
    }

    /** Moyenne générale de chaque étudiant, sans ceux qui n'ont aucune note. */
    public static Map<String, Double> moyennesGenerales(Map<String, Map<Matiere, Double[]>> notesParEtudiant) {
        Map<String, Double> moyennes = new LinkedHashMap<>();
        for (Map.Entry<String, Map<Matiere, Double[]>> etudiant : notesParEtudiant.entrySet()) {
            Double moyenne = NoteService.moyenneGenerale(etudiant.getValue());
            if (moyenne != null) {
                moyennes.put(etudiant.getKey(), moyenne);
            }
        }
        return moyennes;
    }

    /** Nombre de moyennes supérieures ou égales à 10, puis inférieures à 10. */
    public static int[] repartir(Collection<Double> moyennes) {
        int admis = 0;
        for (Double moyenne : moyennes) {
            if (moyenne >= 10) {
                admis++;
            }
        }
        return new int[]{admis, moyennes.size() - admis};
    }

    /** Trie par moyenne décroissante et attribue les rangs ; les ex aequo partagent le même rang. */
    public static List<ClassementViewModel> classer(List<ClassementViewModel> lignes) {
        List<ClassementViewModel> classement = new ArrayList<>(lignes);
        classement.sort(Comparator.comparing(ClassementViewModel::getMoyenne_generale).reversed());
        for (int i = 0; i < classement.size(); i++) {
            ClassementViewModel ligne = classement.get(i);
            boolean exAequo = i > 0 && ligne.getMoyenne_generale().equals(classement.get(i - 1).getMoyenne_generale());
            ligne.setClassement(exAequo ? classement.get(i - 1).getClassement() : i + 1);
        }
        return classement;
    }
}
