package dev.binoycherian.railpulse.data.sample
import dev.binoycherian.railpulse.data.model.NetworkType
import dev.binoycherian.railpulse.data.model.TransitLine

/** Display-only placeholders, not exact route geometry, station sequences or live data. */
object SampleNetwork {
    val lines = listOf(
        TransitLine("A","A",NetworkType.RER,0xFFE2231A,"Cergy / Poissy / St-Germain","Boissy / Marne-la-Vallée",45),
        TransitLine("B","B",NetworkType.RER,0xFF4A70B5,"Aéroport CDG / Mitry","Robinson / Saint-Rémy",46),
        TransitLine("C","C",NetworkType.RER,0xFFFFD000,"Pontoise / Versailles","Massy / Dourdan / Étampes",84),
        TransitLine("D","D",NetworkType.RER,0xFF008B5A,"Creil / Orry-la-Ville","Melun / Malesherbes",59),
        TransitLine("E","E",NetworkType.RER,0xFFCE8BBD,"Nanterre-la-Folie","Chelles / Tournan",22),
        TransitLine("1","1",NetworkType.METRO,0xFFFFD000,"La Défense","Château de Vincennes",25),
        TransitLine("2","2",NetworkType.METRO,0xFF0064A8,"Porte Dauphine","Nation",24),
        TransitLine("3","3",NetworkType.METRO,0xFF9B993A,"Pont de Levallois","Gallieni",25),
        TransitLine("3bis","3bis",NetworkType.METRO,0xFF9B993A,"Porte des Lilas","Gambetta",4),
        TransitLine("4","4",NetworkType.METRO,0xFFB00068,"Porte de Clignancourt","Bagneux",27),
        TransitLine("5","5",NetworkType.METRO,0xFFFF7A00,"Bobigny","Place d'Italie",22),
        TransitLine("6","6",NetworkType.METRO,0xFF79B82A,"Charles de Gaulle–Étoile","Nation",26),
        TransitLine("7","7",NetworkType.METRO,0xFFF08AA8,"La Courneuve","Villejuif / Mairie d'Ivry",38),
        TransitLine("7bis","7bis",NetworkType.METRO,0xFF79B6A8,"Louis Blanc","Pré-Saint-Gervais",7),
        TransitLine("8","8",NetworkType.METRO,0xFFC6A1D1,"Balard","Créteil",37),
        TransitLine("9","9",NetworkType.METRO,0xFFB7A02A,"Pont de Sèvres","Mairie de Montreuil",37),
        TransitLine("10","10",NetworkType.METRO,0xFFE0B323,"Boulogne","Gare d'Austerlitz",23),
        TransitLine("11","11",NetworkType.METRO,0xFF8C5A2B,"Châtelet","Rosny–Bois-Perrier",19),
        TransitLine("12","12",NetworkType.METRO,0xFF007D68,"Aubervilliers","Mairie d'Issy",28),
        TransitLine("13","13",NetworkType.METRO,0xFF6B5A9E,"Asnières / Saint-Denis","Châtillon",32),
        TransitLine("14","14",NetworkType.METRO,0xFF673A8E,"Saint-Denis Pleyel","Aéroport d'Orly",13)
    )
}
